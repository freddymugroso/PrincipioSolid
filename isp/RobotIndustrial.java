package solid.isp;

public class RobotIndustrial extends EmpleadoBase
        implements ILaborable {

    private String modeloRobot;
    private int    velocidadOperacion;

    public RobotIndustrial(String nombre, String codigoEmpleado,
                            String modeloRobot, int velocidadOperacion) {
        super(nombre, codigoEmpleado);
        this.modeloRobot        = modeloRobot;
        this.velocidadOperacion = velocidadOperacion;
    }

    @Override
    public void trabajar() {
        System.out.println( this + " (Modelo: " + modeloRobot
                + ") opera a " + velocidadOperacion
                + " unidades/hora de forma autónoma.");
    }

   
}
