package br.com.streaming.modelo;

import java.util.ArrayList;

public class Usuario {

    protected String nome;
    protected String email;

    protected ArrayList<Playlist>
            playlists;

    protected ArrayList<Musica>
            historico;

    protected int totalReproducoes;

    public Usuario(
            String nome,
            String email
    ) {

        this.nome = nome;
        this.email = email;

        playlists = new ArrayList<>();
        historico = new ArrayList<>();
    }

    public String getNome() {

        return nome;
    }

    public String getEmail() {

        return email;
    }

    public void reproduzirMusica(
            Musica musica
    ) {

        musica.reproduzir();

        historico.add(musica);

        totalReproducoes++;
    }

    public void criarPlaylist(
            String nome
    ) {

        playlists.add(
                new Playlist(nome)
        );
    }

    public int getTotalReproducoes() {

        return totalReproducoes;
    }
}