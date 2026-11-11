package br.edu.achadosperdidos.model;

import br.edu.achadosperdidos.exception.RegraNegocioException;
import java.time.LocalDate;

public class ObjetoPerdido extends Objeto {
    private final LocalDate dataPerda;
    private final Pessoa solicitante;
    private final Local localPerda;

    public ObjetoPerdido(long id, String descricao, String categoria, String marca, String cor,
                         LocalDate dataRegistro, LocalDate dataPerda, Pessoa solicitante, Local localPerda) {
        super(id, descricao, categoria, marca, cor, dataRegistro, StatusObjeto.ABERTO);
        if (dataPerda == null || dataPerda.isAfter(dataRegistro)) {
            throw new RegraNegocioException("A data da perda não pode ser posterior ao registro.");
        }
        if (solicitante == null || localPerda == null) {
            throw new RegraNegocioException("Objeto perdido precisa de solicitante e local.");
        }
        this.dataPerda = dataPerda;
        this.solicitante = solicitante;
        this.localPerda = localPerda;
    }

    public LocalDate getDataPerda() { return dataPerda; }
    public Pessoa getSolicitante() { return solicitante; }
    public Local getLocalPerda() { return localPerda; }

    @Override
    public String gerarResumo() {
        return "[PERDIDO] " + getDescricao() + " (" + getCategoria() + ") — " + localPerda.getNome();
    }
}
