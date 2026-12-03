public class CanalSMS implements CanalMensajeria {
    private static final int LIMITE_CARACTERES = 160;

    @Override
    public String getNombre() { return "SMS"; }

    @Override
    public boolean enviarMensaje(String destinatario, String texto) {
        // Se aceptan entre 8 y 15 dígitos, ignorando espacios y símbolos
        String digitos = destinatario == null ? "" : destinatario.replaceAll("\\D", "");
        if (digitos.length() < 8 || digitos.length() > 15) {
            System.out.println("[SMS] Número inválido: " + destinatario);
            return false;
        }
        String mensaje = texto;
        if (mensaje.length() > LIMITE_CARACTERES) {
            mensaje = mensaje.substring(0, LIMITE_CARACTERES - 3) + "...";
            System.out.println("[SMS] Aviso: el texto se recortó a " + LIMITE_CARACTERES + " caracteres.");
        }
        System.out.println("[SMS] Conectando con la pasarela sms.ejemplo.test...");
        System.out.println("[SMS] Enviando a " + destinatario + ": \"" + mensaje + "\"");
        System.out.println("[SMS] Mensaje aceptado por la red celular.");
        return true;
    }
}