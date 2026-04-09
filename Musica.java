import java.util.Arrays;
import java.util.List;

public class Musica {

    private String titulo;
    private String artista;
    private int duracaoSegundos;
    private String genero;

    // Gêneros válidos (case-insensitive)
    private static final List<String> GENEROS_VALIDOS = Arrays.asList(
            "pop", "rock", "jazz", "eletronica", "hip-hop", "classica"
    );

    public Musica(String titulo, String artista, int duracaoSegundos, String genero) {
        setTitulo(titulo);
        setArtista(artista);
        setDuracaoSegundos(duracaoSegundos);
        setGenero(genero);
    }

    // GETTERS
    public String getTitulo() { return titulo; }
    public String getArtista() { return artista; }
    public int getDuracaoSegundos() { return duracaoSegundos; }
    public String getGenero() { return genero; }

    // SETTERS COM VALIDAÇÃO
    public void setTitulo(String titulo) {
        this.titulo = validarTexto(titulo, "Titulo");
    }

    public void setArtista(String artista) {
        this.artista = validarTexto(artista, "Artista");
    }

    public void setDuracaoSegundos(int duracaoSegundos) {
        if (duracaoSegundos <= 0 || duracaoSegundos >= 3600) {
            throw new IllegalArgumentException("Duracao invalida!");
        }
        this.duracaoSegundos = duracaoSegundos;
    }

    public void setGenero(String genero) {
        if (genero == null) throw new IllegalArgumentException("Genero invalido!");
        String g = genero.trim().toLowerCase();
        if (!GENEROS_VALIDOS.contains(g)) {
            throw new IllegalArgumentException("Genero invalido!");
        }
        this.genero = g;
    }

    // Valida texto não nulo nem vazio
    private String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " invalido!");
        }
        return valor.trim();
    }

    // Exibir info da música
    public void exibir() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Artista: " + artista);
        System.out.println("Duracao: " + getDuracaoFormatada());
        System.out.println("Genero: " + genero);
        System.out.println();
    }

    // Retorna duração formatada mm:ss
    public String getDuracaoFormatada() {
        int min = duracaoSegundos / 60;
        int seg = duracaoSegundos % 60;
        return String.format("%d:%02d", min, seg);
    }

    // Buscar título ou artista
    public boolean contemTitulo(String busca) {
        return titulo.toLowerCase().contains(busca.toLowerCase());
    }

    public boolean contemArtista(String busca) {
        return artista.toLowerCase().contains(busca.toLowerCase());
    }
}