# Documento Funcional — Sign Up (New Account)

**Versión:** 3.0  
**Estado:** Propuesto / En Revisión  
**Última actualización:** 10 de diciembre de 2026  
**Base:** `documento_funcional_signup_v2 - Ivana.md` (v2.0) + `Gaps - revision v2.docx` (revisión de Gigi)  
**Generado con:** `IA\2. Análisis\Entradas - Prompt\prompt-template.md`

**Changelog v3.0:**

- Pasan a la lista "Excluye": aceptación de Términos y Condiciones / Política de Privacidad, protección anti-abuso (Rate Limiting y CAPTCHA, incluido `REG_029`) y creación de sesión / autenticación automática post-registro. Se eliminan también sus actores, pasos de flujo, campos, integraciones, códigos de error y escenarios asociados.
- Métodos de pago y verificación asíncrona por email se mantienen en "Excluye".
- Tras el registro exitoso, el usuario es redirigido a la página de inicio (**Home**), sin autenticación automática.
- Se agrega el escenario de criterio de aceptación para **campos obligatorios vacíos** (`REG_002`).
- Se agrega §13 con las **especificaciones propuestas por QA para revisión del Product Owner** (no aplicadas aún al contrato §6).
- Se agrega §14 (trazabilidad de cambios) y §15 (dudas abiertas y supuestos).

> **Convenciones de este documento**  
> - `[INFERENCIA]`: ajuste deducido por mí a partir de la FUENTE, no pedido de forma literal. Requiere validación.  
> - `SIN FUENTE`: dato que ninguna de las fuentes define. Se deja explícito en lugar de inventarlo.  
> - `[PENDIENTE PO]`: decisión de alcance que no se toma en este documento.

---

## §1. Descripción General

La funcionalidad **Sign Up** (`https://petstore.octoperf.com/account/new`) permite a usuarios nuevos crear una cuenta en la aplicación registrando sus credenciales (`userId`, contraseña y confirmación), sus datos personales, información de contacto y dirección, y sus preferencias de perfil.

> `[INFERENCIA]` Se retiró de la descripción la mención a "aceptación de términos legales" y a "acceso seguro y autenticado" inmediato, por coherencia con las exclusiones de T&C y de autenticación automática del documento de gaps.

---

## §2. Alcance

### Incluye

- Alta de credenciales (`userId` único + contraseña robusta + confirmación).
- Captura y validación de datos personales, contacto y dirección.
- Configuración de preferencias de perfil (idioma, categoría favorita, MyList, MyBanner).
- Validación sintáctica y semántica de campos en frontend y backend.
- Manejo estandarizado de errores y persistencia del estado del formulario.
- Redirección post-registro a la página de inicio (Home).

### Excluye

- Autenticación de usuarios existentes (Sign In).
- Recuperación de contraseña olvidada.
- Edición posterior del perfil (administrado en módulo My Account).
- Autenticación externa delegada (SSO, OAuth2 / Social Login).
- Gestión de métodos de pago en esta pantalla.
- Verificación asíncrona de cuenta por enlace/código enviado por email (se contempla para fases futuras).
- Aceptación de Términos y Condiciones y Política de Privacidad. *(nuevo en v3)*
- Protección perimetral (Rate Limiting y CAPTCHA / anti-bot), incluido el código `REG_029`. *(nuevo en v3)*
- Creación de sesión activa y autenticación automática post-registro. *(nuevo en v3)*

> Fuente: gaps ("Exclusiones para la V3") y validación de Gigi del 10/12/2026: lo excluido pasa a esta lista.

---

## §3. Objetivo

Permitir que un nuevo usuario registre una cuenta de forma segura, intuitiva y eficiente, previniendo datos inconsistentes o inválidos.

> `[INFERENCIA]` Se retiró "previniendo registros maliciosos" (dependía del anti-bot) y "garantizando su acceso inmediato" (dependía del login automático).

---

## §4. Actores Involucrados

- **Usuario nuevo:** Persona que interactúa con la interfaz web.
- **Frontend (Web App):** Interfaz responsable de validaciones en cliente, UX, máscaras y envío de datos.
- **Backend / Account API:** Servicio encargado de reglas de negocio, sanitización, encriptación y persistencia.
- **QA:** Equipo de aseguramiento de calidad y pruebas automatizadas.

