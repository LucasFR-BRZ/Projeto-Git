import java.util.ArrayList;

public class Usuario {
    String nome;                 // nome do usuario
    ArrayList<Playlist> playlists = new ArrayList<>(); // lista de playlists

    // cria nova playlist e add na lista
    void criarPlaylist(String nome) {
        Playlist p = new Playlist();
        p.nome = nome;
        playlists.add(p);
    }

    // pega playlist pelo indice
    Playlist getPlaylist(int indice) {
        if (indice >= 0 && indice < playlists.size()) {
            return playlists.get(indice);
        } else {
            System.out.println("playlist nao encontrada!");
            return null;
        }
    }

    // lista todas as playlists
    void listarPlaylists() {
        if (playlists.isEmpty()) {
            System.out.println("nenhuma playlist criada!");
            return;
        }
        for (int i = 0; i < playlists.size(); i++) {
            System.out.println(i + ". " + playlists.get(i).nome);
        }
    }
}