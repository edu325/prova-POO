package org.example.pessoas;

public class Vendedor {
    private Long id;
    private String codigoFuncionario;
    private String nomeCompleto;
    private String telefone;
    private String email;
    private Boolean supervisor = false;

    public Vendedor() {}
    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigoFuncionario() { return codigoFuncionario; }
    public void setCodigoFuncionario(String codigoFuncionario) { this.codigoFuncionario = codigoFuncionario; }
    public String getNomeCompleto() { return nomeCompleto; }
    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Boolean getSupervisor() { return supervisor; }
    public void setSupervisor(Boolean supervisor) { this.supervisor = supervisor; }
}
