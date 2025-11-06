public class Podcast extends Comun {

    private String autor;

    public Podcast(String titulo, int duracao, String genero, String autor) {
        super(titulo, duracao, genero);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }


}