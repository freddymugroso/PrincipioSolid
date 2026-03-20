package solid.isp;


public class Gerente extends EmpleadoBase
        implements ILaborable, IDescansable, IPagable, IGestionable {

    private String areaGestion;
    private double salarioMensual;

    public Gerente(String nombre, String codigoEmpleado,
                   String areaGestion, double salarioMensual) {
        super(nombre, codigoEmpleado);
        this.areaGestion    = areaGestion;
        this.salarioMensual = salarioMensual;
    }

    @Override
    public void trabajar() {
        System.out.println( this + " supervisa y planifica estrategias "
                + "para el área de " + areaGestion + ".");
    }

    @Override
    public void tomarDescanso() {
        System.out.println( this + " toma un descanso ejecutivo de 15 minutos.");
    }

    @Override
    public void recibirPago(double montoPago) {
        System.out.printf(" recibe su paquete salarial mensual: $%.2f%n",
                this, montoPago);
    }

    @Override
    public void gestionarEquipo(int cantidadEmpleados) {
        System.out.println( this + " gestiona un equipo de "
                + cantidadEmpleados + " empleados en " + areaGestion + ".");
    }
}
