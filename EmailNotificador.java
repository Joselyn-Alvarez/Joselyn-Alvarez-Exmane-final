package notificaciones.implementaciones;

import notificaciones.interfaces.NotificacionEmail;

public class EmailNotificador implements NotificacionEmail {
    @Override
    public void enviarEmail(String destinatario, String mensaje) {
        System.out.println("EMAIL a " + destinatario + ": " + mensaje);
    }
}

