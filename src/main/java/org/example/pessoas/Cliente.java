package org.example.pessoas;

public class Cliente {
    String nome;
    String cpf;
    int telefone;
    String dataNascimento;
    String endereco;

    void setCliente(String nome, String cpf, int telefone, String dataNascimento, String endereco) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.dataNascimento = dataNascimento;
        this.endereco = endereco;
    }

    void fazerPedido(String nomeProduto) {

    }
}