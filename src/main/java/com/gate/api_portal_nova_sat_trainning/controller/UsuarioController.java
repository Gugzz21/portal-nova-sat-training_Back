package com.gate.api_portal_nova_sat_trainning.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/usuario")
@CrossOrigin("*")
@Tag(name = "Usuario", description = "Endpoint de Usuario")
public class UsuarioController {

}
