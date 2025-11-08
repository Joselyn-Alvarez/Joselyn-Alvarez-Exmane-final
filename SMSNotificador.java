package notificaciones.implementaciones;

import notificaciones.interfaces.NotificacionSMS;

public class SMSNotificador implements NotificacionSMS {
    @Override
    public void enviarSMS(String numeroTelefono, String mensaje) {
        System.out.println("SMS a " + numeroTelefono + ": " + mensaje);
    }
}
