package br.com.streaming.servico;

import br.com.streaming.modelo.Usuario;
import br.com.streaming.modelo.UsuarioFree;
import br.com.streaming.modelo.UsuarioPremium;

import java.util.ArrayList;

public class GeradorEstatisticas {

    public static void exibirEstatisticas(
            ArrayList<Usuario> usuarios
    ) {

        int free = 0;
        int premium = 0;

        int reproducoes = 0;

        for (Usuario u : usuarios) {

            if (
                    u instanceof UsuarioFree
            ) {

                free++;
            }

            if (
                    u instanceof UsuarioPremium
            ) {

                premium++;
            }

            reproducoes +=
                    u.getTotalReproducoes();
        }

        System.out.println(
                "\n=== ESTATÍSTICAS ==="
        );

        System.out.println(
                "Usuários Free: " + free
        );

        System.out.println(
                "Usuários Premium: " +
                        premium
        );

        System.out.println(
                "Total reproduções: " +
                        reproducoes
        );
    }
}