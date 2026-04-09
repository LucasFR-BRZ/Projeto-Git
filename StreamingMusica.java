import java.util.Scanner;

public class StreamingMusica {

    static Scanner scanner = new Scanner(System.in);
    static Usuario usuario = new Usuario(); // usuario padrao

    public static void main(String[] args) {
        usuario.nome = "Usuario"; // nome padrao

        int opcao;
        do {
            menu();
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1: cadastrarMusica(); break;
                case 2: listarTodasMusicas(); break;
                case 3: buscarMusica(); break;
                case 4: criarPlaylist(); break;
                case 5: gerenciarPlaylists(); break;
                case 6: exibirEstatisticas(); break;
                case 0: System.out.println("Saindo do sistema..."); break;
                default: System.out.println("Opcao invalida!"); break;
            }

        } while (opcao != 0);
    }

    static void menu() {
        System.out.println("\n== SISTEMA DE STREAMING DE MUSICA ==");
        System.out.println("1. Cadastrar musica");
        System.out.println("2. Listar todas as musicas");
        System.out.println("3. Buscar musica");
        System.out.println("4. Criar playlist");
        System.out.println("5. Gerenciar playlists");
        System.out.println("6. Exibir estatisticas");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opcao: ");
    }

    // retorna primeira playlist criada (se nao tiver, avisa)
    static Playlist playlistAtual() {
        if (usuario.playlists.isEmpty()) {
            System.out.println("Nenhuma playlist criada ainda!");
            return null;
        }
        return usuario.playlists.get(0);
    }

    // 1️⃣ Cadastrar musica
    static void cadastrarMusica() {
        if (usuario.playlists.isEmpty()) {
            System.out.println("Crie uma playlist antes de adicionar musicas!");
            return;
        }

        Musica m = new Musica();

        System.out.print("Titulo: "); m.titulo = scanner.nextLine();
        System.out.print("Artista: "); m.artista = scanner.nextLine();
        System.out.print("Duracao (segundos): "); m.duracaoSegundos = Integer.parseInt(scanner.nextLine());
        System.out.print("Genero: "); m.genero = scanner.nextLine();

        playlistAtual().adicionarMusica(m);
        System.out.println("Musica adicionada na playlist: " + playlistAtual().nome);
    }

    // 2️⃣ Listar todas musicas
    static void listarTodasMusicas() {
        if (usuario.playlists.isEmpty()) {
            System.out.println("Nenhuma playlist criada!");
            return;
        }
        for (Playlist p : usuario.playlists) {
            System.out.println("\nPlaylist: " + p.nome);
            p.listarMusicas();
        }
    }

    // 3️⃣ Buscar musica (titulo ou artista)
    static void buscarMusica() {
        System.out.print("Busca por titulo ou artista: ");
        String busca = scanner.nextLine();
        boolean encontrou = false;

        for (Playlist p : usuario.playlists) {
            for (Musica m : p.musicas) {
                if (m.contemTitulo(busca) || m.contemArtista(busca)) {
                    System.out.println("Playlist: " + p.nome);
                    m.exibir();
                    encontrou = true;
                }
            }
        }

        if (!encontrou) System.out.println("Nenhuma musica encontrada!");
    }

    // 4️⃣ Criar Playlist
    static void criarPlaylist() {
        System.out.print("Digite o nome da nova playlist: ");
        String nome = scanner.nextLine();
        usuario.criarPlaylist(nome);
        System.out.println("Playlist criada: " + nome);
    }

    // 5️⃣ Gerenciar playlists
    static void gerenciarPlaylists() {
        if (usuario.playlists.isEmpty()) {
            System.out.println("Nenhuma playlist criada!");
            return;
        }

        System.out.println("Playlists disponiveis:");
        usuario.listarPlaylists();
        System.out.print("Escolha o indice da playlist pra gerenciar: ");
        int idx = Integer.parseInt(scanner.nextLine());

        Playlist p = usuario.getPlaylist(idx);
        if (p == null) return;

        System.out.println("1. Adicionar musica");
        System.out.println("2. Listar musicas");
        System.out.println("3. Remover musica");
        System.out.print("Escolha uma opcao: ");
        int op = Integer.parseInt(scanner.nextLine());

        switch (op) {
            case 1: 
                Musica m = new Musica();
                System.out.print("Titulo: "); m.titulo = scanner.nextLine();
                System.out.print("Artista: "); m.artista = scanner.nextLine();
                System.out.print("Duracao (segundos): "); m.duracaoSegundos = Integer.parseInt(scanner.nextLine());
                System.out.print("Genero: "); m.genero = scanner.nextLine();
                p.adicionarMusica(m);
                System.out.println("Musica adicionada!");
                break;
            case 2:
                p.listarMusicas();
                break;
            case 3:
                p.listarMusicas();
                System.out.print("Escolha indice pra remover: ");
                int i = Integer.parseInt(scanner.nextLine());
                p.removerMusica(i);
                System.out.println("Musica removida!");
                break;
            default:
                System.out.println("Opcao invalida!");
        }
    }

    // 6️⃣ Exibir estatisticas
    static void exibirEstatisticas() {
        if (usuario.playlists.isEmpty()) {
            System.out.println("Nenhuma playlist criada!");
            return;
        }

        for (Playlist p : usuario.playlists) {
            int total = p.getDuracaoTotal();
            int qtd = p.getQuantidadeMusicas();
            int min = total / 60;
            int seg = total % 60;

            System.out.println("\nPlaylist: " + p.nome);
            System.out.println("Qtd de musicas: " + qtd);
            System.out.println("Duracao total: " + String.format("%d:%02d", min, seg));
        }
    }
}
