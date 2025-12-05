package org.example.financeiro;

public class Produto {
    private Long id;
    private String nome;
    private String descricao;
    private precoUnitario;
    private Integer estoque;



    public Produto() {}
    // getters e setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(precoUnitario) { this.precoUnitario = precoUnitario; }
    public Integer getEstoque() { return estoque; }
    public void setEstoque(Integer estoque) { this.estoque = estoque; }

}