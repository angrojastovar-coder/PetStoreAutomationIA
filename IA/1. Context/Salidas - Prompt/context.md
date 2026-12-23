# context.md — PetStoreAutomation

> **Ruta del proyecto:** `C:\Users\angro\IdeaProjects\Nuevo\PetStoreAutomation`
> **Fecha de análisis:** 2026-12-10 · **Última actualización:** 2026-12-22 (dependencias corregidas, TC-01 de Sign Up automatizado y datos aleatorios)
> **Generado a partir de:** `IA\1. Context\Entradas - Prompts\prompt_context.md`
> **Nota de mantenimiento:** este documento debe actualizarse después de cada implementación, corrección o modificación relevante del proyecto.

---

## Resumen

`PetStoreAutomation` es un proyecto Java gestionado con Gradle, creado desde la plantilla por defecto de IntelliJ IDEA, cuyo propósito declarado (por nombre, dependencias y documentación) es la **automatización de pruebas** sobre la aplicación web **JPetStore** publicada en `https://petstore.octoperf.com`.

El proyecto está en **primera fase de implementación**:

- `build.gradle` usa un solo motor de pruebas (Cucumber 8.1.0 sobre JUnit Platform 6.1.3), Selenium para la página y Allure para los resultados.
- Está automatizado **TC-01** de Sign Up (registro y confirmación con Sign In). Los otros 88 escenarios aprobados aún no están en el proyecto.
- El User ID, la contraseña y el email son aleatorios en cada ejecución y se guardan en `datos/cuentas_generadas.csv` (D-10).
- `org.example.Main` y `CreateUser.feature` (vacío) siguen siendo los archivos iniciales del IDE.
- La carpeta `IA/` contiene la documentación de **Sign In** y **Sign Up**.

---

## Arquitectura y módulos

### Tipo de proyecto

- Proyecto Gradle de **módulo único** (`settings.gradle` → `rootProject.name = "PetStoreAutomation"`; `.idea/gradle.xml` lista un solo módulo: `$PROJECT_DIR$`).
- Estructura estándar Maven/Gradle (`src/main`, `src/test`).
- `group = "org.example"`, `version = "1.0-SNAPSHOT"` (valores por defecto del asistente de IntelliJ).

### Estructura de carpetas (real)

```
PetStoreAutomation/
├── .gitignore                         # Plantilla IntelliJ/Gradle (Gradle, IDEA, Eclipse, NetBeans, VS Code, macOS)
├── build.gradle                       # Plugins, repositorios y dependencias
├── settings.gradle                    # Nombre del proyecto raíz
├── gradlew / gradlew.bat              # Gradle Wrapper
├── gradle/wrapper/
│   ├── gradle-wrapper.jar
│   └── gradle-wrapper.properties      # Gradle 9.8.0
├── .gradle/                           # Caché local de Gradle (ignorado por git)
├── .idea/                             # Configuración de IntelliJ IDEA (JDK 21)
├── build/reports/problems/
│   └── problems-report.html           # Reporte de problemas de la última ejecución de Gradle
├── IA/
│   ├── 1. Context/
│   │   ├── Entradas - Prompts/        # prompt_context.md (genera este documento)
│   │   └── Salidas - Prompt/          # context.md (este documento)
│   ├── 2. Análisis/
│   │   ├── Entradas - Prompt/         # Plantilla de prompt, solicitud y prompt de gaps
│   │   └── Salidas - Prompt/
│   │       ├── 1.0 documento_funcional_signup_v6.md      # Documento funcional vigente de Sign Up
│   │       ├── 2.0 analisis_gaps_riesgos_ambiguedades_signup_v4.md
│   │       └── (insumos) v2, v3 - Ivana, Gaps - revision v2.docx
│   ├── 3. Diseño/
│   │   ├── Entradas - Prompt/         # Solicitud y prompts de plan y de casos
│   │   └── Salidas - Prompt/
│   │       ├── 1.0 plan_de_pruebas_signup_v6.md          # Plan vigente
│   │       └── 1.8 diseno_casos_prueba_signup_v6.md      # Casos vigentes (aprobados)
│   └── Documentación PetStoreAutomation/
│       ├── documento_funcional_signin.md
│       └── documento_funcional_signup.md                 # v1 (insumo original)
├── datos/
│   └── cuentas_generadas.csv          # Cuentas usadas en todas las ejecuciones (se acumulan)
└── src/
    ├── main/java/org/example/Main.java # Clase de ejemplo del IDE
    └── test/
        ├── java/org/example/
        │   ├── config/TestConfig.java      # Lee config.properties y las opciones de la línea de comandos
        │   ├── data/                       # Account, AccountGenerator, AccountLog, ScenarioAccount
        │   ├── driver/Browser.java         # Abre y cierra el navegador
        │   ├── pages/                      # BasePage, SignUpPage, SignInPage
        │   ├── runners/SignUpTest.java     # Ejecuta Features/SignUp
        │   └── steps/                      # Hooks, SignUpSteps
        └── resources/
            ├── Features/SignUp/signup_happy_path.feature   # TC-01
            ├── Features/CreateUser/CreateUser.feature      # Vacío (0 bytes)
            ├── config.properties           # Navegador, ventana y espera
            ├── junit-platform.properties   # Cucumber: pasos y reportes
            ├── allure.properties
            └── logback-test.xml
```

