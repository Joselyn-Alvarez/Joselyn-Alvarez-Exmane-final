package notificaciones.interfaces;

public interface NotificacionPush {
    void enviarPush(String dispositivoId, String mensaje);
}
