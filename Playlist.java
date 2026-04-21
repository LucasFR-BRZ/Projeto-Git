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

    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
    }

    public void adicionarMusica(String t, String a, int d, String g) {
        musicas.add(new Musica(t, a, d, g));
    }

    public void removerMusica(int indice) {
        musicas.remove(indice);
    }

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

    public int getDuracaoTotal() {
        int total = 0;
        for (Musica m : musicas) total += m.getDuracaoSegundos();
        return total;
    }

    public int getQuantidadeMusicas() {
        return musicas.size();
    }
}