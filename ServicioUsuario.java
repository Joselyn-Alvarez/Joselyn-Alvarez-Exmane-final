// ServicioUsuario.java
package servicio;

import notificaciones.interfaces.NotificacionEmail;
import notificaciones.interfaces.NotificacionSMS;
import notificaciones.interfaces.NotificacionPush;

public class ServicioUsuario {
    private final NotificacionEmail email;
    private final NotificacionSMS sms;
    private final NotificacionPush push;

    public ServicioUsuario(NotificacionEmail email, NotificacionSMS sms, NotificacionPush push) {
        this.email = email;
        this.sms = sms;
        this.push = push;
    }

    public void notificarPorEmail(String destinatario, String mensaje) {
        email.enviarEmail(destinatario, mensaje);
    }

    public void notificarPorSMS(String numeroTelefono, String mensaje) {
        sms.enviarSMS(numeroTelefono, mensaje);
    }

    public void notificarPorPush(String dispositivoId, String mensaje) {
        push.enviarPush(dispositivoId, mensaje);
    }
}