---

## §5. Flujo Funcional

### Flujo Principal (Registro Exitoso)

1. El usuario navega al formulario de registro.
2. El sistema presenta el formulario con valores por defecto en preferencias.
3. El usuario completa credenciales, datos personales, dirección y selecciona sus preferencias.
4. El usuario hace clic en el botón **Save Account Information**.
5. El frontend valida formatos requeridos en cliente.
6. El backend valida unicidad de `userId` e `email`, y aplica sanitización.
7. El backend crea la cuenta con la contraseña cifrada (hash seguro).
8. El sistema redirige al usuario a la página de inicio (**Home**), sin mensaje adicional.

> Fuente: validación de Gigi del 11/12/2026 ("por el momento solo va a llevar a la home"). `[INFERENCIA]` El usuario llega a Home sin sesión iniciada, porque la autenticación automática está excluida; para operar como usuario registrado debe iniciar sesión.

> `[INFERENCIA]` Los pasos 9 y 10 de v2 (emisión de sesión y almacenamiento de sesión con usuario autenticado) se retiraron por la exclusión del Servicio de Sesión y de la autenticación automática.

### Flujos Alternos

- **Navegación a Sign In:** El usuario selecciona el enlace "¿Ya tienes cuenta? Inicia sesión" y es redirigido a `/account/signonForm`.
- **Limpieza de formulario:** Si el usuario recarga o presiona cancelar/reset, el formulario restablece los valores predeterminados.
- **Personalización de preferencias:** Modificación de idioma o categoría favorita entre las opciones permitidas del catálogo.

### Flujos de Excepción

- **userId ya existente:** El sistema rechaza la solicitud, resalta el campo `userId` con mensaje inline y mantiene el resto de datos ingresados (salvo contraseñas).
- **Email ya existente:** El sistema informa que el correo ya se encuentra en uso.
- **Contraseñas no coinciden o no cumplen política:** Validación en tiempo real y bloqueo de envío hasta cumplir con las reglas.
- **Campos obligatorios vacíos o formatos inválidos:** El frontend previene el envío y resalta los campos con error.
- **Falla de servicio o base de datos:** Mensaje genérico de error de sistema con código de trazabilidad.

---

## §6. Datos y Contratos de Entrada/Salida

> Esta tabla conserva las reglas de v2 (menos los campos excluidos). Los cambios propuestos por QA sobre obligatoriedad y formatos están en §13, a la espera de validación del Product Owner.

### 6.1. Entradas (Payload de Registro)

| Campo | Tipo | Obligatorio | Formato / Restricciones | Valor por defecto |
| :---- | :---- | :---: | :---- | :---- |
| `userId` | string | Sí | 4 a 25 caracteres. Alfanumérico sin espacios ni símbolos especiales (`^[a-zA-Z0-9_]{4,25}$`). Case-insensitive para unicidad. | N/A |
| `password` | string | Sí | 8 a 32 caracteres. Mínimo 1 mayúscula, 1 minúscula, 1 número y 1 carácter especial (`!@#$%^&*`). | N/A |
| `confirmPassword` | string | Sí | Debe coincidir exactamente con `password`. | N/A |
| `firstName` | string | Sí | 1 a 50 caracteres alfabéticos. Sanitizado de etiquetas HTML/scripts. | N/A |
| `lastName` | string | Sí | 1 a 50 caracteres alfabéticos. Sanitizado de etiquetas HTML/scripts. | N/A |
| `email` | string | Sí | Estándar RFC 5322. Longitud máx. 100 caracteres. Debe ser único en el sistema. | N/A |
| `phone` | string | No | 7 a 20 caracteres. Admite números, espacios y prefijo `+` (`^\+?[0-9\s-]{7,20}$`). | `null` |
| `address1` | string | Sí | 3 a 100 caracteres alfanuméricos. | N/A |
| `address2` | string | No | Hasta 100 caracteres alfanuméricos. | `null` |
| `city` | string | Sí | 2 a 50 caracteres. | N/A |
| `state` | string | No | 2 a 50 caracteres. | `null` |
| `zip` | string | No | 3 a 10 caracteres alfanuméricos (`^[a-zA-Z0-9\s-]{3,10}$`). | `null` |
| `country` | string | Sí | 2 a 50 caracteres (o código ISO alfa-2). | N/A |
| `languagePreference` | enum | No | Valores permitidos: `english`, `japanese`. | `english` |
| `favouriteCategoryId` | enum | No | Valores permitidos: `FISH`, `DOGS`, `REPTILES`, `CATS`, `BIRDS`. | `DOGS` |
| `myList` | boolean | No | `true` o `false`. | `false` |
| `myBanner` | boolean | No | `true` o `false`. | `false` |