### Módulos / capas presentes

| Capa | Estado | Evidencia |
|---|---|---|
| Código de aplicación (`src/main/java`) | Solo plantilla | `org/example/Main.java` |
| Recursos de aplicación (`src/main/resources`) | Vacía | — |
| Features BDD (`src/test/resources/Features`) | TC-01 de Sign Up | `SignUp/signup_happy_path.feature` |
| Step definitions / runners (`src/test/java`) | Existen para TC-01 | `steps/SignUpSteps.java`, `steps/Hooks.java`, `runners/SignUpTest.java` |
| Page Objects (UI) | Existen | `BasePage`, `SignUpPage`, `SignInPage` |
| Datos de prueba | Existen | `data/` y `datos/cuentas_generadas.csv` |
| Clientes / servicios de API | No existe | — |
| Configuración | Existe | `config.properties`, `junit-platform.properties`, `allure.properties`, `logback-test.xml` |
| Documentación funcional | Existe | `IA/2. Análisis/Salidas - Prompt/` y `IA/Documentación PetStoreAutomation/` |
| Plan y casos de prueba de Sign Up | Existen | `IA/3. Diseño/Salidas - Prompt/` |
| Prompts de IA | Existe | Carpetas `Entradas - Prompt(s)` de cada fase |

### Arquitectura de pruebas

BDD con Cucumber sobre JUnit Platform y Page Objects con Selenium. Flujo: `SignUpTest` ejecuta los `.feature`; `SignUpSteps` traduce cada paso y usa las páginas de `pages/`; `ScenarioAccount` cambia los textos entre corchetes (`[aleatorio]`, `[User ID del registro]`...) por los datos generados; `Hooks` abre un navegador limpio por escenario, guarda la cuenta usada y, si falla, adjunta una captura. Cucumber comparte estos objetos con PicoContainer.

Por ahora solo están automatizados los textos entre corchetes que usa TC-01; con otro, la prueba se detiene con un aviso.

---

## Tecnología y versiones

### Plataforma y build

| Elemento | Versión | Fuente |
|---|---|---|
| Lenguaje | Java | `plugins { id("java") }` |
| JDK / nivel de lenguaje | 21 | `.idea/misc.xml` (`languageLevel="JDK_21"`), `.idea/compiler.xml` (`target="21"`) |
| Herramienta de build | Gradle (DSL Groovy, `build.gradle`) | Raíz del proyecto |
| Gradle Wrapper | 9.8.0 | `gradle/wrapper/gradle-wrapper.properties` |
| Repositorio de artefactos | Maven Central | `repositories { mavenCentral() }` |
| IDE | IntelliJ IDEA | `.idea/`, comentarios `//TIP` en `Main.java` |

> `build.gradle` compila para Java 21 (`options.release = 21`). Se necesita un JDK 21 o posterior.

### Dependencias declaradas (`build.gradle`)

Todas están en alcance de pruebas (`testImplementation` o `testRuntimeOnly`).

