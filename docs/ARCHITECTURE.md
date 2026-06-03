# bff - Arquitectura

Documento normativo para el servicio bff.

## 1. Estilo arquitectonico

- Arquitectura hexagonal (ports and adapters).
- Organización por slices (áreas de dominio).
- Separación de capas en cada slice: domain, application, infrastructure.

## 2. Estructura de paquetes

```
ms-bff/
├── commons/
│   ├── config/
│   ├── dtos/
│   └── microservices/
├── security/
│   └── infrastructure/
└── usuario/
	├── application/
	├── domain/
	└── infrastructure/

└── MsBffApplication
```

## 3. Reglas de dependencia

- domain no depende de nada externo.
- application depende de domain y ports.
- infrastructure depende de application, domain y DTOs.
- Cada slice es independiente (no hay dependencias cruzadas).

## 4. Naming

- Atributos: español (username, email, passwordTemporal).
- Métodos: inglés (execute, create, update, delete).
- Clases: UseCase, Controller, Adapter, Port, Request, Response.

## 5. Application (Use Cases)

- Una clase = un caso de uso, @Service.
- Método público: execute(...).
- Logging SLF4J: inicio y fin con placeholders en español.

## 6. DTOs

- Siempre record.
- @Schema en clase y campos.
- Bean Validation en Request.

## 7. Swagger

- Interfaz con @Tag y @Operation.
- Controller implementa interfaz (anotaciones solo en interfaz).
- Errores documentados: 400, 404.

## 8. Anti-patrones

- Sin Lombok.
- Sin @Autowired en campos.
- Sin anotaciones Swagger en controllers.
- Sin lógica de negocio en controllers.
