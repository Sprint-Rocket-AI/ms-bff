# ms-bff

BFF reactivo con Spring WebFlux + Spring Security (OAuth2 Resource Server) para autorizacion por roles.

## Objetivo de seguridad

La validacion funcional del token se ejecuta en `ValidationFilter`, desacoplada del proveedor IDaaS.

- `IdentityProviderConfig`: contrato de configuracion del proveedor activo.
- `TokenValidationPolicy`: contrato de reglas de validacion post-JWT decode.
- `ValidationFilter`: usa solo contratos; no depende de Cognito.
- Implementacion actual: Cognito (`CognitoIdentityProviderConfig` + `CognitoTokenValidationPolicy`).

Cuando se reemplace el IDaaS, solo debes inyectar otra implementacion de `IdentityProviderConfig` y `TokenValidationPolicy` (sin cambiar el filtro).

## Configuracion

`src/main/resources/application.yml`

- `app.security.provider` proveedor activo (por defecto `cognito`).
- `app.security.providers.cognito.*` issuer, audience, claim de roles y prefijo de autoridad.

Variables comunes:

- `AWS_COGNITO_REGION`
- `AWS_COGNITO_USER_POOL_ID`
- `AWS_COGNITO_AUDIENCE` (opcional)

## Endpoints de ejemplo

- `GET /api/public/ping` publico
- `GET /api/user/me` requiere `ROLE_USER`
- `GET /api/admin/panel` requiere `ROLE_ADMIN`

## Ejecutar pruebas

```bash
./mvnw test
```

## Ejecutar aplicacion

```bash
./mvnw spring-boot:run
```
