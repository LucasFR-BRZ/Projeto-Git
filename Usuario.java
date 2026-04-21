import java.util.ArrayList;

public class Usuario {

    protected String nome;
    protected String email;
    protected ArrayList<Playlist> playlists;
    protected ArrayList<Musica> historicoReproducao;

    public Usuario(String nome, String email) {
        setNome(nome);
        setEmail(email);
        playlists = new ArrayList<>();
        historicoReproducao = new ArrayList<>();
    }

    public void reproduzirMusica(Musica musica) {
        System.out.println("🎵 Reproduzindo: " + musica.getTitulo());
        historicoReproducao.add(musica);
    }

    public void exibirHistorico() {
        System.out.println("\n--- HISTÓRICO ---");
        for (Musica m : historicoReproducao) {
            m.exibir();
        }
    }

    public void criarPlaylist(String nome) {
        playlists.add(new Playlist(nome));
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

    public Playlist getPlaylist(int i) {
        if (i < 0 || i >= playlists.size()) {
            throw new IndexOutOfBoundsException("Playlist invalida!");
        }
        return playlists.get(i);
    }

    public ArrayList<Playlist> getPlaylists() {
        return playlists;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome invalido!");
        }
        this.nome = nome.trim();
    }

    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email invalido!");
        }
        this.email = email.trim();
    }
}