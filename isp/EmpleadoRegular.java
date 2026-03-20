package solid.isp;

public class EmpleadoRegular extends EmpleadoBase
        implements ILaborable, IDescansable, IPagable {

    private String departamento;
    private double salarioMensual;

    public EmpleadoRegular(String nombre, String codigoEmpleado,
                            String departamento, double salarioMensual) {
        super(nombre, codigoEmpleado);
        this.departamento   = departamento;
        this.salarioMensual = salarioMensual;
    }

    @Override
    public void trabajar() {
        System.out.println( this + " trabaja en el dpto. de "
                + departamento + " cumpliendo su jornada diaria.");
    }

    @Override
    public void tomarDescanso() {
        System.out.println(this + " toma su descanso de 30 minutos.");
    }

    @Override
    public void recibirPago(double montoPago) {
        System.out.printf(" recibe su salario mensual: $%.2f%n", this, montoPago);
    }
}
