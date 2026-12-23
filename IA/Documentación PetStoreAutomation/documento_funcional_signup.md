# Documento Funcional — Sign Up (New Account)

## §1. Descripción General
La funcionalidad **Sign Up** https://petstore.octoperf.com/account/new permite a usuarios nuevos crear una cuenta en la aplicación registrando sus credenciales (userId y contraseña), sus datos personales y de dirección, y sus preferencias de perfil, habilitando el acceso a funcionalidades protegidas como navegación completa del catálogo y operaciones de compra.

---

## §2. Alcance

### Incluye
- Alta de credenciales (userId + contraseña + confirmación)  
- Captura de datos personales y dirección  
- Preferencias de perfil (idioma, categoría favorita, MyList, MyBanner)  
- Validación de contraseña y campos obligatorios  
- Manejo de errores de registro  
- Redirección post registro  

### Excluye
- Autenticación de usuarios (Sign In)  
- Recuperación de contraseña  
- Edición posterior del perfil  
- Verificación de cuenta por email  
- Autenticación externa (SSO, OAuth)  

---

## §3. Objetivo
Permitir que un nuevo usuario cree una cuenta de forma segura y eficiente para acceder a funcionalidades privadas del sistema.

---

## §4. Actores Involucrados

- Usuario nuevo  
- Frontend  
- Backend  
- Servicio de Cuenta  
- QA  

---

## §5. Flujo Funcional

### Flujo Principal
1. Usuario accede al formulario de registro  
2. Ingresa credenciales (userId, contraseña y confirmación)  
3. Ingresa datos personales y dirección  
4. Selecciona preferencias de perfil  
5. Hace clic en Save  
6. Sistema valida  
7. Sistema crea la cuenta  
8. Redirección al home  

### Flujos Alternos
- Ir a Sign In  
- Limpiar formulario  
- Cambiar idioma o categoría favorita  

### Flujos de Excepción
- userId ya existente  
- Contraseñas no coinciden  
- Campos obligatorios vacíos  
- Email con formato inválido  
- Error servidor  

---

## §6. Datos y Contratos

### Entradas
- userId (string, obligatorio)  
- password (string, obligatorio)  
- confirmPassword (string, obligatorio)  
- firstName (string, obligatorio)  
- lastName (string, obligatorio)  
- email (string, obligatorio)  
- phone (string, opcional)  
- address1 (string, obligatorio)  
- address2 (string, opcional)  
- city (string, obligatorio)  
- state (string, opcional)  
- zip (string, opcional)  
- country (string, obligatorio)  
- languagePreference (enum: english | japanese, opcional)  
- favouriteCategoryId (enum: FISH | DOGS | REPTILES | CATS | BIRDS, opcional)  
- myList (boolean, opcional)  
- myBanner (boolean, opcional)  

### Salidas
- accountId  
- userData  
- redirectUrl  

### Errores
- REG_001: Duplicate user id  
- REG_002: Missing fields  
- REG_003: Password mismatch  
- REG_004: Invalid email  
- REG_500: Internal error  

---

## §7. Validaciones y Reglas de Negocio
- Campos obligatorios  
- Contraseña y confirmación deben coincidir  
- userId único en el sistema  
- Email con formato válido  
- Password oculto  
- Valores de perfil acotados a los catálogos disponibles  
- Validación frontend/backend  

---

## §8. Requisitos No Funcionales
- Seguridad: HTTPS, cifrado  
- Performance: <2s respuesta  
- Usabilidad: mensajes claros  
- Compatibilidad: navegadores modernos  

---

## §9. Integraciones
- Backend Account API  
- Base de datos  
- Servicio de sesión  
- Servicio de catálogo  

---

## §10. Supuestos y Restricciones
- Backend disponible  
- Sin verificación de cuenta por email  
- Sin MFA ni registro social  
- Sin datos de pago en esta pantalla  

---

## §12. Criterios de Aceptación

### Registro exitoso
Dado nuevo usuario con datos válidos  
Cuando envía el formulario  
Entonces la cuenta se crea y accede al sistema  

### userId duplicado
Dado userId ya registrado  
Cuando intenta registrarse  
Entonces ve error  

### Contraseñas no coinciden
Dado password y confirmPassword distintos  
Cuando intenta registrarse  
Entonces sistema bloquea acción  

### Campos vacíos
Dado campos obligatorios vacíos  
Cuando intenta registrarse  
Entonces sistema bloquea acción  

### Preferencias de perfil
Dado opciones de perfil seleccionadas  
Cuando se registra  
Entonces sus preferencias quedan guardadas  
