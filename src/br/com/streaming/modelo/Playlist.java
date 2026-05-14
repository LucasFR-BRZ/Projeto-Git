package br.com.streaming.modelo;

import java.util.ArrayList;

public class Playlist
        extends ItemReproducao {

    private ArrayList<Musica> musicas;

    public Playlist(String nome) {

        super(nome);

        musicas = new ArrayList<>();
    }

    public void adicionarMusica(
            Musica musica
    ) {

        musicas.add(musica);
    }

    public ArrayList<Musica> getMusicas() {

        return musicas;
    }

    @Override
    public void reproduzir() {

        System.out.println(
                "\n🎧 Playlist: " + nome
        );

        for (Musica m : musicas) {

            m.reproduzir();
        }
    }

    @Override
    public void pausar() {

        System.out.println(
                "⏸ Playlist pausada"
        );
    }

    @Override
    public void parar() {

        System.out.println(
                "⏹ Playlist parada"
        );
    }

    @Override
    public int getDuracaoTotal() {

        int total = 0;

        for (Musica m : musicas) {

            total += m.getDuracaoSegundos();
        }

        return total;
    }
}