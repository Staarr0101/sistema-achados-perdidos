package br.edu.achadosperdidos.model;

import br.edu.achadosperdidos.exception.RegraNegocioException;

public class Local {
    private final long id;
    private String nome;
    private String descricao;

    public Local(long id, String nome, String descricao) {
        if (id < 0) throw new RegraNegocioException("O identificador do local não pode ser negativo.");
        this.id = id;
        setNome(nome);
        this.descricao = descricao == null ? "" : descricao.trim();
    }

    public long getId() { return id; }
    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) throw new RegraNegocioException("Informe o nome do local.");
        this.nome = nome.trim();
    }
}
