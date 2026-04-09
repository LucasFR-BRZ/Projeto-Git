import java.util.ArrayList;

public class Usuario {

    private String nome;
    private ArrayList<Playlist> playlists = new ArrayList<>();

    public String getNome() { return nome; }
    public ArrayList<Playlist> getPlaylists() { return playlists; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) throw new IllegalArgumentException("Nome invalido!");
        this.nome = nome.trim();
    }

    public void criarPlaylist(String nome) {
        playlists.add(new Playlist(nome));
    }

    public Playlist getPlaylist(int indice) {
        if (indice < 0 || indice >= playlists.size()) throw new IndexOutOfBoundsException("Playlist invalida!");
        return playlists.get(indice);
    }

    public void listarPlaylists() {
        if (playlists.isEmpty()) {
            System.out.println("Nenhuma playlist!");
            return;
        }
        for (int i = 0; i < playlists.size(); i++) {
            System.out.println(i + " - " + playlists.get(i).getNome());
        }
    }
}