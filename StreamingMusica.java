// ==========================================
// StreamingMusica.java
// ==========================================

import java.util.ArrayList;
import java.util.Scanner;

public class StreamingMusica {

    static Scanner scanner =
            new Scanner(System.in);

    static ArrayList<Usuario>
            usuarios =
            new ArrayList<>();

    static Usuario usuarioLogado = null;

    static ArrayList<Musica>
            todasMusicas =
            new ArrayList<>();

    public static void main(String[] args) {

        carregarMusicas();

        int opcao;

        do {

            System.out.println(
                    "\n=== SISTEMA DE STREAMING ==="
            );

            System.out.println(
                    "1. Criar novo usuario"
            );

            System.out.println(
                    "2. Login"
            );

            System.out.println(
                    "3. Listar usuarios"
            );

            System.out.println(
                    "4. Estatisticas"
            );

            System.out.println(
                    "0. Sair"
            );

            System.out.print(
                    "\nEscolha: "
            );

            opcao =
                    Integer.parseInt(
                            scanner.nextLine()
                    );

            switch (opcao) {

                case 1:

                    criarUsuario();

                    break;

                case 2:

                    login();

                    break;

                case 3:

                    listarUsuarios();

                    break;

                case 4:

                    exibirEstatisticas();

                    break;

                case 0:

                    System.out.println(
                            "Saindo..."
                    );

                    break;

                default:

                    System.out.println(
                            "Opcao invalida!"
                    );
            }

        } while (opcao != 0);
    }

    public static void criarUsuario() {

        System.out.print("Nome: ");

        String nome =
                scanner.nextLine();

        System.out.print("Email: ");

        String email =
                scanner.nextLine();

        System.out.println(
                "\nTipo de conta:"
        );

        System.out.println("1. Free");

        System.out.println("2. Premium");

        int tipo =
                Integer.parseInt(
                        scanner.nextLine()
                );

        if (tipo == 1) {

            usuarios.add(
                    new UsuarioFree(
                            nome,
                            email
                    )
            );

        } else {

            System.out.print(
                    "Plano " +
                            "(Mensal/Anual/Familiar): "
            );

            String plano =
                    scanner.nextLine();

            usuarios.add(
                    new UsuarioPremium(
                            nome,
                            email,
                            plano
                    )
            );
        }

        System.out.println(
                "✅ Usuario criado!"
        );
    }

    public static void login() {

        if (usuarios.isEmpty()) {

            System.out.println(
                    "Nenhum usuario cadastrado!"
            );

            return;
        }

        System.out.println(
                "\nUsuarios cadastrados:"
        );

        for (int i = 0;
             i < usuarios.size();
             i++) {

            Usuario u =
                    usuarios.get(i);

            String tipo =
                    (u instanceof
                            UsuarioPremium)
                            ? "Premium"
                            : "Free";

            System.out.println(
                    (i + 1) +
                            ". " +
                            u.nome +
                            " (" +
                            tipo +
                            ")"
            );
        }

        System.out.print(
                "\nEscolha o usuario: "
        );

        int escolha =
                Integer.parseInt(
                        scanner.nextLine()
                ) - 1;

        if (
                escolha < 0 ||
                        escolha >= usuarios.size()
        ) {

            System.out.println(
                    "Usuario invalido!"
            );

            return;
        }

        usuarioLogado =
                usuarios.get(escolha);

        String tipo =
                (usuarioLogado instanceof
                        UsuarioPremium)
                        ? "Premium"
                        : "Free";

        System.out.println(
                "✅ Login realizado: " +
                        usuarioLogado.nome +
                        " (" +
                        tipo +
                        ")"
        );

        menuUsuario();
    }

