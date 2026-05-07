// ==========================================
// Usuario.java
// ==========================================

import java.util.ArrayList;

public class Usuario {

    protected String nome;

    protected String email;

    protected ArrayList<Playlist> playlists;

    protected ArrayList<Musica>
            historicoReproducao;

    protected int totalReproducoes;

    public Usuario(
            String nome,
            String email
    ) {

        this.nome = nome;

        this.email = email;

        playlists = new ArrayList<>();

        historicoReproducao =
                new ArrayList<>();

        totalReproducoes = 0;
    }

    public void reproduzirMusica(
            Musica musica
    ) {

        System.out.println(
                "🎵 Reproduzindo: " +
                        musica.getTitulo()
        );

        historicoReproducao.add(musica);

        totalReproducoes++;
    }

    public void exibirHistorico() {

        System.out.println(
                "\n--- HISTORICO ---"
        );

        for (Musica m :
                historicoReproducao) {

            m.exibir();
        }
    }

    public void criarPlaylist(
            String nome
    ) {

        playlists.add(
                new PlaylistPersonalizada(
                        nome
                )
        );
    }

    public void listarPlaylists() {

        if (playlists.isEmpty()) {

            System.out.println(
                    "Nenhuma playlist!"
            );

            return;
        }

        for (int i = 0;
             i < playlists.size();
             i++) {

            System.out.println(
                    i + " - " +
                            playlists.get(i).getNome()
            );
        }
    }

    public Playlist getPlaylist(int i) {

        if (i < 0 ||
                i >= playlists.size()) {

            throw new
                    IndexOutOfBoundsException(
                    "Playlist invalida!"
            );
        }

        return playlists.get(i);
    }

    public ArrayList<Playlist>
    getPlaylists() {

        return playlists;
    }

    public int getTotalReproducoes() {

        return totalReproducoes;
    }
}