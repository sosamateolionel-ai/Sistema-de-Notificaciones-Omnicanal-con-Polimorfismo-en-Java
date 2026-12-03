import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ServicioNotificaciones {
    // Por canal: posición 0 = entregados, posición 1 = fallidos
    private Map<String, int[]> estadisticas = new LinkedHashMap<>();

    // Recibe cualquier CanalMensajeria: no depende de ninguna tecnología concreta
    public boolean enviar(CanalMensajeria canal, String destinatario, String texto) {
        System.out.println("[SERVICIO] Despachando por " + canal.getNombre() + " a " + destinatario);
        boolean ok = canal.enviarMensaje(destinatario, texto); // cada canal usa su protocolo
        System.out.println("[SERVICIO] Resultado: " + (ok ? "ENTREGADO" : "FALLIDO"));
        System.out.println();

        int[] contador = estadisticas.computeIfAbsent(canal.getNombre(), k -> new int[2]);
        contador[ok ? 0 : 1]++;
        return ok;
    }

    // Alerta masiva: el mismo texto a varios destinatarios por un mismo canal
    public int enviarMasivo(CanalMensajeria canal, List<String> destinatarios, String texto) {
        System.out.println("[SERVICIO] Alerta masiva por " + canal.getNombre() +
                " a " + destinatarios.size() + " destinatarios.");
        int entregados = 0;
        for (String destinatario : destinatarios) {
            if (enviar(canal, destinatario, texto)) {
                entregados++;
            }
        }
        System.out.println("[SERVICIO] Alerta masiva finalizada: " + entregados +
                " de " + destinatarios.size() + " entregados.");
        return entregados;
    }

    public void mostrarResumen() {
        int entregados = 0;
        int fallidos = 0;
        for (int[] c : estadisticas.values()) {
            entregados += c[0];
            fallidos += c[1];
        }
        System.out.println("Mensajes entregados: " + entregados);
        System.out.println("Mensajes fallidos: " + fallidos);
        System.out.println("Detalle por canal:");
        for (Map.Entry<String, int[]> e : estadisticas.entrySet()) {
            System.out.println("   - " + e.getKey() + ": " + e.getValue()[0] +
                    " entregado(s), " + e.getValue()[1] + " fallido(s)");
        }
    }
}