package com.gate.api_portal_nova_sat_trainning.dto.request;



import com.gate.api_portal_nova_sat_trainning.entity.RoleName;

public class CardDtoRequest {

    private String titulo;
    private String descricao;
    private String imagem;
    private RoleName role;

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getImagem() { return imagem; }
    public void setImagem(String imagem) { this.imagem = imagem; }
    public RoleName getRole() { return role; }
    public void setRole(RoleName role) { this.role = role; }
}
