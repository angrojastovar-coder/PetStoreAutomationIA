# Documento Funcional — Sign In

## §1. Descripción General

La funcionalidad **Sign In** [https\://petstore.octoperf.com/actions/account](https://petstore.octoperf.com/actions/Catalog.action) permite a usuarios registrados autenticarse en la aplicación mediante credenciales válidas (usuario/email y contraseña), habilitando el acceso a funcionalidades protegidas como navegación completa del catálogo y operaciones de compra.

---

## §2. Alcance

### Incluye

- Autenticación mediante usuario/email \+ contraseña  
- Persistencia de sesión (Remember Me)  
- Redirección post login  
- Manejo de errores de autenticación  
- Acceso a recuperación de contraseña  
- Acceso a registro

### Excluye

- Registro de usuarios (Sign Up)  
- Recuperación de contraseña  
- Autenticación externa (SSO, OAuth)  
- Gestión de perfil

---

## §3. Objetivo

Permitir a usuarios autenticarse de forma segura y eficiente para acceder a funcionalidades privadas del sistema.

---

## §4. Actores Involucrados

- Usuario Registrado  
- Frontend  
- Backend  
- Servicio de Sesión  
- QA

---

## §5. Flujo Funcional

### Flujo Principal

1. Usuario accede al login  
2. Ingresa credenciales  
3. Hace clic en Sign In  
4. Sistema valida  
5. Sistema crea sesión  
6. Redirección al home

### Flujos Alternos

- Ir a registro  
- Recuperar contraseña

### Flujos de Excepción

- Credenciales inválidas  
- Campos vacíos  
- Error servidor

---

## §6. Datos y Contratos

### Entradas

- username/email (string, obligatorio)  
- password (string, obligatorio)  
- rememberMe (boolean, opcional)

### Salidas

- sessionId/token  
- userData  
- redirectUrl

### Errores

- AUTH\_001: Invalid credentials  
- AUTH\_002: Missing fields  
- AUTH\_003: Account locked  
- AUTH\_500: Internal error

---

## §7. Validaciones y Reglas de Negocio

- Campos obligatorios  
- Password oculto  
- Validación frontend/backend  
- Persistencia de sesión si aplica

---

## §8. Requisitos No Funcionales

- Seguridad: HTTPS, cifrado  
- Performance: \<2s respuesta  
- Usabilidad: mensajes claros  
- Compatibilidad: navegadores modernos

---

## §9. Integraciones

- Backend Auth API  
- Base de datos  
- Sistema de sesión  
- Servicio de email

---

## §10. Supuestos y Restricciones

- Usuario registrado  
- Backend disponible  
- Sin MFA ni login social

---

## §12. Criterios de Aceptación

### Login exitoso

Dado usuario válido  
Cuando inicia sesión  
Entonces accede al sistema

### Credenciales inválidas

Dado usuario incorrecto  
Cuando intenta login  
Entonces ve error

### Campos vacíos

Dado campos vacíos  
Cuando intenta login  
Entonces sistema bloquea acción

### Remember Me

Dado opción activada  
Cuando inicia sesión  
Entonces sesión persiste