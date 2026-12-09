# Sistema de Reservas de Espacios Academicos (`reservas-api`)

Proyecto Final — **Modelos de Programacion Orientada a Objetos (MPOO)**  
Facultad de Ingenieria, UNAM
Guerrero Hernandez Juan Carlos.

## Contexto del proyecto
La idea original del proyecto era un videojuego, planeado para un equipo. Mis dos compañeros dejaron de participar y, al quedarme solo y con poco tiempo, opté por un proyecto mucho menos ambicioso: esta API de reservas. Por eso lo desarrollo y presento de forma individual y el historial de commits es de una sola cuenta.

La realidad es que debido a limitaciones en tiempo y carga de trabajo usé Gemini (IA generativa) como apoyo para generar el código base. Yo lo revisé, lo desplegué y lo probé.

## 1. Descripcion
API REST desarrollada en **Java 25** y **Spring Boot 4.0.0** para gestionar la reserva de laboratorios, cubiculos y salas academicas. Se implementa un modelo de dominio rico con validacion de invariantes, control de limites por rol de usuario, prevencion de solapamiento de horarios y transiciones de estado (`PENDIENTE` -> `CONFIRMADA` -> `FINALIZADA` / `CANCELADA`).

## 2. Tecnologias y Versiones
- **Java:** 25 (Eclipse Temurin)
- **Framework:** Spring Boot 4.0.0 (Spring Web)
- **Gestor de dependencias:** Apache Maven 3.9+
- **Contenedorizacion:** Docker (Multi-stage build)
- **Despliegue:** Render Web Service

## 3. Arquitectura y Principios POO Aplicados
- `domain/`: Clases abstractas (`EntidadBase`), interfaces (`Identificable`, `Validable`), objeto de valor inmutable (`RangoHorario`), enumeraciones con comportamiento (`RolUsuario`) y entidades ricas (`Usuario`, `Sala`, `Reserva`).
- `repository/`: Contratos de persistencia (`UsuarioRepository`, `SalaRepository`, `ReservaRepository`) e implementaciones en memoria (`ConcurrentHashMap`) con datos precargados.
- `service/`: Logica de casos de uso y orquestacion de reglas de negocio (`UsuarioService`, `SalaService`, `ReservaService`).
- `controller/`: Endpoints RESTful con DTOs inmutables (`record`).
- `exception/`: Jerarquia de excepciones de dominio y manejo centralizado mediante `@RestControllerAdvice`.
- `config/`: Inyeccion de dependencias explicita (`AppConfig`) y configuracion CORS (`CorsConfig`).

## 4. Ejecucion Local
```bash
mvn spring-boot:run
```
La API estara disponible en `http://localhost:8080](https://proyecto-reservas-api.onrender.com](https://proyecto-reservas-api.onrender.com`.

## 5. Endpoints Principales

| Metodo | Endpoint | Descripcion |
| :--- | :--- | :--- |
| `GET` | `/api/health` | Verifica el estado del servicio |
| `GET` | `/api/usuarios` | Lista usuarios registrados (incluye datos precargados `usr-01`, `usr-02`, `usr-03`) |
| `POST` | `/api/usuarios` | Registra un nuevo usuario |
| `GET` | `/api/salas` | Lista salas disponibles (incluye datos precargados `sala-01`, `sala-02`, `sala-03`) |
| `POST` | `/api/salas` | Crea una nueva sala |
| `GET` | `/api/reservas` | Lista todas las reservas |
| `GET` | `/api/reservas/disponibilidad?salaId=sala-01&inicio=2026-12-10T10:00:00&fin=2026-12-10T12:00:00` | Consulta disponibilidad de una sala en un horario |
| `POST` | `/api/reservas` | Crea una reserva validando capacidad, cuota y empalmes |
| `PATCH` | `/api/reservas/{id}/confirmar` | Confirma una reserva pendiente |
| `PATCH` | `/api/reservas/{id}/cancelar` | Cancela una reserva y libera la cuota del usuario |
| `PATCH` | `/api/reservas/{id}/finalizar` | Marca una reserva confirmada como finalizada |

## 6. Ejemplo de Peticion (`POST /api/reservas`)
```json
{
  "usuarioId": "usr-01",
  "salaId": "sala-01",
  "inicio": "2026-12-10T10:00:00",
  "fin": "2026-12-10T12:00:00",
  "cantidadAsistentes": 15,
  "motivo": "Practica de circuitos digitales"
}
```

## Reglas de negocio
- Una reserva dura mínimo 30 minutos y máximo 4 horas; el fin debe ser posterior al inicio.
- No se permiten empalmes de horario en una misma sala.
- Los asistentes no pueden exceder la capacidad máxima de la sala.
- Cuota de reservas activas por rol: ESTUDIANTE 2, PROFESOR 5, ADMINISTRADOR 10.
- Estados de la reserva: PENDIENTE → CONFIRMADA → FINALIZADA, o CANCELADA (cancelar libera la cuota).

## Limitaciones
La persistencia es en memoria, así que los datos se reinician al reiniciar la aplicación (en la capa gratuita de Render, también cuando el servicio se suspende por inactividad).
