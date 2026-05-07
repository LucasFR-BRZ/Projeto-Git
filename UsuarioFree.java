// ==========================================
// UsuarioFree.java
// ==========================================

public class UsuarioFree
        extends Usuario {

    private static final int
            MAX_PLAYLISTS = 3;

    private int contadorReproducoes;

    private static int totalAnuncios = 0;

    public UsuarioFree(
            String nome,
            String email
    ) {

        super(nome, email);

        contadorReproducoes = 0;
    }

    @Override
    public void reproduzirMusica(
            Musica musica
    ) {

        contadorReproducoes++;

        if (
                contadorReproducoes % 3 == 0
        ) {

            exibirAnuncio();
        }

        super.reproduzirMusica(
                musica
        );
    }

    @Override
    public void criarPlaylist(
            String nome
    ) {

        if (
                playlists.size() >=
                        MAX_PLAYLISTS
        ) {

            System.out.println(
                    "❌ Limite de playlists!"
            );

            return;
        }

        playlists.add(
                new PlaylistPersonalizada(
                        nome
                )
        );

        System.out.println(
                "✅ Criada!"
        );
    }

    private void exibirAnuncio() {

        totalAnuncios++;

        System.out.println(
                "\n📢 ANUNCIO: " +
                        "Assine Premium!\n"
        );
    }

    public static int
    getTotalAnuncios() {

        return totalAnuncios;
    }
}