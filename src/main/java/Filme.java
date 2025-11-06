public class Filme extends Comun {

private String diretor;

    public Filme(String titulo, int duracao, String genero, String diretor) {
        super(titulo, duracao, genero);
        this.diretor = diretor;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }


}
//