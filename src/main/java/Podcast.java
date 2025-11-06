public class Podcast extends Comun {

      private String autor;

    public Podcast(String titulo, int duracao, String genero, String autor) {
        super(titulo, duracao, genero);
        if (autor.isBlank()){
            throw new IllegalArgumentException("O campo não pode ficar em branco");
        }
        this.autor = autor;
    }

    public String getAutor() {
        if (autor.isBlank()){
            throw new IllegalArgumentException("O campo não pode ficar em branco");
        }
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }


}