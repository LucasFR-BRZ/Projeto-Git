import java.util.ArrayList;

public class Playlist {

    private String nome;
    private ArrayList<Musica> musicas = new ArrayList<>();

    public Playlist(String nome) {
        setNome(nome);
    }

    public String getNome() { return nome; }
    public ArrayList<Musica> getMusicas() { return musicas; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome invalido!");
        }
        this.nome = nome.trim();
    }

    // Adicionar música
    public void adicionarMusica(Musica musica) {
        if (musica == null) throw new IllegalArgumentException("Musica nao pode ser null!");
        musicas.add(musica);
    }

    // Remover música por índice
    public void removerMusica(int indice) {
        if (indice < 0 || indice >= musicas.size()) {
            throw new IndexOutOfBoundsException("Indice invalido!");
        }
        musicas.remove(indice);
    }

    // Listar músicas da playlist
    public void listarMusicas() {
        if (musicas.isEmpty()) {
            System.out.println("Nenhuma musica!");
            return;
        }
        for (int i = 0; i < musicas.size(); i++) {
            System.out.println("Indice: " + i);
            musicas.get(i).exibir();
        }
    }

    // Estatísticas
    public int getDuracaoTotal() {
        int total = 0;
        for (Musica m : musicas) total += m.getDuracaoSegundos();
        return total;
    }

    public int getQuantidadeMusicas() {
        return musicas.size();
    }
}