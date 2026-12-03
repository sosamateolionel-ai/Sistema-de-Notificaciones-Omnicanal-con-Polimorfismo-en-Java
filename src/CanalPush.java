public class CanalPush implements CanalMensajeria {

    @Override
    public String getNombre() { return "PUSH"; }

    @Override
    public boolean enviarMensaje(String destinatario, String texto) {
        if (destinatario == null || !destinatario.startsWith("device-")) {
            System.out.println("[PUSH] Token de dispositivo inválido: " + destinatario);
            return false;
        }
        System.out.println("[PUSH] Solicitando entrega al servicio push.ejemplo.test...");
        System.out.println("[PUSH] Payload: {\"to\": \"" + destinatario + "\", \"body\": \"" + texto + "\"}");
        System.out.println("[PUSH] 200 OK: notificación entregada al dispositivo.");
        return true;
    }
}