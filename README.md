# Smart Campus con RabbitMQ

Autor: Noel Del Río González

## Qué es

Sistema que recibe las medidas de los sensores de un campus y las procesa por colas de mensajes. La API publica cada
medida en RabbitMQ y responde al momento; después, dos consumidores independientes la guardan en MySQL y comprueban si
supera el umbral de su tipo de sensor para crear una alerta.

Si un consumidor falla, el mensaje se intenta procesar hasta tres veces y, si no lo consigue, pasa a una cola de errores.

```
simulador -> API -> RabbitMQ (exchange "measurements")
                      |-> measurements.persist -> consumidor de guardado -> MySQL
                      |-> measurements.alerts  -> consumidor de alertas  -> MySQL
                      (tras 3 intentos fallidos -> measurements.dlq)
```

## Tecnologías

Java 21, Spring Boot 3.5, Spring AMQP, Spring Data JPA, RabbitMQ 4, MySQL 8.4, Docker Compose, Swagger y PowerShell.

## Contenido

| Carpeta | Descripción |
| --- | --- |
| `smart-campus-middleware/` | La API y los dos consumidores (una sola imagen que se arranca con perfiles distintos) |
| `smart-campus-middleware/simulador/` | Script que simula los sensores y envía medidas, algunas por encima del umbral |
| `sql/` | Tablas y datos de ejemplo de MySQL |
| `postman/` | Colección de peticiones de Postman |

## Cómo arrancarlo

Hace falta Docker Desktop.

```bash
cd smart-campus-middleware
docker compose up -d --build --wait
```

La API queda en http://localhost:8081/api/sensors, Swagger en http://localhost:8081/swagger-ui.html y el panel de
RabbitMQ en http://localhost:15672 (usuario y contraseña `smartcampus`, solo para uso local).

Para enviar medidas de prueba, en PowerShell:

```powershell
.\simulador\simulador.ps1
```

Las alertas se ven en http://localhost:8081/api/alerts. Para pararlo todo: `docker compose down -v`.

## Licencia

MIT
