package solid.isp;

import java.util.ArrayList;
import java.util.List;

public class DemoISP {

    public static void ejecutar() {

        System.out.println(" ISP - Principio de Segregación de interfaces :");
   

        EmpleadoRegular empleado = new EmpleadoRegular(
                "Carloas Mendoza", "EMP-001", "Contabilidad", 1200.00);
        Gerente gerente = new Gerente(
                "Laura Torres", "GER-001", "Tecnologia", 3500.00);
        RobotIndustrial robot = new RobotIndustrial(
                "RoboEnsamblador", "ROB-001", "ARM-X9000", 450);

    
        System.out.println("ILaborable: todos los trabajadores ejecutan trabajar():");
        List<ILaborable> trabajadores = new ArrayList<>();
        trabajadores.add(empleado);
        trabajadores.add(gerente);
        trabajadores.add(robot);

        for (ILaborable t : trabajadores) {
            t.trabajar();
        }

        System.out.println("IDescansable: solo empleados humanos descansan:");
        List<IDescansable> descansables = new ArrayList<>();
        descansables.add(empleado);
        descansables.add(gerente);

        for (IDescansable d : descansables) {
            d.tomarDescanso();
        }


        System.out.println( robot + " no tiene nómina (es un robot).");

        System.out.println("IGestionable: gestión de personal:");
        gerente.gestionarEquipo(12);
        System.out.println( empleado + " no gestiona personal.");
        System.out.println( robot + " no gestiona personal.");

       
        System.out.println(" interfaces que le corresponden, sin métodos forzados.");
    }
}
