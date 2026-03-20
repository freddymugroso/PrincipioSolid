package solid.dip;

class NotificadorEmail implements INotificador {

    private String servidorSmtp;

    public NotificadorEmail(String servidorSmtp) {
        this.servidorSmtp = servidorSmtp;
    }

    @Override
    public void enviarNotificacion(String destinatario, String asunto, String mensaje) {
        System.out.println(" [EMAIL via " + servidorSmtp + "]");
        System.out.println("     Para  : " + destinatario);
        System.out.println("     Asunto: " + asunto);
        System.out.println("     Cuerpo: " + mensaje);
    }

    @Override
    public String getTipoCanal() { return "Email"; }
}

class NotificadorSMS implements INotificador {

    private String proveedorTelefonia;

    public NotificadorSMS(String proveedorTelefonia) {
        this.proveedorTelefonia = proveedorTelefonia;
    }

    public void enviarNotificacion(String destinatario, String asunto, String mensaje) {
        System.out.println(" [SMS via " + proveedorTelefonia + "]");
        System.out.println("     Número: " + destinatario);
        System.out.println("     Texto : " + asunto + " - " + mensaje);
    }

    @Override
    public String getTipoCanal() { return "SMS"; }
}

class NotificadorWhatsApp implements INotificador {

    private String apiToken;

    public NotificadorWhatsApp(String apiToken) {
        this.apiToken = apiToken;
    }

    @Override
    public void enviarNotificacion(String destinatario, String asunto, String mensaje) {
        System.out.println("  [WApp token=" + apiToken.substring(0, 6) );
        System.out.println("  Contacto: " + destinatario);
        System.out.println("  Mensaje : " + asunto + ": " + mensaje);
    }

    @Override
    public String getTipoCanal() { return "WhatsApp"; }
}
