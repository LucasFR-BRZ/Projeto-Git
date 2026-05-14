package br.com.streaming.modelo;

public class UsuarioFree
        extends Usuario {

    public UsuarioFree(
            String nome,
            String email
    ) {

        super(nome, email);
    }

    @Override
    public void reproduzirMusica(
            Musica musica
    ) {

        System.out.println(
                "📢 Anúncio antes da música"
        );

        super.reproduzirMusica(musica);
    }
}