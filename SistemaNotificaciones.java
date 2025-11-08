package com.mycompany.sistemanotificaciones;

import servicio.ServicioUsuario;
import notificaciones.implementaciones.EmailNotificador;
import notificaciones.implementaciones.SMSNotificador;
import notificaciones.implementaciones.PushNotificador;

public class SistemaNotificaciones {
    public static void main(String[] args) {
        ServicioUsuario servicio = new ServicioUsuario(
            new EmailNotificador(),
            new SMSNotificador(),
            new PushNotificador()
        );

        servicio.notificarPorEmail("usuario@example.com", "Bienvenido a la plataforma");
        servicio.notificarPorSMS("+50212345678", "Tu código es 1234");
        servicio.notificarPorPush("device123", "Tienes una nueva alerta");
    }
}
