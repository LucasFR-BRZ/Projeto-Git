package br.com.streaming.modelo;

public class Musica
        extends ItemReproducao {

    private String artista;
    private int duracaoSegundos;
    private String genero;

    public Musica(
            String titulo,
            String artista,
            int duracaoSegundos,
            String genero
    ) {

        super(titulo);

        this.artista = artista;
        this.duracaoSegundos = duracaoSegundos;
        this.genero = genero;
    }

    public String getTitulo() {

        return nome;
    }

    public String getArtista() {

        return artista;
    }

    public int getDuracaoSegundos() {

        return duracaoSegundos;
    }

    public String getGenero() {

        return genero;
    }

    @Override
    public void reproduzir() {

        System.out.println(
                "🎵 Reproduzindo: " + nome
        );
    }

    @Override
    public void pausar() {

        System.out.println(
                "⏸ Música pausada"
        );
    }

    @Override
    public void parar() {

        System.out.println(
                "⏹ Música parada"
        );
    }

    @Override
    public int getDuracaoTotal() {

        return duracaoSegundos;
    }

    public void exibir() {

        System.out.println(
                "Título: " + nome
        );

        System.out.println(
                "Artista: " + artista
        );

        System.out.println(
                "Duração: " +
                        duracaoSegundos +
                        " segundos"
        );

        System.out.println(
                "Gênero: " + genero
        );
    }
}