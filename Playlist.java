import java.util.ArrayList;

public class Playlist {
    String nome;                // nome da playlist
    ArrayList<Musica> musicas = new ArrayList<>(); // lista de musicas

    // add musica na lista
    void adicionarMusica(Musica musica) {
        musicas.add(musica);
    }

    // remove musica pelo indice
    void removerMusica(int indice) {
        if (indice >= 0 && indice < musicas.size()) {
            musicas.remove(indice);
        } else {
            System.out.println("indice invalido!");
        }
    }

    // mostra todas as musicas
    void listarMusicas() {
        if (musicas.isEmpty()) {
            System.out.println("nenhuma musica cadastrada!");
            return;
        }
        for (int i = 0; i < musicas.size(); i++) {
            System.out.println(i + ": ");
            musicas.get(i).exibir();
        }
    }

    // total de duracao em segundos
    int getDuracaoTotal() {
        int total = 0;
        for (Musica m : musicas) {
            total += m.duracaoSegundos;
        }
        return total;
    }

    // qtd de musicas
    int getQuantidadeMusicas() {
        return musicas.size();
    }
}