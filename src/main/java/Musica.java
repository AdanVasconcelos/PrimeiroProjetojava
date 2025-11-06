public class Musica extends Comun{
    private String ritmo;

    public Musica(String titulo, int duracao, String genero, String ritmo) {
        super(titulo, duracao, genero);
        this.ritmo = ritmo;
    }

    public String getRitmo() {
        return ritmo;
    }

    public void setRitmo(String ritmo) {
        this.ritmo = ritmo;
    }


}

