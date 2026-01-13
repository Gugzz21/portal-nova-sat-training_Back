package com.gate.api_portal_nova_sat_trainning.Usuario;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import com.gate.api_portal_nova_sat_trainning.repository.UsuarioRepository;
import com.gate.api_portal_nova_sat_trainning.service.UsuarioService;
import com.gate.api_portal_nova_sat_trainning.entity.Usuario;
import com.gate.api_portal_nova_sat_trainning.dto.request.UsuarioDtoRequest;
import com.gate.api_portal_nova_sat_trainning.dto.response.UsuarioDtoResponse;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository repository;

    @InjectMocks
    private UsuarioService service;

    @Test
    void deveCriarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNome("Lucas");
        usuario.setEmail("lucas@email.com");

        when(repository.save(any())).thenReturn(usuario);

        UsuarioDtoResponse response = service.criarUsuario(
                new UsuarioDtoRequest());

        assertEquals("Lucas", response.getNome());
    }
}
