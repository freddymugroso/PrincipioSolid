package solid.isp;


public abstract class EmpleadoBase {

    protected String nombre;
    protected String codigoEmpleado;

    public EmpleadoBase(String nombre, String codigoEmpleado) {
        this.nombre          = nombre;
        this.codigoEmpleado  = codigoEmpleado;
    }

    public String getNombre()         { return nombre; }
    public String getCodigoEmpleado() { return codigoEmpleado; }

    @Override
    public String toString() {
        return "[" + codigoEmpleado + "] " + nombre;
    }
}
