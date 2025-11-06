import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Filme filme = new Filme(
                "Tropas estelares", 10, "Acao", "Micheal bay"

        );
        Musica musica = new Musica(
                "My love", 90, "dance", "swing"
        );
        Podcast podcast = new Podcast(
                "Pod pah", 80, "Talkshow", "Igao"
        );

        System.out.println(filme);
        System.out.println(musica);
        System.out.println(podcast); //
    }
}