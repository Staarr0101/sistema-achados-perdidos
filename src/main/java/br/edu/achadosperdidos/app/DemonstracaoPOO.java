package br.edu.achadosperdidos.app;

import br.edu.achadosperdidos.model.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DemonstracaoPOO {

    public static void main(String[] args) {

        Pessoa pessoa = new Pessoa(
                1,
                "Ana Souza",
                "ana@instituicao.edu.br",
                "(61) 99999-0000"
        );

        Local local = new Local(
                1,
                "Biblioteca",
                "Biblioteca central da instituição"
        );

        List<Objeto> objetos = new ArrayList<>();

        objetos.add(new ObjetoPerdido(
                1,
                "Mochila preta",
                "Acessório",
                "Nike",
                "Preto",
                LocalDate.now(),
                LocalDate.now(),
                pessoa,
                local
        ));

        objetos.add(new ObjetoEncontrado(
                2,
                "Garrafa prata",
                "Garrafa",
                "Termolar",
                "Prata",
                LocalDate.now(),
                LocalDate.now(),
                pessoa,
                local
        ));

        System.out.println("=== DEMONSTRAÇÃO DE POLIMORFISMO ===");

        for (Objeto objeto : objetos) {
            System.out.println(objeto.gerarResumo());
        }
    }
}