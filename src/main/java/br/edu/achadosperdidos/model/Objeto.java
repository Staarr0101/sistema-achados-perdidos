package br.edu.achadosperdidos.model;

import br.edu.achadosperdidos.exception.RegraNegocioException;
import java.time.LocalDate;

public abstract class Objeto implements Identificavel {
    private final long id;
    private String descricao;
    private String categoria;
    private String marca;
    private String cor;
    private final LocalDate dataRegistro;
    private StatusObjeto status;

    protected Objeto(long id, String descricao, String categoria, String marca,
                     String cor, LocalDate dataRegistro, StatusObjeto status) {
        if (id < 0) throw new RegraNegocioException("O identificador do objeto não pode ser negativo.");
        this.id = id;
        setDescricao(descricao);
        setCategoria(categoria);
        this.marca = marca == null ? "" : marca.trim();
        this.cor = cor == null ? "" : cor.trim();
        if (dataRegistro == null || dataRegistro.isAfter(LocalDate.now())) {
            throw new RegraNegocioException("A data de registro é inválida.");
        }
        this.dataRegistro = dataRegistro;
        this.status = status == null ? StatusObjeto.ABERTO : status;
    }

    public long getId() { return id; }
    public String getDescricao() { return descricao; }
    public String getCategoria() { return categoria; }
    public String getMarca() { return marca; }
    public String getCor() { return cor; }
    public LocalDate getDataRegistro() { return dataRegistro; }
    public StatusObjeto getStatus() { return status; }

    public void setDescricao(String descricao) {
        if (descricao == null || descricao.isBlank() || descricao.trim().length() < 3) {
            throw new RegraNegocioException("A descrição deve ter pelo menos 3 caracteres.");
        }
        this.descricao = descricao.trim();
    }

    public void setCategoria(String categoria) {
        if (categoria == null || categoria.isBlank()) {
            throw new RegraNegocioException("Informe a categoria do objeto.");
        }
        this.categoria = categoria.trim();
    }

    public void atualizarStatus(StatusObjeto status) {
        if (status == null) throw new RegraNegocioException("Informe um status válido.");
        this.status = status;
    }

    @Override
    public String getIdentificador() {
        return "OBJETO-" + id;
    }

    public abstract String gerarResumo();
}
