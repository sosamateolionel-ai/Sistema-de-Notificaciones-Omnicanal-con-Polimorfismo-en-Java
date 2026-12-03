import java.util.List;

public class Main {
    public static void main(String[] args) {
        CanalMensajeria email = new CanalEmail();
        CanalMensajeria sms = new CanalSMS();
        CanalMensajeria push = new CanalPush();

        ServicioNotificaciones servicio = new ServicioNotificaciones();

        System.out.println("=== SERVICIO DE NOTIFICACIONES ===\n");
        servicio.enviar(email, "laura.gomez@empresa.test", "La reunión de equipo se movió a las 15:00.");
        servicio.enviar(sms, "+54 9 11 5550 0101", "Su código de verificación es 482913.");
        servicio.enviar(push, "device-7F3A-92C1", "Tenés 3 tareas pendientes de aprobación.");
        servicio.enviar(email, "correo-sin-arroba", "Aviso importante"); // destinatario inválido

        System.out.println("=== ALERTA MASIVA ===");
        servicio.enviarMasivo(sms,
                List.of("+54 9 11 5550 0202", "+54 9 11 5550 0303", "abc"),
                "Mantenimiento programado esta noche.");

        System.out.println("\n=== RESUMEN ===");
        servicio.mostrarResumen();
    }
}