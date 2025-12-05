package org.example.financeiro;

public class Produto {
    private String nome;
    private String descricao;
    private double valorUnitario;
    private double qtdEstoque;

    void Produto(String nome, String descricao, double valorUnitario, double qtdEstoque) {
        this.nome = nome;
        this.descricao = descricao;
        this.valorUnitario = valorUnitario;
        this.qtdEstoque = qtdEstoque;
    }

    public void criarPedido(String nomeProduto, String descricaoProduto) {
        nomeProduto = nome;
        descricaoProduto = descricao;


    }
}
