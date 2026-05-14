package br.com.streaming.modelo;

import br.com.streaming.servico.Baixavel;

import java.util.ArrayList;

public class UsuarioPremium
        extends Usuario
        implements Baixavel {

    private ArrayList<Musica>
            musicasBaixadas;

    public UsuarioPremium(
            String nome,
            String email
    ) {

        super(nome, email);

        musicasBaixadas =
                new ArrayList<>();
    }

    @Override
    public void baixar(
            Musica musica
    ) {

        if (
                !estaBaixada(musica)
        ) {

            musicasBaixadas.add(
                    musica
            );

            System.out.println(
                    "⬇ Música baixada"
            );
        }
    }

    @Override
    public void removerDownload(
            Musica musica
    ) {

        musicasBaixadas.remove(
                musica
        );
    }

    @Override
    public boolean estaBaixada(
            Musica musica
    ) {

        return musicasBaixadas
                .contains(musica);
    }

    @Override
    public int getTamanhoBaixados() {

        return musicasBaixadas.size();
    }
}