| Categoría | Librería | Versión |
|---|---|---|
| Motor de pruebas | `org.junit:junit-bom` (`junit-platform-suite`, `junit-platform-launcher`) | 6.1.3 |
| BDD | `io.cucumber:cucumber-bom` (`cucumber-java`, `cucumber-junit-platform-engine`, `cucumber-picocontainer`) | 8.1.0 |
| UI | `org.seleniumhq.selenium:selenium-java` | 4.55.0 |
| Aserciones | `org.assertj:assertj-core` / `org.hamcrest:hamcrest` | 3.27.7 / 2.2 |
| Reportes | `io.qameta.allure:allure-cucumber8-jvm` | 3.2.0 |
| Reporte HTML de Cucumber | `jackson-databind`, `jackson-datatype-jdk8` | 2.23.1 |
| Logging | `ch.qos.logback:logback-classic` / `org.codehaus.janino:janino` | 1.5.38 / 3.1.12 |
| Datos | `com.opencsv:opencsv` | 5.12.0 |
| Sin uso todavía | `rest-assured` 5.5.7, `httpclient` 4.5.14, `commons-lang3` 3.22.0, `vavr` 1.1.0 | |

Se quitaron `testng`, `cucumber-junit` (JUnit 4), `junit-jupiter`, `allure-junit5` y las dependencias repetidas.

### Ejecución de pruebas

| Para | Comando (Windows) |
|---|---|
| Ejecutar todo | `gradlew.bat test` |
| Usar Edge | `gradlew.bat test -Dbrowser=edge` (también `chrome` o `firefox`) |
| Sin mostrar la ventana | `gradlew.bat test -Dheadless=true` |

Los valores por defecto están en `src/test/resources/config.properties`. Reportes: `build/reports/cucumber/cucumber.html`, `build/reports/tests/test/index.html` y resultados de Allure en `build/allure-results`.

**Última ejecución:** 22/12/2026, TC-01 contra `https://petstore.octoperf.com`, dos veces, pasó en ambas. Se ejecutó en un entorno Linux en la nube con Java 21 y Chrome 159 sin ventana, **no en el PC de Gigi**. Con una contraseña equivocada puesta a propósito la prueba falló, como debe ser.

### Sistema bajo prueba (según documentación)

- Aplicación: **JPetStore** (demo de OctoPerf).
- URLs referenciadas:
  - Catálogo / Sign In: `https://petstore.octoperf.com/actions/Catalog.action`, `https://petstore.octoperf.com/actions/account`
  - Página de inicio: `https://petstore.octoperf.com/catalog`
  - Sign In: `https://petstore.octoperf.com/account`
  - Sign Up: `https://petstore.octoperf.com/account/new`

---

## Contratos (si existen)

### En el código

No hay clientes de API, especificaciones OpenAPI/Swagger ni esquemas JSON. Los nombres de los campos de la página están en `SignUpPage` y `SignInPage`.

### En la documentación funcional

Los documentos funcionales describen contratos de negocio que sirven como **oráculo de pruebas**. Contra la aplicación real solo se ha verificado lo que cubre TC-01.

#### Sign In — `documento_funcional_signin.md`

| Tipo | Detalle |
|---|---|
| Entradas | `username/email` (string, obligatorio), `password` (string, obligatorio), `rememberMe` (boolean, opcional) |
| Salidas | `sessionId/token`, `userData`, `redirectUrl` |
| Errores | `AUTH_001` Invalid credentials · `AUTH_002` Missing fields · `AUTH_003` Account locked · `AUTH_500` Internal error |
| Criterios de aceptación | Login exitoso · Credenciales inválidas · Campos vacíos · Remember Me |

#### Sign Up — `1.0 documento_funcional_signup_v6.md` (vigente)

Describe cómo debe quedar la funcionalidad (*to-be*): toda diferencia con la página es un defecto. Las versiones v1 y v2 se conservan solo como insumo.

