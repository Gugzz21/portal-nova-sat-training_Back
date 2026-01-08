package com.gate.api_portal_nova_sat_trainning.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.gate.api_portal_nova_sat_trainning.dto.request.UsuarioDtoRequest;
import com.gate.api_portal_nova_sat_trainning.dto.response.UsuarioDtoResponse;
import com.gate.api_portal_nova_sat_trainning.entity.Usuario;
import com.gate.api_portal_nova_sat_trainning.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarAtivos() {
        return usuarioRepository.listarAtivos();
    }

    public Optional<Usuario> findById(Long id) {
        return usuarioRepository.findById(id);
    }

    public Optional<Usuario> findByEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    public void apagarLogico(Long id) {
        usuarioRepository.apagarLogico(id);
    }

    public UsuarioDtoResponse criar(UsuarioDtoRequest usuarioDtoRequest) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'criar'");
    }

}
