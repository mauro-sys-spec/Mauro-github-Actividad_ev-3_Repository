package restaurante;

public class NotificadorPedido implements ObservadorPedido {

    @Override
    public void actualizar(String mensaje) {
        System.out.println("[NOTIFICACION] " + mensaje);
    }
}