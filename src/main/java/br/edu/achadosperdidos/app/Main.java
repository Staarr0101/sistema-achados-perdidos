package br.edu.achadosperdidos.app;

import br.edu.achadosperdidos.model.*;
import br.edu.achadosperdidos.exception.RegraNegocioException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            Pessoa pessoa = new Pessoa(1, "Ana Souza", "ana@instituicao.edu.br", "(61) 99999-1111");
            Local biblioteca = new Local(1, "Biblioteca", "Balcão principal");

            List<Objeto> objetos = new ArrayList<>();
            objetos.add(new ObjetoPerdido(
                    1, "Garrafa térmica azul", "Garrafa", "Stanley", "Azul",
                    LocalDate.now(), LocalDate.now(), pessoa, biblioteca));
            objetos.add(new ObjetoEncontrado(
                    2, "Estojo preto com zíper", "Estojo", "Sem marca", "Preto",
                    LocalDate.now(), LocalDate.now(), pessoa, biblioteca));

            System.out.println("=== Demonstração de polimorfismo ===");
            for (Objeto objeto : objetos) {
                // O método executado depende da classe concreta do objeto.
                System.out.println(objeto.gerarResumo());
            }

            System.out.println("Identificador da pessoa: " + pessoa.getIdentificador());
        } catch (RegraNegocioException ex) {
            System.err.println("Não foi possível executar: " + ex.getMessage());
        }
    }
}
