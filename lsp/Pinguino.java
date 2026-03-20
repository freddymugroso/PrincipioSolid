package solid.lsp;


public class Pinguino extends Ave {

    private String habitat;

    public Pinguino(String nombre, String habitat) {
        super(nombre, "Pingüino");
        this.habitat = habitat;
    }

    @Override
    public void comer() {
        System.out.println( toString() + " come peces en las aguas de "
                + habitat + ".");
    }

    @Override
    public void hacerSonido() {
        System.out.println(toString() + " emite un graznido característico.");
    }

    public void nadar() {
        System.out.println(toString() + " nada velozmente en " + habitat + ".");
    }
}
