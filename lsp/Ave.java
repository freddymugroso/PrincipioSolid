package solid.lsp;

public abstract class Ave {

    protected String nombre;
    protected String especie;

    public Ave(String nombre, String especie) {
        this.nombre  = nombre;
        this.especie = especie;
    }

  
    public abstract void comer();
    public abstract void hacerSonido();

    public String getNombre()  { return nombre; }
    public String getEspecie() { return especie; }

    @Override
    public String toString() {
        return especie + " llamado/a \"" + nombre + "\"";
    }
}
