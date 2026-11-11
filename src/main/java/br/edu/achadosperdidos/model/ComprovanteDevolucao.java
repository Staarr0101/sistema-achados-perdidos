package br.edu.achadosperdidos.model;

import br.edu.achadosperdidos.exception.RegraNegocioException;
import java.util.UUID;

public class ComprovanteDevolucao {
    private final String codigo;
    private final String observacao;

    public ComprovanteDevolucao(String observacao) {
        this.codigo = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        if (observacao != null && observacao.length() > 300) {
            throw new RegraNegocioException("A observação do comprovante deve ter até 300 caracteres.");
        }
        this.observacao = observacao == null ? "" : observacao.trim();
    }

    public String getCodigo() { return codigo; }
    public String getObservacao() { return observacao; }
}