    public static void listarUsuarios() {

        if (usuarios.isEmpty()) {

            System.out.println(
                    "Nenhum usuario cadastrado!"
            );

            return;
        }

        System.out.println(
                "\n=== USUARIOS ==="
        );

        for (int i = 0;
             i < usuarios.size();
             i++) {

            Usuario u =
                    usuarios.get(i);

            String tipo =
                    (u instanceof
                            UsuarioPremium)
                            ? "Premium"
                            : "Free";

            System.out.println(
                    (i + 1) +
                            ". " +
                            u.nome +
                            " (" +
                            tipo +
                            ")"
            );
        }
    }

    public static void menuUsuario() {

        int opcao;

        do {

            System.out.println(
                    "\n=== MENU USUARIO ==="
            );

            System.out.println(
                    "1. Criar playlist"
            );

            System.out.println(
                    "2. Criar playlist automatica"
            );

            System.out.println(
                    "3. Listar playlists"
            );

            System.out.println(
                    "4. Reproduzir playlist"
            );

            System.out.println(
                    "5. Ver historico"
            );

            if (
                    usuarioLogado instanceof
                            UsuarioPremium
            ) {

                System.out.println(
                        "6. Baixar musica"
                );

                System.out.println(
                        "7. Ver musicas baixadas"
                );
            }

            System.out.println(
                    "0. Logout"
            );

            System.out.print(
                    "\nEscolha: "
            );

            opcao =
                    Integer.parseInt(
                            scanner.nextLine()
                    );

            switch (opcao) {

                case 1:

                    criarPlaylist();

                    break;

                case 2:

                    criarPlaylistAutomatica();

                    break;

                case 3:

                    usuarioLogado
                            .listarPlaylists();

                    break;

                case 4:

                    tocarPlaylist();

                    break;

                case 5:

                    usuarioLogado
                            .exibirHistorico();

                    break;

                case 6:

                    if (
                            usuarioLogado
                                    instanceof
                                    UsuarioPremium
                    ) {

                        baixarMusica();
                    }

                    break;

                case 7:

                    if (
                            usuarioLogado
                                    instanceof
                                    UsuarioPremium
                    ) {

                        (
                                (
                                        UsuarioPremium
                                        )
                                        usuarioLogado
                        )
                                .listarMusicasBaixadas();
                    }

                    break;

                case 0:

                    System.out.println(
                            "Logout realizado!"
                    );

                    usuarioLogado = null;

                    break;

                default:

                    System.out.println(
                            "Opcao invalida!"
                    );
            }

        } while (opcao != 0);
    }

    public static void criarPlaylist() {

        System.out.print(
                "Nome da playlist: "
        );

        String nome =
                scanner.nextLine();

        usuarioLogado
                .criarPlaylist(nome);
    }

    public static void criarPlaylistAutomatica() {

        System.out.println(
                "\n=== PLAYLISTS AUTOMATICAS ==="
        );

        System.out.println(
                "1. Top 10 Mais Tocadas"
        );

        System.out.println(
                "2. Recomendadas para Voce"
        );

        System.out.println(
                "3. Adicionadas Recentemente"
        );

        System.out.print(
                "\nEscolha: "
        );

        int op =
                Integer.parseInt(
                        scanner.nextLine()
                );

        String criterio = "";

        String nome = "";

        switch (op) {

            case 1:

                criterio = "top";

                nome =
                        "Top 10 Mais Tocadas";

                break;

            case 2:

                criterio =
                        "recomendadas";

                nome =
                        "Recomendadas para Voce";

                break;

            case 3:

                criterio = "recentes";

                nome =
                        "Adicionadas Recentemente";

                break;

            default:

                System.out.println(
                        "Opcao invalida!"
                );

                return;
        }

        System.out.println(
                "\n🤖 Gerando playlist \"" +
                        nome +
                        "\"..."
        );

        PlaylistAutomatica p =
                new PlaylistAutomatica(
                        nome,
                        "Playlist automatica",
                        criterio
                );

        p.atualizar(todasMusicas);

        usuarioLogado
                .getPlaylists()
                .add(p);

        System.out.println(
                "✅ Playlist criada com " +
                        p.getMusicas().size() +
                        " musicas!"
        );
    }

