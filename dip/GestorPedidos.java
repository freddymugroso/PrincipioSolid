package solid.dip;

import java.util.ArrayList;
import java.util.List;


public class GestorPedidos {

    private final String nombreTienda;
    private INotificador notificador;           
    private List<String> historialPedidos;

    
    public GestorPedidos(String nombreTienda, INotificador notificador) {
        this.nombreTienda    = nombreTienda;
        this.notificador     = notificador;
        this.historialPedidos = new ArrayList<>();
    }

    public void cambiarNotificador(INotificador nuevoNotificador) {
        System.out.println("  ↔ Canal cambiado de [" + notificador.getTipoCanal()
                + "] a [" + nuevoNotificador.getTipoCanal() + "]");
        this.notificador = nuevoNotificador;
    }

    public void procesarPedido(String numeroPedido, String clienteNombre,
                                String clienteContacto, double totalPedido) {
        
        historialPedidos.add(numeroPedido);
        System.out.printf("%n Pedido %s procesado por %s — Total: $%.2f%n",
                numeroPedido, nombreTienda, totalPedido);

        
        String asunto  = "Pedido " + numeroPedido + " confirmado - " + nombreTienda;
        String cuerpo  = "Hola " + clienteNombre
                + ", su pedido fue procesado exitosamente. Total: $" + totalPedido;
        notificador.enviarNotificacion(clienteContacto, asunto, cuerpo);
    }

    public void notificarEnvio(String numeroPedido, String clienteContacto,
                                String codigoRastreo) {
        String asunto = "Su pedido " + numeroPedido + " está en camino";
        String cuerpo = "Código de rastreo: " + codigoRastreo
                + ". Estimado de entrega: 2-3 días hábiles.";
        notificador.enviarNotificacion(clienteContacto, asunto, cuerpo);
    }

    public int getTotalPedidos() { return historialPedidos.size(); }
}
