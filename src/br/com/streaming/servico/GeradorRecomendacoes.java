package br.com.streaming.servico;

import br.com.streaming.modelo.Musica;

import java.util.ArrayList;

public class GeradorRecomendacoes {

    public static ArrayList<Musica>
    buscarPorTitulo(
            ArrayList<Musica> musicas,
            String titulo
    ) {

        ArrayList<Musica>
                resultado =
                new ArrayList<>();

        for (Musica m : musicas) {

            if (
                    m.getTitulo()
                            .toLowerCase()
                            .contains(
                                    titulo.toLowerCase()
                            )
            ) {

                resultado.add(m);
            }
        }

        return resultado;
    }

    public static ArrayList<Musica>
    buscarPorArtista(
            ArrayList<Musica> musicas,
            String artista
    ) {

        ArrayList<Musica>
                resultado =
                new ArrayList<>();

        for (Musica m : musicas) {

            if (
                    m.getArtista()
                            .toLowerCase()
                            .contains(
                                    artista.toLowerCase()
                            )
            ) {

                resultado.add(m);
            }
        }

        return resultado;
    }
}