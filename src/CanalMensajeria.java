public interface CanalMensajeria {
    // Devuelve true si el mensaje fue entregado al proveedor
    boolean enviarMensaje(String destinatario, String texto);

    String getNombre();
}