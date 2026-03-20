package solid.lsp;

import java.util.ArrayList;
import java.util.List;
public class DemoLSP {

    public static void ejecutar() {
      
        System.out.println("LSP - Principio de Sustitución de Liskov :");
    

        Loro    loro    = new Loro("Paco", "verde");
        Aguila  aguila  = new Aguila("Zeus", 2.4);
        Pinguino pinguino = new Pinguino("Tux", "la Antártida");

      
        System.out.println(" Todas las aves comen y hacen sonidoa (polimorfismo ):");
        List<Ave> todasLasAves = new ArrayList<>();
        todasLasAves.add(loro);
        todasLasAves.add(aguila);
        todasLasAves.add(pinguino);

        for (Ave ave : todasLasAves) {
            ave.comer();
            ave.hacerSonido();
        }
        System.out.println("Solo las aves voladoras invocan volar():");
        List<IVoladora> avesVoladoras = new ArrayList<>();
        avesVoladoras.add(loro);
        avesVoladoras.add(aguila);

        for (IVoladora voladora : avesVoladoras) {
            voladora.volar();
        }
        System.out.println("El Pingüino usa nadar() (sin romper LSP):");
        pinguino.nadar();
        System.out.println(" Sustitucion de Liskov: Ave puede ser Loro o Aguila sin problemas:");
        Ave aveSustituida = new Loro("Koki", "azul");
        aveSustituida.comer();
        aveSustituida.hacerSonido();
        System.out.println("LSP cumplido");
    }
}
