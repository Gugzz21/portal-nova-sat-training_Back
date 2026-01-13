package com.gate.api_portal_nova_sat_trainning.controller;

import com.gate.api_portal_nova_sat_trainning.dto.LoginUserDto;
import com.gate.api_portal_nova_sat_trainning.dto.RecoveryJwtTokenDto;
import com.gate.api_portal_nova_sat_trainning.dto.request.UsuarioDtoRequest;
import com.gate.api_portal_nova_sat_trainning.dto.response.UsuarioDtoResponse;
import com.gate.api_portal_nova_sat_trainning.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuario")
@CrossOrigin(origins = "*")
@Tag(name = "Usuário", description = "API para o gerenciamento de usuários")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/listar")
    @Operation(summary = "Listar usuários ativos", description = "Retorna todos os registros de usuários que não foram deletados logicamente.")
    public ResponseEntity<List<UsuarioDtoResponse>> listarUsuarios() {
        return ResponseEntity.ok(usuarioService.listarAtivos());
    }

    @GetMapping("/listarPorId/{id}")
    @Operation(summary = "Listar usuário ativo por ID", description = "Busca um usuário pelo seu ID, retornando apenas se estiver ativo.")
    public ResponseEntity<UsuarioDtoResponse> listarPorId(@PathVariable("id") Long id) {
        UsuarioDtoResponse usuario = usuarioService.listarPorId(id);
        return ResponseEntity.ok(usuario);
    }

    @PostMapping("/criar")
    @Operation(summary = "Criar novo usuário", description = "Cria um novo registro de usuário.")
    public ResponseEntity<UsuarioDtoResponse> criarUsuario(@Valid @RequestBody UsuarioDtoRequest usuarioDtoRequest) {
        UsuarioDtoResponse novoUsuario = usuarioService.criarUsuario(usuarioDtoRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoUsuario);
    }

    @PutMapping("/atualizar/{id}")
    @Operation(summary = "Atualizar usuário", description = "Atualiza os dados de um usuário ativo pelo seu ID.")
    public ResponseEntity<UsuarioDtoResponse> atualizarUsuario(
            @PathVariable("id") Long id,
            @Valid @RequestBody UsuarioDtoRequest usuarioDtoRequest) {
        UsuarioDtoResponse usuarioAtualizado = usuarioService.atualizarUsuario(id, usuarioDtoRequest);
        return ResponseEntity.ok(usuarioAtualizado);
    }

    @DeleteMapping("/deletar/{id}")
    @Operation(summary = "Deletar logicamente usuário", description = "Define o status do usuário como -1 (Apagado Lógico).")
    public ResponseEntity<Void> deletarUsuario(@PathVariable("id") Long id) {
        usuarioService.deletarUsuario(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/login")
    @Operation(summary = "Login de usuário", description = "Autentica o usuário e retorna um token JWT.")
    public ResponseEntity<RecoveryJwtTokenDto> authenticateUser(@RequestBody LoginUserDto loginUserDto) {
        RecoveryJwtTokenDto token = usuarioService.authenticateUser(loginUserDto);
        return new ResponseEntity<>(token, HttpStatus.OK);
    }

}