> Retirados respecto a v2: `acceptTerms` y `captchaToken`.

### 6.2. Salidas

#### Respuesta Exitosa (`HTTP 201 Created`)

```json
{
  "status": "success",
  "data": {
    "accountId": "ACC-100293",
    "userId": "johndoe",
    "redirectUrl": "/catalog"
  }
}
```

> `[INFERENCIA]` Se retiró el campo `token` porque correspondía a la sesión post-registro excluida. `redirectUrl` apunta a Home; se conserva el valor `/catalog` de v2 como ruta de Home `[INFERENCIA]` (ver D-09).

#### Respuesta de Error (`HTTP 400 / 409 / 500`)

```json
{
  "status": "error",
  "error": {
    "code": "REG_001",
    "message": "The selected User ID is already in use.",
    "field": "userId",
    "timestamp": "2026-10-26T21:10:00Z"
  }
}
```

### 6.3. Catálogo de Códigos de Error

| Código | HTTP | Descripción / Mensaje al Usuario |
| :---- | :---: | :---- |
| `REG_001` | 409 | Duplicate User ID. El nombre de usuario ya está registrado. |
| `REG_002` | 400 | Missing required fields. Faltan uno o más campos obligatorios. |
| `REG_003` | 400 | Password mismatch. La confirmación de contraseña no coincide. |
| `REG_004` | 400 | Invalid email format. El formato del correo electrónico no es válido. |
| `REG_005` | 409 | Duplicate Email. El correo electrónico ya se encuentra registrado. |
| `REG_006` | 400 | Weak password. La contraseña no cumple con los requisitos de seguridad. |
| `REG_500` | 500 | Internal server error. Ocurrió un error inesperado al procesar la solicitud. |

> Retirados respecto a v2: `REG_007` (T&C) y `REG_008` (CAPTCHA), según gaps, y `REG_029` (Rate Limit), fuera de alcance según validación de Gigi.

---

## §7. Validaciones y Reglas de Negocio

1. **Unicidad:** Tanto `userId` como `email` deben ser únicos a nivel de base de datos. La comprobación de `userId` se realiza de manera insensible a mayúsculas (`johndoe` == `JohnDoe`).
2. **Robustez de Contraseñas:**
   - Mínimo 8 caracteres, máximo 32.
   - Requiere mayúscula, minúscula, número y símbolo.
   - Enmascaramiento por defecto con toggle visual ("mostrar/ocultar contraseña").
3. **Persistencia del Formulario en Error:** Si la petición falla (por ejemplo, `userId` duplicado), el formulario **no debe blanquearse**. Debe conservar todos los datos ingresados a excepción de `password` y `confirmPassword`, los cuales se vacían por seguridad.
4. **Mensajería de Error en Interfaz:** Los errores de validación de campo deben desplegarse de manera inline junto al campo correspondiente, agregando borde rojo de advertencia y foco en el primer campo inválido.
5. **Sanitización y Prevención de Inyecciones:** Todo campo alfanumérico debe pasar por stripping/escaping de etiquetas HTML (`<script>`, etc.) antes de ser procesado o almacenado.

> `[INFERENCIA]` Se retiró la regla 6 de v2 ("Autenticación Inmediata") por la exclusión de la sesión automática post-registro.

---

## §8. Requisitos No Funcionales (NFR)

