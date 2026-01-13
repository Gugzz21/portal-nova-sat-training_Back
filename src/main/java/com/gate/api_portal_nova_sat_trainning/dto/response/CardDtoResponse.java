package com.gate.api_portal_nova_sat_trainning.dto.response;



import com.gate.api_portal_nova_sat_trainning.entity.RoleName;

public class CardDtoResponse {
    private Long id;
    private String titulo;
    private String descricao;
    private String imagem;
    private RoleName role;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getImagem() { return imagem; }
    public void setImagem(String imagem) { this.imagem = imagem; }
    public RoleName getRole() { return role; }
    public void setRole(RoleName role) { this.role = role; }
}
