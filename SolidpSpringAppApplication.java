package solid;


import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Scanner;
import solid.lsp.DemoLSP;
import solid.isp.DemoISP;
import solid.dip.DemoDIP;

@SpringBootApplication
public class SolidpSpringAppApplication {

	public static void main(String[] args) {
		  Scanner scanner = new Scanner(System.in);
	        int opcion = -1;

	        while (opcion != 0) {
	            
	            System.out.println("              MENU             ");
	            System.out.println("  1. LSP - Principio de Sustitución      ");
	            System.out.println("           de Liskov                     ");
	            System.out.println("  2. ISP - Principio de Segregación      ");
	            System.out.println("           de Interfaces                 ");
	            System.out.println("  3. DIP - Principio de Inversión        ");
	            System.out.println("           de Dependencias               ");
	            System.out.println("  0. Salir                               ");
	           
	            System.out.print("  Seleccione una opción: ");

	            try {
	                opcion = Integer.parseInt(scanner.nextLine().trim());
	            } catch (NumberFormatException e) {
	                opcion = -1;
	            }

	            switch (opcion) {
	                case 1:
	                    DemoLSP.ejecutar();
	                    break;
	                case 2:
	                    DemoISP.ejecutar();
	                    break;
	                case 3:
	                    DemoDIP.ejecutar();
	                    break;
	                case 4:
	                    System.out.println("\n Ejecutando los 3 principios \n");
	                    DemoLSP.ejecutar();
	                    DemoISP.ejecutar();
	                    DemoDIP.ejecutar();
	                    break;
	                case 0:
	                    System.out.println("\n  Gracias, hasta la vista");
	                    break;
	                default:
	                    System.out.println("\n Opción inválida. Intentalo de nuevo.");
	            }
	        }
	        scanner.close();
	    }
	}
