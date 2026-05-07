// ==========================================
// Playlist.java
// ==========================================

import java.util.ArrayList;

public class Playlist {

    protected String nome;

    protected ArrayList<Musica> musicas;

    protected String descricao;

    public Playlist(String nome) {

        this.nome = nome;

        this.descricao = "";

        this.musicas = new ArrayList<>();
    }

    public Playlist(
            String nome,
            String descricao
    ) {

        this.nome = nome;

        this.descricao = descricao;

        this.musicas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<Musica> getMusicas() {
        return musicas;
    }

    public void adicionarMusica(Musica musica) {

        musicas.add(musica);
    }

    public void listarMusicas() {

        if (musicas.isEmpty()) {

            System.out.println(
                    "Nenhuma musica!"
            );

            return;
        }

        for (int i = 0; i < musicas.size(); i++) {

            System.out.println(
                    "Indice: " + i
            );

            musicas.get(i).exibir();
        }
    }

    public void reproduzir() {

        System.out.println(
                "🎵 Reproduzindo playlist: " +
                        nome
        );

        for (Musica m : musicas) {

            System.out.println(
                    " ▶ " + m.getTitulo()
            );
        }
    }
}