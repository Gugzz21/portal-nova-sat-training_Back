package com.gate.api_portal_nova_sat_trainning.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "role_user")
public class RoleUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_id")
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(name = "usuario_role")
    private UsuarioRole nome;

    // Getters e Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public UsuarioRole getNome() {
        return nome;
    }

    public void setNome(UsuarioRole nome) {
        this.nome = nome;
    }
}
