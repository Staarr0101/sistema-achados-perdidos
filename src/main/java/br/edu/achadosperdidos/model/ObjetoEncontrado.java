package br.edu.achadosperdidos.model;

import br.edu.achadosperdidos.exception.RegraNegocioException;
import java.time.LocalDate;

public class ObjetoEncontrado extends Objeto {
    private final LocalDate dataEncontro;
    private final Pessoa pessoaEncontrou;
    private final Local localEncontrado;

    public ObjetoEncontrado(long id, String descricao, String categoria, String marca, String cor,
                            LocalDate dataRegistro, LocalDate dataEncontro,
                            Pessoa pessoaEncontrou, Local localEncontrado) {
        super(id, descricao, categoria, marca, cor, dataRegistro, StatusObjeto.LOCALIZADO);
        if (dataEncontro == null || dataEncontro.isAfter(dataRegistro)) {
            throw new RegraNegocioException("A data do encontro não pode ser posterior ao registro.");
        }
        if (pessoaEncontrou == null || localEncontrado == null) {
            throw new RegraNegocioException("Objeto encontrado precisa de responsável e local.");
        }
        this.dataEncontro = dataEncontro;
        this.pessoaEncontrou = pessoaEncontrou;
        this.localEncontrado = localEncontrado;
    }

    public LocalDate getDataEncontro() { return dataEncontro; }
    public Pessoa getPessoaEncontrou() { return pessoaEncontrou; }
    public Local getLocalEncontrado() { return localEncontrado; }

    @Override
    public String gerarResumo() {
        return "[ENCONTRADO] " + getDescricao() + " (" + getCategoria() + ") — " + localEncontrado.getNome();
    }
}