* **Seguridad y Cifrado:**
  * Tránsito 100% bajo HTTPS (TLS 1.3).
  * Almacenamiento de contraseñas mediante hashing robusto adaptativo (Argon2id o BCrypt con factor de costo adecuado).
  * Sanitización contra XSS y parametrización estricta de consultas contra SQL Injection.
* **Rendimiento:**
  * Tiempo de respuesta del endpoint de registro menor a 1.5 segundos en el percentil 95 (P95).
* **Usabilidad y Accesibilidad:**
  * Cumplimiento con pautas WCAG 2.1 nivel AA (contraste de color, navegación por teclado, atributos `aria-*` en mensajes de error).
  * Diseño adaptable (Responsive Web Design) compatible con pantallas móviles, tablets y desktop.

> `[INFERENCIA]` Se retiró el bloque "Control de Abuso y Disponibilidad" (Rate Limiting 5 req/min/IP y CAPTCHA invisible) por la exclusión de la protección anti-abuso.

---

## §9. Integraciones

- **Backend Account API:** Controlador REST para orquestar la creación de cuenta.
- **Base de Datos Relacional:** Tablas `ACCOUNT`, `SIGNON` y `PROFILE`.
- **Servicio de Catálogo:** Consumo de listas maestras para categorías favoritas e idiomas.

> Retirados respecto a v2: Servicio de Seguridad / Anti-Bot (según gaps) y Servicio de Sesión / JWT Issuer `[INFERENCIA]`.

---

## §10. Supuestos y Restricciones

- La verificación de cuenta vía correo electrónico queda diferida para una versión posterior; las cuentas se activan en estado `ACTIVE` de inmediato.
- Se asume disponibilidad continua del servicio de base de datos.
- No se capturan datos de facturación ni pasarelas de pago durante el registro inicial.

> `[INFERENCIA]` Se retiró "validación de CAPTCHA" del segundo supuesto.

---

## §11. Privacidad y Cumplimiento Normativo

- **Minimización de Datos:** No se recopila información personal sensible innecesaria para el proceso de compra y entrega.
- **Almacenamiento Conforme:** Las contraseñas en texto plano nunca se registran en logs ni se exponen en respuestas HTTP.

> `[INFERENCIA]` Se retiró el punto "Consentimiento Explícito" (casilla de T&C) por la exclusión de Términos y Condiciones.

---

## §12. Criterios de Aceptación (Gherkin)

### Escenario 1: Registro exitoso

**Dado** que un usuario nuevo ingresa al formulario de registro  
**Cuando** completa todos los campos obligatorios con formatos válidos y contraseñas coincidentes  
**Y** envía el formulario  
**Entonces** el sistema crea la cuenta en base de datos con contraseña cifrada  
**Y** lo redirige a la página de inicio (Home)  
**Y** el usuario no queda autenticado hasta iniciar sesión con las credenciales registradas.

> Fuente: validación de Gigi del 11/12/2026 (redirección a Home). `[INFERENCIA]` Se retiraron "acepta los Términos y Condiciones", "autentica automáticamente al usuario" y "mostrando su identificador de usuario activo y mensaje de bienvenida"; la línea "no queda autenticado" es inferencia.

---

### Escenario 2: userId duplicado

**Dado** que existe una cuenta registrada con el `userId` "petlover"  
**Cuando** un nuevo usuario intenta registrarse usando "PetLover" o "petlover"  
**Entonces** el backend responde con código HTTP 409 y error `REG_001`  
**Y** el frontend resalta el campo `userId` con el mensaje inline "The selected User ID is already in use"  
**Y** mantiene en pantalla el resto de los datos completados, vaciando únicamente los campos de contraseña.

---

### Escenario 3: Email duplicado

**Dado** que existe una cuenta registrada con el correo "test@petstore.com"  
**Cuando** otro usuario intenta registrarse utilizando dicho correo  
**Entonces** el sistema bloquea el registro con código HTTP 409 y error `REG_005`  
**Y** muestra el mensaje inline correspondiente en el campo de email.

---

### Escenario 4: Contraseñas no cumplen política o no coinciden

**Dado** que el usuario ingresa una contraseña que no cumple con el estándar de seguridad (ej. menor a 8 caracteres o sin números) o que no coincide con `confirmPassword`  
**Cuando** intenta enviar el formulario  
**Entonces** el frontend bloquea el envío  
**Y** resalta los requisitos de contraseña incumplidos con feedback visual en tiempo real.

