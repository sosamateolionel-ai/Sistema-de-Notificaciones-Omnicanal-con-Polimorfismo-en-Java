public class CanalEmail implements CanalMensajeria {

    @Override
    public String getNombre() { return "EMAIL"; }

    @Override
    public boolean enviarMensaje(String destinatario, String texto) {
        if (destinatario == null || !destinatario.contains("@")) {
            System.out.println("[EMAIL] Dirección inválida: " + destinatario);
            return false;
        }
        System.out.println("[EMAIL] Conectando al servidor SMTP smtp.ejemplo.test:587...");
        System.out.println("[EMAIL] Autenticando con STARTTLS...");
        System.out.println("[EMAIL] Enviando a " + destinatario + ": \"" + texto + "\"");
        System.out.println("[EMAIL] 250 OK: mensaje en cola de entrega.");
        return true;
    }
}