| Tipo | Detalle |
|---|---|
| Formulario | `POST /account/new`, botón "Save Account Information" (`newAccount`) |
| Campos obligatorios (`name`) | `username`, `password`, `repeatedPassword`, `firstName`, `lastName`, `email`, `phone`, `address1`, `city`, `state`, `zip`, `country` |
| Campos opcionales (`name`) | `address2`, `languagePreference` (`english`, `japanese`), `favouriteCategoryId` (`FISH`, `DOGS`, `REPTILES`, `CATS`, `BIRDS`), `listOption`, `bannerOption` |
| Reglas principales | User ID: 10 alfanuméricos, único. Contraseña: 8 a 20 con mayúscula, minúscula, número y especial. Email: máx. 100, único. Teléfono: 9 dígitos con `+` opcional. User ID y email no distinguen mayúsculas al comparar duplicados |
| Resultado correcto | Redirige a `/catalog` sin iniciar sesión. Se confirma iniciando sesión: "Sign Out" y "My Account" |
| Resultado con error | Permanece en el formulario, con mensaje junto al campo, borde rojo y foco; conserva los datos salvo las contraseñas. Texto exacto de los mensajes: pendiente (PQ-01) |
| Códigos HTTP y `REG_*` | No son requisito (D-03) |

#### Casos de prueba — `1.8 diseno_casos_prueba_signup_v6.md` (aprobados el 22/12/2026)

- 89 escenarios en 5 archivos `.feature` para `src/test/resources/Features/SignUp/`: `signup_happy_path`, `signup_validations`, `signup_business_rules`, `signup_error_feedback` y `signup_edge_cases`. En el proyecto solo está TC-01.
- Palabras clave de Gherkin en inglés y texto en español. Sin `Scenario Outline`.
- Solo pruebas por la página (UI); la validación directa del servidor queda fuera por ahora.
- Datos: User ID, contraseña y email aleatorios en cada ejecución, descritos entre corchetes en las tablas (D-10, sección 3.1 del documento).

---

## Módulos de datos

### En el código

- `Account`: User ID, contraseña y email de un registro.
- `AccountGenerator`: datos aleatorios que cumplen la v6 (User ID de 10 alfanuméricos; contraseña de 12 con mayúscula, minúscula, número y especial; email `@example.com`).
- `AccountLog`: escribe y consulta `datos/cuentas_generadas.csv` (fecha, caso, User ID, contraseña, email, cuenta creada, resultado). No borra filas anteriores y evita repetir User ID o email. Si el archivo está abierto en Excel, la prueba avisa antes de empezar.
- `ScenarioAccount`: la cuenta de cada escenario. "Cuenta creada" es `Sí` si se pudo iniciar sesión, `No` si se intentó y no se pudo, y `Sin confirmar` si no se llegó a intentar.

### Entidades de dominio documentadas

A partir de la documentación funcional se identifican las siguientes entidades candidatas para modelos de datos de prueba:

| Entidad | Atributos (según documentación) | Fuente |
|---|---|---|
| Credenciales de Sign In | `username/email`, `password`, `rememberMe` | Sign In |
| Cuenta / registro | `username`, `password`, `repeatedPassword`, `firstName`, `lastName`, `email`, `phone`, `address1`, `address2`, `city`, `state`, `zip`, `country`, `languagePreference`, `favouriteCategoryId`, `listOption`, `bannerOption` | Sign Up v6 §6.1 |
| Catálogos (enums) | Idioma: `english`, `japanese` · Categoría: `FISH`, `DOGS`, `REPTILES`, `CATS`, `BIRDS` | Sign Up v6 §6.1 |
| Tablas de BD mencionadas | `ACCOUNT`, `SIGNON`, `PROFILE` | Sign Up v6 §9 |

---

## Estándares y convenciones del código

### Observados

- **Paquete base:** `org.example` (valor por defecto del IDE).
- **Clases y métodos en inglés**; textos de los pasos y mensajes de error en español.
- **Features Cucumber:** carpeta raíz `Features` (con mayúscula inicial) y subcarpeta por funcionalidad en PascalCase con un archivo homónimo: `Features/CreateUser/CreateUser.feature`.
- **`build.gradle`:** dependencias en notación `"grupo:artefacto:versión"`, agrupadas por uso y con un comentario.
- **Documentación funcional:** archivos `.md` en español con secciones numeradas `§1 … §12` (Descripción, Alcance, Objetivo, Actores, Flujo, Datos y Contratos, Validaciones, NFR, Integraciones, Supuestos, [Privacidad], Criterios de Aceptación). Criterios redactados en estilo Dado/Cuando/Entonces.
- **Nombre de documentos funcionales:** `documento_funcional_<funcionalidad>[_v<n>][ - <autor>].md` (snake_case).
- **Idiomas:** código y comentarios de build en inglés; documentación y prompts en español.

