import java.util.Scanner;

public class StreamingMusica {

    static Scanner scanner = new Scanner(System.in);
    static Usuario usuario;

    public static void main(String[] args) {

        login();

        int opcao;

        do {
            try {
                menu();
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {

                    case 1: tocar(); break;
                    case 2: usuario.exibirHistorico(); break;
                    case 3: criarPlaylist(); break;

                    case 4:
                        if (usuario instanceof UsuarioFree) {
                            fazerUpgrade();
                        } else {
                            baixarMusica();
                        }
                        break;

                    case 5:
                        if (usuario instanceof UsuarioPremium) {
                            verMusicasBaixadas();
                        } else {
                            System.out.println("Opcao invalida!");
                        }
                        break;

                    case 0: System.out.println("Saindo..."); break;

                    default: System.out.println("Opcao invalida!");
                }

            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
                opcao = -1;
            }

        } while (opcao != 0);
    }

    static void login() {
        System.out.println("=== LOGIN ===");
        System.out.println("1 - Usuario Free");
        System.out.println("2 - Usuario Premium");
        System.out.print("Escolha: ");

        int op = Integer.parseInt(scanner.nextLine());

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        if (op == 2) {
            System.out.print("Plano: ");
            String plano = scanner.nextLine();
            usuario = new UsuarioPremium(nome, email, plano);
        } else {
            usuario = new UsuarioFree(nome, email);
        }
    }

    static void menu() {
        if (usuario instanceof UsuarioFree) {
            System.out.println("\n--- MENU FREE ---");
            System.out.println("1 Reproduzir música");
            System.out.println("2 Ver histórico");
            System.out.println("3 Criar playlist (máx. 3)");
            System.out.println("4 💎 Fazer upgrade para Premium");
            System.out.println("0 Sair");
        } else {
            System.out.println("\n--- MENU PREMIUM ---");
            System.out.println("1 Reproduzir música (Alta Qualidade)");
            System.out.println("2 Ver histórico");
            System.out.println("3 Criar playlist (ilimitado)");
            System.out.println("4 Baixar música");
            System.out.println("5 Ver músicas baixadas");
            System.out.println("0 Sair");
        }
        System.out.print("Opcao: ");
    }

    static void criarPlaylist() {
        System.out.print("Nome: ");
        usuario.criarPlaylist(scanner.nextLine());
    }

    static void tocar() {
        usuario.listarPlaylists();
        System.out.print("Playlist: ");
        Playlist p = usuario.getPlaylist(Integer.parseInt(scanner.nextLine()));

        p.listarMusicas();
        System.out.print("Musica: ");
        Musica m = p.getMusicas().get(Integer.parseInt(scanner.nextLine()));

        usuario.reproduzirMusica(m);
    }

    static void fazerUpgrade() {
        System.out.print("Plano: ");
        String plano = scanner.nextLine();

        usuario = new UsuarioPremium(usuario.nome, usuario.email, plano);

        System.out.println("✅ Agora você é Premium!");
    }

    static void baixarMusica() {
        usuario.listarPlaylists();
        System.out.print("Playlist: ");
        Playlist p = usuario.getPlaylist(Integer.parseInt(scanner.nextLine()));

        p.listarMusicas();
        System.out.print("Musica: ");
        Musica m = p.getMusicas().get(Integer.parseInt(scanner.nextLine()));

        ((UsuarioPremium) usuario).baixarMusica(m);
    }

    static void verMusicasBaixadas() {
        ((UsuarioPremium) usuario).listarMusicasBaixadas();
    }
}