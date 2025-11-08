package notificaciones.interfaces;

public interface NotificacionSMS {
    void enviarSMS(String numeroTelefono, String mensaje);
}