### No definidos

No existen archivos de estilo o calidad (`.editorconfig`, Checkstyle, Spotless, PMD), README, `CONTRIBUTING`. Los tags de Cucumber están definidos en la sección 6 de los casos `1.8`.

---

## Riesgos, supuestos y limitaciones

### Riesgos técnicos (build y dependencias)

Los riesgos 1 a 8 se corrigieron el 22/12/2026:

1. **Versiones de Cucumber:** todas salen de `cucumber-bom` 8.1.0.
2. **Motores mezclados:** solo queda JUnit Platform con Cucumber.
3. **JUnit:** todo en 6.1.3, la versión con la que se publica Cucumber 8.1.0.
4. **Alcance:** todas las librerías pasaron a pruebas y sin repetir.
5. **Avisos de Gradle:** la compilación con Gradle 9.8.0 ya no muestra avisos de deprecación.
6. **Librerías antiguas:** actualizadas, salvo `httpclient` 4.5.14 y `hamcrest` 2.2.
7. **Allure:** genera resultados de los escenarios. Para ver el reporte hace falta instalar la herramienta de Allure.
8. **Java:** fijado en 21 en `build.gradle`.

### Riesgos de implementación / alcance

9. **Cobertura:** solo TC-01 está automatizado (1 de 89).
10. **Sin ejecución en el PC de Gigi:** falta comprobar que tenga un JDK 21 o posterior y un navegador compatible.
11. **Código plantilla:** `org.example.Main` no aporta funcionalidad.
12. **Desalineación nombre ↔ contenido:** `CreateUser.feature` (vacío) no corresponde a la ubicación de los casos (`Features/SignUp/`). "PetStore" puede confundirse con la API *Swagger Petstore*; la documentación apunta a la UI web de JPetStore.
13. **Contraseñas en texto visible:** `cuentas_generadas.csv` guarda contraseñas sin cifrar. Son cuentas ficticias; no usar ahí datos reales.
14. **Sin control de versiones verificable:** existe `.gitignore`, pero no se observó carpeta `.git`.

### Riesgos de la documentación funcional

15. **Página distinta a lo documentado:** Sign Up v6 describe cómo debe quedar la funcionalidad y la página actual no tiene validación en pantalla; se esperan fallos en los casos de rechazo (RSK-01, RSK-05).
16. **Cuentas permanentes:** el demo es público y las cuentas no se pueden borrar; por eso los datos son aleatorios y se guardan.
17. **Sign In:** los códigos `AUTH_00x` y los campos de salida (`sessionId/token`, `userData`) son de diseño, no observados en la aplicación.
18. **Pendiente de definir:** texto exacto de los mensajes de error (PQ-01), navegadores objetivo y herramienta de defectos (PP-03).
19. **URLs inconsistentes:** Sign In referencia `/actions/account` como texto y `/actions/Catalog.action` como enlace; las rutas usadas en los casos aprobados son `/catalog`, `/account` y `/account/new`.

### Supuestos

- El objetivo del proyecto es automatizar pruebas funcionales (BDD) sobre `https://petstore.octoperf.com`.
- La documentación de `IA/` es la base de requisitos para diseñar escenarios y datos de prueba.
- Se trabaja con JDK 21 y Gradle 9.8.0 desde IntelliJ IDEA.

### Limitaciones del análisis

- La compilación y TC-01 se ejecutaron en la nube, no en el PC de Gigi.
- Se excluyeron del análisis detallado los artefactos generados (`.gradle/`, `build/` salvo el reporte de problemas) y `gradle-wrapper.jar`.
- El prompt fuente indica como ruta de salida `IA/context.md`; por indicación de la usuaria, el archivo se almacena en `IA/1. Context/Salidas - Prompt/context.md`.
