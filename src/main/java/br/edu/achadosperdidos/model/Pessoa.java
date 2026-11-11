package br.edu.achadosperdidos.model;

import br.edu.achadosperdidos.exception.RegraNegocioException;

public class Pessoa implements Identificavel {
    private final long id;
    private String nome;
    private String email;
    private String telefone;

    public Pessoa(long id, String nome, String email, String telefone) {
        if (id < 0) throw new RegraNegocioException("O identificador da pessoa não pode ser negativo.");
        this.id = id;
        setNome(nome);
        setEmail(email);
        setTelefone(telefone);
    }

    public long getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) throw new RegraNegocioException("Informe o nome da pessoa.");
        this.nome = nome.trim();
    }

    public void setEmail(String email) {
        if (email == null || !email.matches("^[\\w.+-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) {
            throw new RegraNegocioException("Informe um e-mail válido.");
        }
        this.email = email.trim().toLowerCase();
    }

    public void setTelefone(String telefone) {
        this.telefone = (telefone == null || telefone.isBlank()) ? null : telefone.trim();
    }

    @Override
    public String getIdentificador() {
        return "PESSOA-" + id;
    }
}
