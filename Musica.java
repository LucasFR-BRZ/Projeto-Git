public class Musica {
    String titulo;      // nome da musica
    String artista;     // quem canta
    int duracaoSegundos; // duracao em segundos
    String genero;      // tipo da musica

    // mostra info da musica formatada
    void exibir() {
        System.out.println("TITULO: " + titulo);
        System.out.println("ARTISTA: " + artista);
        System.out.println("DURACAO: " + getDuracaoFormatada());
        System.out.println("GENERO: " + genero);
        System.out.println();
    }

    // retorna duracao no formato min:seg
    String getDuracaoFormatada() {
        int min = duracaoSegundos / 60;
        int seg = duracaoSegundos % 60;
        return String.format("%d:%02d", min, seg);
    }

    // checa se titulo contem a busca
    boolean contemTitulo(String busca) {
        return titulo.toLowerCase().contains(busca.toLowerCase());
    }

    // checa se artista contem a busca
    boolean contemArtista(String busca) {
        return artista.toLowerCase().contains(busca.toLowerCase());
    }
}
