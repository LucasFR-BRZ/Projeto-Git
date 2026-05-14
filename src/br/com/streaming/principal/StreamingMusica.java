package br.com.streaming.principal;

import br.com.streaming.modelo.Musica;
import br.com.streaming.modelo.Usuario;
import br.com.streaming.modelo.UsuarioFree;
import br.com.streaming.modelo.UsuarioPremium;
import br.com.streaming.servico.GeradorEstatisticas;
import br.com.streaming.servico.GeradorRecomendacoes;

import java.util.ArrayList;
import java.util.Scanner;

public class StreamingMusica {

    public static void main(String[] args) {

        Scanner scanner =
                new Scanner(System.in);

        ArrayList<Musica>
                musicas =
                new ArrayList<>();

        ArrayList<Usuario>
                usuarios =
                new ArrayList<>();

        carregarMusicas(musicas);

        int opcao;

        do {

            exibirMenu();

            opcao =
                    Integer.parseInt(
                            scanner.nextLine()
                    );

            switch (opcao) {

                case 1:

                    criarUsuario(
                            scanner,
                            usuarios
                    );

                    break;

                case 2:

                    listarUsuarios(
                            usuarios
                    );

                    break;

                case 3:

                    buscarPorTitulo(
                            scanner,
                            musicas
                    );

                    break;

                case 4:

                    buscarPorArtista(
                            scanner,
                            musicas
                    );

                    break;

                case 5:

                    reproduzirMusica(
                            scanner,
                            usuarios,
                            musicas
                    );

                    break;

                case 6:

                    baixarMusica(
                            scanner,
                            usuarios,
                            musicas
                    );

                    break;

                case 7:

                    GeradorEstatisticas
                            .exibirEstatisticas(
                                    usuarios
                            );

                    break;

                case 0:

                    System.out.println(
                            "Sistema encerrado"
                    );

                    break;

                default:

                    System.out.println(
                            "Opção inválida"
                    );
            }

        } while (opcao != 0);
    }

    public static void exibirMenu() {

        System.out.println(
                "\n=== SISTEMA STREAMING ==="
        );

        System.out.println(
                "1. Criar usuário"
        );

        System.out.println(
                "2. Listar usuários"
        );

        System.out.println(
                "3. Buscar por título"
        );

        System.out.println(
                "4. Buscar por artista"
        );

        System.out.println(
                "5. Reproduzir música"
        );

        System.out.println(
                "6. Baixar música"
        );

        System.out.println(
                "7. Ver estatísticas"
        );

        System.out.println(
                "0. Sair"
        );

        System.out.print(
                "Escolha: "
        );
    }

    public static void criarUsuario(
            Scanner scanner,
            ArrayList<Usuario> usuarios
    ) {

        System.out.print(
                "Nome: "
        );

        String nome =
                scanner.nextLine();

        System.out.print(
                "Email: "
        );

        String email =
                scanner.nextLine();

        System.out.println(
                "\n1. Free"
        );

        System.out.println(
                "2. Premium"
        );

        System.out.print(
                "Escolha: "
        );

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

            usuarios.add(
                    new UsuarioPremium(
                            nome,
                            email
                    )
            );
        }

        System.out.println(
                "Usuário criado"
        );
    }

    public static void listarUsuarios(
        ArrayList<Usuario> usuarios
) {

    if (usuarios.isEmpty()) {

        System.out.println(
                "Nenhum usuário"
        );

        return;
    }

    for (
            int i = 0;
            i < usuarios.size();
            i++
    ) {

        Usuario u =
                usuarios.get(i);

        String tipo;

        if (
                u instanceof UsuarioPremium
        ) {

            tipo = "Premium";

        } else {

            tipo = "Free";
        }

        System.out.println(
                i +
                " - " +
                u.getNome() +
                " (" +
                tipo +
                ")"
        );
    }
}

    public static void carregarMusicas(
            ArrayList<Musica> musicas
    ) {

        musicas.add(
                new Musica(
                        "Thunderstruck",
                        "AC/DC",
                        292,
                        "rock"
                )
        );

        musicas.add(
                new Musica(
                        "Billie Jean",
                        "Michael Jackson",
                        294,
                        "pop"
                )
        );

        musicas.add(
                new Musica(
                        "Take Five",
                        "Dave Brubeck",
                        320,
                        "jazz"
                )
        );
    }

    public static void buscarPorTitulo(
            Scanner scanner,
            ArrayList<Musica> musicas
    ) {

        System.out.print(
                "Digite o título: "
        );

        String titulo =
                scanner.nextLine();

        ArrayList<Musica>
                resultado =
                GeradorRecomendacoes
                        .buscarPorTitulo(
                                musicas,
                                titulo
                        );

        exibirResultado(resultado);
    }

    public static void buscarPorArtista(
            Scanner scanner,
            ArrayList<Musica> musicas
    ) {

        System.out.print(
                "Digite o artista: "
        );

        String artista =
                scanner.nextLine();

        ArrayList<Musica>
                resultado =
                GeradorRecomendacoes
                        .buscarPorArtista(
                                musicas,
                                artista
                        );

        exibirResultado(resultado);
    }

    public static void exibirResultado(
            ArrayList<Musica> musicas
    ) {

        if (musicas.isEmpty()) {

            System.out.println(
                    "Nenhuma música encontrada"
            );

            return;
        }

        for (Musica m : musicas) {

            m.exibir();
        }
    }

    public static void reproduzirMusica(
            Scanner scanner,
            ArrayList<Usuario> usuarios,
            ArrayList<Musica> musicas
    ) {

        if (usuarios.isEmpty()) {

            System.out.println(
                    "Nenhum usuário"
            );

            return;
        }

        listarUsuarios(usuarios);

        System.out.print(
                "Escolha usuário: "
        );

        int usuarioIndice =
                Integer.parseInt(
                        scanner.nextLine()
                );

        Usuario usuario =
                usuarios.get(usuarioIndice);

        listarMusicas(musicas);

        System.out.print(
                "Escolha música: "
        );

        int musicaIndice =
                Integer.parseInt(
                        scanner.nextLine()
                );

        usuario.reproduzirMusica(
                musicas.get(musicaIndice)
        );
    }

    public static void baixarMusica(
            Scanner scanner,
            ArrayList<Usuario> usuarios,
            ArrayList<Musica> musicas
    ) {

        if (usuarios.isEmpty()) {

            System.out.println(
                    "Nenhum usuário"
            );

            return;
        }

        listarUsuarios(usuarios);

        System.out.print(
                "Escolha usuário: "
        );

        int usuarioIndice =
                Integer.parseInt(
                        scanner.nextLine()
                );

        Usuario usuario =
                usuarios.get(usuarioIndice);

        if (
                !(usuario instanceof UsuarioPremium)
        ) {

            System.out.println(
                    "Apenas Premium pode baixar"
            );

            return;
        }

        listarMusicas(musicas);

        System.out.print(
                "Escolha música: "
        );

        int musicaIndice =
                Integer.parseInt(
                        scanner.nextLine()
                );

        (
                (UsuarioPremium) usuario
        ).baixar(
                musicas.get(musicaIndice)
        );
    }

    public static void listarMusicas(
            ArrayList<Musica> musicas
    ) {

        for (
                int i = 0;
                i < musicas.size();
                i++
        ) {

            System.out.println(
                    "\nÍndice: " + i
            );

            musicas
                    .get(i)
                    .exibir();
        }
    }
}