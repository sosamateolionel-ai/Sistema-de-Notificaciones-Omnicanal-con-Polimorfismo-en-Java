# Sistema de Notificaciones Omnicanal con Polimorfismo en Java

## Descripción

Este proyecto consiste en desarrollar un sistema de notificaciones omnicanal que permite enviar mensajes mediante diferentes canales de comunicación: correo electrónico (EMAIL), mensajes de texto (SMS) y notificaciones push (PUSH).

Mediante una interfaz llamada `CanalMensajeria`, todos los canales implementan un contrato común de envío, aunque cada uno utiliza sus propias reglas de validación y lógica de procesamiento.

La clase `ServicioNotificaciones` administra los envíos, permite realizar alertas masivas y registra estadísticas de mensajes entregados y fallidos por cada canal.

## Funcionamiento del programa

1. Se crean tres canales de mensajería: email, SMS y push.
2. Se instancia el servicio de notificaciones.
3. Se realizan tres envíos individuales exitosos, uno por cada canal.
4. Se intenta enviar un correo electrónico a una dirección inválida, generando un envío fallido.
5. Se ejecuta una alerta masiva por SMS dirigida a tres destinatarios.
6. Dos números son aceptados y uno es rechazado por no cumplir con la validación.
7. El servicio contabiliza los resultados de cada operación.
8. Finalmente, se muestra un resumen con el total de mensajes entregados y fallidos, junto con el detalle por canal.

## Clases principales

### `CanalMensajeria.java`

Interfaz que define el contrato común para todos los canales de comunicación.

Establece dos métodos:
- `enviarMensaje()`: intenta enviar un mensaje y devuelve `true` si fue aceptado por el proveedor.
- `getNombre()`: devuelve el nombre del canal de mensajería.

### `CanalEmail.java`

Implementa la interfaz `CanalMensajeria` y representa el envío de correos electrónicos.

Sus características son:
- Valida que el destinatario no sea `null` y contenga el carácter `@`.
- Simula la conexión con un servidor SMTP.
- Muestra mensajes de autenticación mediante STARTTLS.
- Informa si el mensaje fue aceptado para su entrega.

### `CanalSMS.java`

Implementa la interfaz `CanalMensajeria` y representa el envío de mensajes de texto.

Sus características son:
- Acepta números que contengan entre 8 y 15 dígitos.
- Ignora espacios y símbolos al contar los dígitos.
- Limita los mensajes a 160 caracteres.
- Si el texto supera el límite, conserva los primeros 157 caracteres y agrega puntos suspensivos.
- Simula la conexión con una pasarela de SMS.

### `CanalPush.java`

Implementa la interfaz `CanalMensajeria` y representa el envío de notificaciones push.

Sus características son:
- Comprueba que el destinatario no sea `null`.
- Valida que el token comience con el prefijo `device-`.
- Simula el envío de una notificación al servicio push.
- Muestra el contenido del mensaje en formato JSON.

### `ServicioNotificaciones.java`

Administra los envíos individuales y masivos.

Sus responsabilidades son:
- Enviar mensajes mediante cualquier objeto que implemente `CanalMensajeria`.
- Registrar los resultados de cada envío.
- Ejecutar alertas masivas a múltiples destinatarios.
- Contabilizar los mensajes entregados y fallidos.
- Mantener estadísticas independientes por canal mediante un `LinkedHashMap`.
- Mostrar un resumen general de los resultados.

### `Main.java`

Contiene el método principal del programa.

Crea los canales de comunicación, instancia el servicio y ejecuta distintos escenarios de envío, incluyendo destinatarios válidos e inválidos y una alerta masiva por SMS.

## Resultados esperados

El programa realiza ocho intentos de envío en total:

| Operación | Canal | Resultado |
|---|---|---|
| Envío individual a Laura Gómez | EMAIL | Entregado |
| Código de verificación | SMS | Entregado |
| Notificación de tareas pendientes | PUSH | Entregado |
| Envío a correo inválido | EMAIL | Fallido |
| Alerta masiva al primer número | SMS | Entregado |
| Alerta masiva al segundo número | SMS | Entregado |
| Alerta masiva a destinatario inválido | SMS | Fallido |

**Resumen final esperado:**

| Concepto | Resultado |
|---|---:|
| Mensajes entregados | 5 |
| Mensajes fallidos | 2 |
| Total de intentos | 7 |

**Detalle por canal:**

| Canal | Entregados | Fallidos |
|---|---:|---:|
| EMAIL | 1 | 1 |
| SMS | 3 | 1 |
| PUSH | 1 | 0 |

## Conceptos de programación aplicados

- **Interfaces:** definición de un contrato común mediante `CanalMensajeria`.
- **Implementación de interfaces:** las clases `CanalEmail`, `CanalSMS` y `CanalPush` implementan los métodos requeridos.
- **Polimorfismo:** el servicio trabaja con diferentes canales utilizando referencias de tipo `CanalMensajeria`.
- **Sobrescritura (`@Override`):** cada canal implementa su propia lógica de envío.
- **Encapsulamiento:** utilización de atributos privados y constantes.
- **Colecciones:** uso de `List` y `List.of()` para organizar destinatarios.
- **Mapas:** utilización de `LinkedHashMap` para almacenar estadísticas por canal.
- **Expresiones lambda:** uso de `computeIfAbsent()` para inicializar contadores automáticamente.
- **Arreglos:** utilización de arreglos de enteros para registrar entregas y fallos.
- **Validaciones:** comprobación de direcciones de correo, números telefónicos y tokens de dispositivos.
- **Programación modular:** separación de responsabilidades en diferentes clases.

## Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: IntelliJ IDEA.
- Versión requerida: Java 9 o superior.
- Colecciones: `List`, `List.of()` y `LinkedHashMap`.
- Programación Orientada a Objetos.

## Ejecución del proyecto

<img width="830" height="541" alt="image" src="https://github.com/user-attachments/assets/a3705328-694a-492f-8bbd-f918c8dc2b5b" />
<img width="633" height="645" alt="image" src="https://github.com/user-attachments/assets/e3cb411c-55c7-4daf-ae37-45c63bc5277b" />

## Estructura del proyecto

```text
NotificacionesOmnicanal/
│
├── CanalMensajeria.java
├── CanalEmail.java
├── CanalSMS.java
├── CanalPush.java
├── ServicioNotificaciones.java
├── Main.java
│
└── README.md
```

## Objetivo del ejercicio

Aplicar los conceptos de interfaces y polimorfismo en Java mediante el desarrollo de un sistema de notificaciones omnicanal que permita gestionar diferentes medios de comunicación, validar destinatarios, realizar envíos individuales y masivos, y registrar estadísticas de entrega.

## Autor

Desarrollado por **Mateo Lionel Sosa**.
