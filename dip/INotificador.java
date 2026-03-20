package solid.dip;

public interface INotificador {

    void enviarNotificacion(String destinatario, String asunto, String mensaje);
    String getTipoCanal();
}
