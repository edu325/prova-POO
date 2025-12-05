package org.example.pessoas;

public class Empresa {

    public class Empresa {

        private Long id;
        private String cnpj;
        private String razaoSocial;
        private String nomeFantasia;
        private String telefone;
        private String email;


        private Endereco endereco;

        public Empresa() {}
        // getters e setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getCnpj() { return cnpj; }
        public void setCnpj(String cnpj) { this.cnpj = cnpj; }
        public String getRazaoSocial() { return razaoSocial; }
        public void setRazaoSocial(String razaoSocial) { this.razaoSocial = razaoSocial; }
        public String getNomeFantasia() { return nomeFantasia; }
        public void setNomeFantasia(String nomeFantasia) { this.nomeFantasia = nomeFantasia; }
        public String getTelefone() { return telefone; }
        public void setTelefone(String telefone) { this.telefone = telefone; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public Endereco getEndereco() { return endereco; }
        public void setEndereco(Endereco endereco) { this.endereco = endereco; }
    }
}