---

### Escenario 5: Campos obligatorios vacíos *(nuevo en v3)*

**Dado** que el usuario se encuentra en el formulario de registro  
**Cuando** deja vacío uno o más campos obligatorios (según §6.1)  
**Y** intenta enviar el formulario  
**Entonces** el frontend bloquea el envío  
**Y** resalta cada campo obligatorio vacío con mensaje inline y sitúa el foco en el primero de ellos  
**Y** si la petición llega al backend con campos obligatorios ausentes, este responde HTTP 400 con error `REG_002`.

> Fuente: gaps ("Incluye: un escenario para el criterio de campos vacíos"); comportamiento tomado de §5 Flujos de Excepción, §7.4 y `REG_002` de v2. El conjunto de campos obligatorios depende de la decisión del PO en §13.

> Retirados respecto a v2: Escenario 5 (Omisión de T&C) y Escenario 6 (Rate Limiting), según gaps.

---

## §13. Especificaciones propuestas para revisión del Product Owner `[PENDIENTE PO]`

> Fuente: sección "Especificaciones" de `Gaps - revision v2.docx`, que indica que son una nota para que el PO decida si se aplican. **No están aplicadas en §6.** Solo se listan las que difieren de v2; el resto de reglas propuestas coincide con v2.

| Fuente (gaps) | Campo | Regla vigente (v2 / §6) | Propuesta QA | Observación |
| :---- | :---- | :---- | :---- | :---- |
| "State y Zipcode deberían ser obligatorios" | `state` | Opcional, 2 a 50 caracteres | **Obligatorio**, 2 a 50 caracteres | — |
| "State y Zipcode deberían ser obligatorios" / "ZIP solo caracteres numéricos" / "zip: 3 a 10 caracteres y solo numéricos" | `zip` | Opcional, 3 a 10 alfanuméricos (`^[a-zA-Z0-9\s-]{3,10}$`) | **Obligatorio**, 3 a 10 **solo numéricos** | Regex sugerida `[INFERENCIA]`: `^[0-9]{3,10}$`. Confirmar si se admiten espacios o guiones. |
| "email: … Longitud máx. 60 caracteres" | `email` | Máx. 100 caracteres | **Máx. 60** caracteres | — |
| "languagePreference: Spanish" | `languagePreference` | `english`, `japanese` (default `english`) | `english`, `japanese`, **`spanish`** | Gigi confirmó que **se agrega** a los existentes, en minúscula (`spanish`), y que el default sigue siendo `english`. |
| "Los únicos campos NO obligatorios … Address 2, Favourite category, MyList, MyBanner" | `phone` | Opcional | **Obligatorio** `[INFERENCIA]` | Se deduce de la lista de no obligatorios. |
| Ídem | `languagePreference` | Opcional (default `english`) | **Obligatorio** `[INFERENCIA]` | Ídem. Al ser un desplegable con default, la obligatoriedad podría no ser observable en UI. |
| Ídem | `state`, `zip` | Opcionales | **Obligatorios** | Consistente con la primera fila. |
| Ídem | `address2`, `favouriteCategoryId`, `myList`, `myBanner` | Opcionales | Opcionales | Sin cambio. |
| Lista de códigos de error en "Especificaciones" | Catálogo | Ver §6.3 | Incluía `REG_029` | Resuelto: `REG_029` queda fuera de alcance (validación de Gigi). |

**Si el PO aprueba §13**, los casos de prueba de valor límite a derivar serían, entre otros: `email` con 60 y 61 caracteres; `zip` con 2, 3, 10 y 11 dígitos y con una letra; `state` con 1, 2, 50 y 51 caracteres y vacío.

---

## §14. Trazabilidad de cambios v2 → v3

