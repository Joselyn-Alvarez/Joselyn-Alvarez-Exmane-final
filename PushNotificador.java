package notificaciones.implementaciones;

import notificaciones.interfaces.NotificacionPush;

public class PushNotificador implements NotificacionPush {
    @Override
    public void enviarPush(String dispositivoId, String mensaje) {
        System.out.println("PUSH a " + dispositivoId + ": " + mensaje);
    }
}

