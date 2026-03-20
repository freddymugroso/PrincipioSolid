package solid.lsp;


public class Aguila extends Ave implements IVoladora {

    private double envergaduraMetros;

    public Aguila(String nombre, double envergaduraMetros) {
        super(nombre, "Aguila");
        this.envergaduraMetros = envergaduraMetros;
    }

    @Override
    public void comer() {
        System.out.println(toString() + " caza y come pequeños mamiferos.");
    }

    @Override
    public void hacerSonido() {
        System.out.println(toString() + " emite un majeastuoso graznido.");
    }

    @Override
    public void volar() {
        System.out.println( toString() + " planea con una envergadura de "
                + envergaduraMetros + " metros.");
    }
}
