package solid.lsp;


public class Loro extends Ave implements IVoladora {

    private String colorPlumaje;

    public Loro(String nombre, String colorPlumaje) {
        super(nombre, "Loro");
        this.colorPlumaje = colorPlumaje;
    }

    @Override
    public void comer() {
        System.out.println( toString() + " come semillas y frutas.");
    }

    @Override
    public void hacerSonido() {
        System.out.println(toString() + " dice: ¡Lorito quiere galleta!");
    }

    @Override
    public void volar() {
        System.out.println(toString() + " (plumaje " + colorPlumaje
                + ") vuela batiendo sus coloridas alas.");
    }
}
