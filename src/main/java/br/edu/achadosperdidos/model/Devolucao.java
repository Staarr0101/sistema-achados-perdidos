package br.edu.achadosperdidos.model;

import br.edu.achadosperdidos.exception.RegraNegocioException;
import java.time.LocalDateTime;

public class Devolucao {
    private final long id;
    private final ObjetoEncontrado objeto;
    private final Pessoa proprietario;
    private final Pessoa responsavelEntrega;
    private final LocalDateTime dataDevolucao;
    private final ComprovanteDevolucao comprovante;

    public Devolucao(long id, ObjetoEncontrado objeto, Pessoa proprietario,
                     Pessoa responsavelEntrega, String observacao) {
        if (id < 0) throw new RegraNegocioException("O identificador da devolução não pode ser negativo.");
        if (objeto == null || proprietario == null || responsavelEntrega == null) {
            throw new RegraNegocioException("Objeto, proprietário e responsável são obrigatórios.");
        }
        if (objeto.getStatus() == StatusObjeto.DEVOLVIDO) {
            throw new RegraNegocioException("Este objeto já foi devolvido.");
        }
        this.id = id;
        this.objeto = objeto;
        this.proprietario = proprietario;
        this.responsavelEntrega = responsavelEntrega;
        this.dataDevolucao = LocalDateTime.now();
        // Composição: o comprovante é criado e pertence ao ciclo de vida desta devolução.
        this.comprovante = new ComprovanteDevolucao(observacao);
        this.objeto.atualizarStatus(StatusObjeto.DEVOLVIDO);
    }

    public long getId() { return id; }
    public ObjetoEncontrado getObjeto() { return objeto; }
    public Pessoa getProprietario() { return proprietario; }
    public Pessoa getResponsavelEntrega() { return responsavelEntrega; }
    public LocalDateTime getDataDevolucao() { return dataDevolucao; }
    public ComprovanteDevolucao getComprovante() { return comprovante; }
}
