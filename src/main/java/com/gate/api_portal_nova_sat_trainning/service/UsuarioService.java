package com.gate.api_portal_nova_sat_trainning.service;

import com.gate.api_portal_nova_sat_trainning.config.SecurityConfiguration;
import com.gate.api_portal_nova_sat_trainning.dto.LoginUserDto;
import com.gate.api_portal_nova_sat_trainning.dto.RecoveryJwtTokenDto;
import com.gate.api_portal_nova_sat_trainning.dto.request.UsuarioDtoRequest;
import com.gate.api_portal_nova_sat_trainning.dto.response.UsuarioDtoResponse;
import com.gate.api_portal_nova_sat_trainning.entity.Usuario;
import com.gate.api_portal_nova_sat_trainning.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenService jwtTokenService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private SecurityConfiguration securityConfiguration;

    private UsuarioDtoResponse convertToDto(Usuario usuario) {
        UsuarioDtoResponse response = new UsuarioDtoResponse();
        response.setId(usuario.getId());
        response.setNome(usuario.getNome());
        response.setEmail(usuario.getEmail());
        response.setTelefone(usuario.getTelefone());
        response.setDataNascimento(usuario.getDataNascimento());
        response.setStatus(usuario.getStatus());
        return response;
    }

    private Usuario convertToEntity(UsuarioDtoRequest request) {
        Usuario usuario = new Usuario();
        usuario.setNome(request.getNome());
        usuario.setEmail(request.getEmail());
        usuario.setTelefone(request.getTelefone());
        usuario.setDataNascimento(request.getDataNascimento());

        if (request.getSenha() != null) {
            String senhaHash = securityConfiguration.passwordEncoder().encode(request.getSenha());
            usuario.setSenha(senhaHash);
        }

        usuario.setStatus(request.getStatus() != null ? request.getStatus() : 1); // Default active
        return usuario;
    }

    @Transactional
    public UsuarioDtoResponse criarUsuario(UsuarioDtoRequest request) {
        if (usuarioRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("E-mail já cadastrado.");
        }

        Usuario usuario = convertToEntity(request);
        Usuario savedUsuario = usuarioRepository.save(usuario);
        return convertToDto(savedUsuario);
    }

    @Transactional(readOnly = true)
    public List<UsuarioDtoResponse> listarAtivos() {
        return usuarioRepository.listarAtivos().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public UsuarioDtoResponse listarPorId(Long id) {
        Usuario usuario = usuarioRepository.findByIdAtivo(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuário ativo com ID " + id + " não encontrado."));
        return convertToDto(usuario);
    }

    @Transactional
    public UsuarioDtoResponse atualizarUsuario(Long id, UsuarioDtoRequest request) {
        Usuario usuario = usuarioRepository.findByIdAtivo(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuário ativo com ID " + id + " não encontrado para atualização."));
        
        if(request.getNome() != null) usuario.setNome(request.getNome());
        if(request.getEmail() != null) usuario.setEmail(request.getEmail());
        if(request.getTelefone() != null) usuario.setTelefone(request.getTelefone());
        if(request.getDataNascimento() != null) usuario.setDataNascimento(request.getDataNascimento());
        
        if (request.getSenha() != null && !request.getSenha().isEmpty()) {
            String senhaHash = securityConfiguration.passwordEncoder().encode(request.getSenha());
            usuario.setSenha(senhaHash);
        }

        if (request.getStatus() != null) {
            usuario.setStatus(request.getStatus());
        }

        Usuario updatedUsuario = usuarioRepository.save(usuario);
        return convertToDto(updatedUsuario);
    }

    @Transactional
    public void deletarUsuario(Long id) {
        if (usuarioRepository.findByIdAtivo(id).isEmpty()) {
            throw new EntityNotFoundException("Usuário ativo com ID " + id + " não encontrado para deleção lógica.");
        }
        usuarioRepository.apagarLogico(id);
    }

    public RecoveryJwtTokenDto authenticateUser(LoginUserDto loginUserDto) {
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken =
                new UsernamePasswordAuthenticationToken(loginUserDto.email(), loginUserDto.password());

        Authentication authentication = authenticationManager.authenticate(usernamePasswordAuthenticationToken);

        UsuarioDetailsImpl userDetails = (UsuarioDetailsImpl) authentication.getPrincipal();

        return new RecoveryJwtTokenDto(jwtTokenService.generateToken(userDetails));
    }
}