    public static void tocarPlaylist() {

        usuarioLogado
                .listarPlaylists();

        System.out.print(
                "Escolha a playlist: "
        );

        int indice =
                Integer.parseInt(
                        scanner.nextLine()
                );

        Playlist p =
                usuarioLogado
                        .getPlaylist(indice);

        p.reproduzir();

        for (Musica m :
                p.getMusicas()) {

            usuarioLogado
                    .reproduzirMusica(m);
        }
    }

    public static void baixarMusica() {

        usuarioLogado
                .listarPlaylists();

        System.out.print(
                "Playlist: "
        );

        Playlist p =
                usuarioLogado
                        .getPlaylist(
                                Integer.parseInt(
                                        scanner.nextLine()
                                )
                        );

        p.listarMusicas();

        System.out.print(
                "Musica: "
        );

        Musica m =
                p.getMusicas().get(
                        Integer.parseInt(
                                scanner.nextLine()
                        )
                );

        if (
                usuarioLogado
                        instanceof
                        UsuarioPremium
        ) {

            (
                    (
                            UsuarioPremium
                            )
                            usuarioLogado
            )
                    .baixarMusica(m);
        }
    }

    public static void exibirEstatisticas() {

        int free = 0;

        int premium = 0;

        int reproducoesFree = 0;

        int reproducoesPremium = 0;

        for (Usuario u : usuarios) {

            if (
                    u instanceof UsuarioFree
            ) {

                free++;

                reproducoesFree +=
                        u.getTotalReproducoes();
            }

            if (
                    u instanceof
                            UsuarioPremium
            ) {

                premium++;

                reproducoesPremium +=
                        u.getTotalReproducoes();
            }
        }

        int totalUsuarios =
                usuarios.size();

        int totalReproducoes =
                reproducoesFree +
                        reproducoesPremium;

        System.out.println(
                "\n=== ESTATISTICAS DO SISTEMA ==="
        );

        System.out.println(
                "Total de usuarios: " +
                        totalUsuarios
        );

        System.out.println(
                "- Free: " +
                        free +
                        " usuarios"
        );

        System.out.println(
                "- Premium: " +
                        premium +
                        " usuarios"
        );

        System.out.println(
                "\nReproducoes totais: " +
                        totalReproducoes
        );

        if (totalReproducoes > 0) {

            double pFree =
                    (
                            reproducoesFree
                                    * 100.0
                    )
                            /
                            totalReproducoes;

            double pPremium =
                    (
                            reproducoesPremium
                                    * 100.0
                    )
                            /
                            totalReproducoes;

            System.out.println(
                    "- Free: " +
                            reproducoesFree +
                            " reproducoes (" +
                            String.format(
                                    "%.0f",
                                    pFree
                            ) +
                            "%)"
            );

            System.out.println(
                    "- Premium: " +
                            reproducoesPremium +
                            " reproducoes (" +
                            String.format(
                                    "%.0f",
                                    pPremium
                            ) +
                            "%)"
            );
        }

        System.out.println(
                "\nAnuncios exibidos: " +
                        UsuarioFree
                                .getTotalAnuncios()
        );
    }

    public static void carregarMusicas() {

        todasMusicas.add(
                new Musica(
                        "Thunderstruck",
                        "AC/DC",
                        292,
                        "rock"
                )
        );

        todasMusicas.add(
                new Musica(
                        "Billie Jean",
                        "Michael Jackson",
                        294,
                        "pop"
                )
        );

        todasMusicas.add(
                new Musica(
                        "Take Five",
                        "Dave Brubeck",
                        320,
                        "jazz"
                )
        );

        todasMusicas.add(
                new Musica(
                        "One More Time",
                        "Daft Punk",
                        300,
                        "eletronica"
                )
        );

        todasMusicas.add(
                new Musica(
                        "Lose Yourself",
                        "Eminem",
                        326,
                        "hip-hop"
                )
        );

        todasMusicas.add(
                new Musica(
                        "Fur Elise",
                        "Beethoven",
                        210,
                        "classica"
                )
        );
    }
}