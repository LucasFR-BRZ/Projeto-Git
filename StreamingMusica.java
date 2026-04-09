import java.util.Scanner;

public class StreamingMusica {

    static Scanner scanner = new Scanner(System.in);
    static Usuario usuario = new Usuario();

    public static void main(String[] args) {

        usuario.setNome("Usuario");

        int opcao;

        do {
            try {
                menu();
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1: criarPlaylist(); break;
                    case 2: gerenciarPlaylist(); break;
                    case 3: listarTodasMusicas(); break;
                    case 4: buscarMusica(); break;
                    case 5: exibirEstatisticas(); break;
                    case 0: System.out.println("Saindo..."); break;
                    default: System.out.println("Opcao invalida!");
                }

            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
                opcao = -1;
            }

        } while (opcao != 0);
    }

    static void menu() {
        System.out.println("\n1. Criar Playlist");
        System.out.println("2. Gerenciar Playlist");
        System.out.println("3. Listar TODAS as musicas");
        System.out.println("4. Buscar musica");
        System.out.println("5. Estatisticas");
        System.out.println("0. Sair");
        System.out.print("Opcao: ");
    }

    static void criarPlaylist() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        usuario.criarPlaylist(nome);
    }

    static void gerenciarPlaylist() {
        usuario.listarPlaylists();
        System.out.print("Escolha indice: ");
        int idx = Integer.parseInt(scanner.nextLine());

        Playlist p = usuario.getPlaylist(idx);

        System.out.println("1. Adicionar musica");
        System.out.println("2. Remover musica");
        System.out.println("3. Listar musicas");
        int op = Integer.parseInt(scanner.nextLine());

        switch (op) {
            case 1: cadastrarMusica(p); break;
            case 2:
                p.listarMusicas();
                System.out.print("Indice: ");
                int i = Integer.parseInt(scanner.nextLine());
                p.removerMusica(i);
                break;
            case 3: p.listarMusicas(); break;
        }
    }

    static void cadastrarMusica(Playlist p) {
        System.out.print("Titulo: ");
        String t = scanner.nextLine();

        System.out.print("Artista: ");
        String a = scanner.nextLine();

        System.out.print("Duracao (segundos): ");
        int d = Integer.parseInt(scanner.nextLine());

        System.out.print("Genero: ");
        String g = scanner.nextLine();

        Musica m = new Musica(t, a, d, g);
        p.adicionarMusica(m);
    }

    static void listarTodasMusicas() {
        if (usuario.getPlaylists().isEmpty()) {
            System.out.println("Nenhuma playlist!");
            return;
        }
        for (Playlist p : usuario.getPlaylists()) {
            System.out.println("\nPlaylist: " + p.getNome());
            p.listarMusicas();
        }
    }

    static void buscarMusica() {
        if (usuario.getPlaylists().isEmpty()) {
            System.out.println("Nenhuma playlist!");
            return;
        }

        System.out.print("Digite titulo ou artista: ");
        String busca = scanner.nextLine();

        boolean encontrou = false;

        for (Playlist p : usuario.getPlaylists()) {
            for (Musica m : p.getMusicas()) {
                if (m.contemTitulo(busca) || m.contemArtista(busca)) {
                    System.out.println("\nPlaylist: " + p.getNome());
                    m.exibir();
                    encontrou = true;
                }
            }
        }

        if (!encontrou) System.out.println("Nenhuma musica encontrada!");
    }

    static void exibirEstatisticas() {
        if (usuario.getPlaylists().isEmpty()) {
            System.out.println("Nenhuma playlist!");
            return;
        }

        for (Playlist p : usuario.getPlaylists()) {
            int total = p.getDuracaoTotal();
            int qtd = p.getQuantidadeMusicas();
            int min = total / 60;
            int seg = total % 60;

            System.out.println("\nPlaylist: " + p.getNome());
            System.out.println("Quantidade: " + qtd);
            System.out.println("Duracao total: " + String.format("%d:%02d", min, seg));
        }
    }
}