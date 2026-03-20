package solid.dip;

public class DemoDIP {

    public static void ejecutar() {
     
        System.out.println(" DIP - Principio de Inversión de Dependencias        ");


       
        INotificador notificadorEmail    = new NotificadorEmail("smtp.tienda.com");
        INotificador notificadorSMS      = new NotificadorSMS("Claro Ecuador");
        INotificador notificadorWhatsApp = new NotificadorWhatsApp("TOKEN-ABC123XYZ");

       
        System.out.println(" Notificación por Email:");
        GestorPedidos gestorEmail = new GestorPedidos("TiendaTech EC", notificadorEmail);
        gestorEmail.procesarPedido("PED-2025-001", "Andrea Calle",
                "andrea.calle@email.com", 149.99);
        gestorEmail.notificarEnvio("PED-2025-001", "andres.andrade@email.com", "TRKEC123456");

       
        System.out.println("Mismo gestor cambia canal a SMS (sin modificar GestorPedidos):");
        gestorEmail.cambiarNotificador(notificadorSMS);
        gestorEmail.procesarPedido("PED-2025-002", "María García",
                "+593 99 123 4567", 85.50);

        System.out.println("Nueva tienda usa WhatsApp desde el inicio:");
        GestorPedidos gestorWhatsApp = new GestorPedidos("ModaRapida GYE",
                notificadorWhatsApp);
        gestorWhatsApp.procesarPedido("PED-2025-010", "Carlos Ruiz",
                "+593 98 765 4321", 230.00);
        gestorWhatsApp.notificarEnvio("PED-2025-010", "+593 98 765 4321", "TRKWA789012");

        // poliorfismo
        System.out.println("INotificador (todos los canales):");
        INotificador[] canalesDisponibles = {
            notificadorEmail, notificadorSMS, notificadorWhatsApp
        };
        for (INotificador canal : canalesDisponibles) {
            System.out.print("  Canal activo: [" + canal.getTipoCanal() + "] → ");
            canal.enviarNotificacion("test@gmail.com",
                    "Prueba de canal", "Sistema operativo ");
        }
        System.out.println("    Nuevos canales se agregan sin modificar el módulo de alto nivel.");
    }
}