| Fuente (gaps) | Sección v3 | Cambio | Tipo |
| :---- | :---- | :---- | :---- |
| Exclusiones / Alcance: T&C y Política de Privacidad | §2 | Movido de "Incluye" a "Excluye" | Pedido |
| Exclusiones / Alcance: Rate Limiting y CAPTCHA | §2 | Movido de "Incluye" a "Excluye" | Pedido |
| Exclusiones / Alcance: sesión y autenticación automática | §2 | Movido de "Incluye" a "Excluye" | Pedido |
| Exclusiones / Alcance: métodos de pago | §2 | Se mantiene en "Excluye" | Pedido |
| Exclusiones / Alcance: verificación asíncrona por email | §2 | Se mantiene en "Excluye" | Pedido |
| Validación de Gigi: redirección a Home | §2, §5 paso 8, §6.2 `redirectUrl`, §12 Escenario 1 | Destino post-registro = Home, sin sesión iniciada | Pedido |
| Actores: Servicio de Seguridad / Anti-Bot | §4 | Retirado | Pedido |
| Actores: Servicio de Sesión | §4 | Retirado | Pedido |
| Flujo: casilla de T&C | §5 paso 4 (v2) | Retirado | Pedido |
| Flujo: token anti-bot, rate limiting | §5 paso 6 | Se conserva solo unicidad y sanitización | Pedido |
| Exclusión de sesión | §5 pasos 9–10 (v2) | Retirados | INFERENCIA |
| Exclusión de Rate Limiting | §5 excepción "Exceso de intentos" | Retirada | INFERENCIA |
| Datos: `acceptTerms`, `captchaToken` | §6.1 | Retirados | Pedido |
| Exclusión de sesión | §6.2 campo `token` | Retirado | INFERENCIA |
| Códigos: `REG_007`, `REG_008` | §6.3 | Retirados | Pedido |
| Validación de Gigi: `REG_029` fuera de alcance | §6.3 `REG_029`, HTTP 429 en §6.2 | Retirados | Pedido |
| Exclusión de sesión | §7 regla 6 (v2) | Retirada | INFERENCIA |
| Exclusión de Rate Limiting y CAPTCHA | §8 Control de Abuso | Retirado | INFERENCIA |
| Integraciones: Anti-Bot | §9 | Retirado | Pedido |
| Exclusión de sesión | §9 JWT Issuer | Retirado | INFERENCIA |
| Exclusión de CAPTCHA | §10 supuesto 2 | Ajustado | INFERENCIA |
| Exclusión de T&C | §11 Consentimiento Explícito | Retirado | INFERENCIA |
| Exclusión de T&C y sesión | §1, §3, §12 Escenario 1 | Texto ajustado | INFERENCIA |
| Criterios: Escenarios 5 y 6 | §12 | Retirados | Pedido |
| Incluye: escenario de campos vacíos | §12 Escenario 5 | Agregado | Pedido |
| Especificaciones (nota para PO) | §13 | Agregadas como propuesta, no aplicadas | Pedido |

---

## §15. Dudas abiertas y supuestos

### Resueltas (validación de Gigi, 10/12/2026)

| ID | Duda | Resolución |
| :---- | :---- | :---- |
| D-01 / D-05 | ¿"Exclusiones" significa borrar del documento o pasar a "Excluye"? | Pasar a la lista "Excluye" (§2). |
| D-02 | ¿Se retira `REG_029`? | Sí, fuera de alcance. |
| D-03 / D-07 | ¿A dónde va el usuario tras registrarse? | A Home, sin pasar por Sign In y sin mensaje (validación de Gigi del 11/12/2026). |
| D-04 | ¿`Spanish` reemplaza o se agrega? | Se agrega a `english` y `japanese` (sigue en §13 para el PO). |
| D-08 | Valor técnico de Spanish y default de idioma | `spanish` en minúscula; default sigue siendo `english`. |

### Abiertas

| ID | Fuente | Duda / Supuesto |
| :---- | :---- | :---- |
| D-06 | Context (`IA\1. Context\Salidas - Prompt\context.md`, hallazgo 16) | Varias reglas que se mantienen (respuesta JSON `HTTP 201`, códigos `REG_xxx`, WCAG, TLS 1.3, hashing) son propuestas y no están verificadas contra la demo pública de JPetStore. |
| D-09 | `[INFERENCIA]` | La ruta exacta de Home: se usa `/catalog` (valor de v2). Confirmar contra el SUT. |
