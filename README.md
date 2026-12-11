# 🧮 MathApp

Aplicación móvil nativa para Android desarrollada en **Kotlin** con **Jetpack Compose**. Diseñada para ofrecer cálculos matemáticos diarios, científicos, conversiones de unidades y resolución visual de figuras geométricas desde una interfaz moderna en modo oscuro.

---

## 1. Qué es la app
**MathApp** es una aplicación móvil nativa para Android que reúne las herramientas matemáticas más utilizadas por estudiantes y profesionales en una sola app ligera, rápida y sin necesidad de conexión a internet.

Su interfaz implementa **Material Design 3** con un esquema de colores oscuros (*Dark Mode*) personalizado, pensado para mejorar la legibilidad, reducir la fatiga visual y ofrecer una navegación fluida mediante un menú lateral (*Navigation Drawer*) entre sus cuatro módulos principales:

* **Calculadora Estándar:** Operaciones aritméticas básicas, porcentajes, inversos (`1/x`), cuadrados (`x²`), raíces cuadradas (`2√x`), gestión de memoria (`MC`, `MR`, `M+`, `M-`, `MS`) e historial de operaciones.
* **Calculadora Científica:** Funciones trigonométricas (`sin`, `cos`, `tan`) en grados (`DEG`), logaritmos (`ln`, `log`), potencias (`^`, `x²`, `x³`), raíces, factoriales (`n!`), valor absoluto (`abs`) y constantes matemáticas ($\pi$, $e$).
* **Convertidor de Unidades:** Transformación instantánea de valores dentro de las categorías de **Longitud** (metros, kilómetros, etc.), **Peso** y **Temperatura**.
* **Módulo de Geometría:** Cálculo dinámico de área y perímetro para **Rectángulo**, **Círculo** y **Triángulo**, incluyendo un gráfico ilustrativo con dimensiones en tiempo real y las fórmulas aplicadas.

### Capturas de Pantalla

| Módulo de Geometría | Convertidor de Unidades | Calculadora Científica | Calculadora Estándar |
| :---: | :---: | :---: | :---: |
| ![Geometría](img1.png) | ![Convertidor](img2.png) | ![Científica](img3.png) | ![Estándar](img4.png) |

## 2. Por qué esta idea y no otra
La mayoría de las calculadoras preinstaladas en Android son demasiado básicas o carecen de herramientas de apoyo visual para geometría y conversión rápida en una misma pantalla. Por otro lado, las aplicaciones matemáticas más completas suelen estar saturadas de publicidad, requieren conexión a internet o tienen interfaces desactualizadas y poco legibles.

**MathApp** resuelve este problema integrando cálculo estándar, científico, conversión de unidades y geometría visual en una sola aplicación nativa, 100% offline, sin anuncios y con una interfaz moderna en modo oscuro diseñada para el uso académico y diario.

## 3. Tecnologías usadas
**En la aplicación:**
* **Lenguaje de programación:** Kotlin
* **Interfaz de usuario (UI Toolkit):** Jetpack Compose (Material Design 3 + Material Icons Extended)
* **Arquitectura y estado:** AndroidX Lifecycle, ViewModel y Compose State
* **Asincronía:** Kotlin Coroutines (`kotlinx-coroutines-android`)

**En el desarrollo:**
* **IDE:** Android Studio
* **Sistema de construcción:** Gradle Kotlin DSL (`build.gradle.kts`)
* **Control de versiones:** Git y GitHub

## 4. Prerrequisitos
Para instalar y utilizar la aplicación en un dispositivo Android se requiere:
* **Sistema operativo:** Android 8.0 (API 26) o superior.
* **Espacio de almacenamiento:** Al menos 30 MB libres.
* **Permisos:** Habilitar la opción *"Instalar aplicaciones de origen desconocido"* en los ajustes del dispositivo para instalar el archivo `.apk`.

## 5. Cómo instalar el .apk
1. Descarga el archivo [`mathapp.apk`](https://github.com/RencriptedP2/MathApp/raw/main/mathapp.apk) directamente desde la raíz de este repositorio (o desde la sección de Releases).
2. Abre el archivo descargado desde el gestor de archivos o las notificaciones de tu dispositivo Android.
3. Si el sistema lo solicita, concede el permiso **"Permitir desde esta fuente"**.
4. Presiona **Instalar** y abre **MathApp** desde tu cajón de aplicaciones.

## 6. Requisitos para desarrollar la app
Si deseas clonar, modificar o compilar el código fuente en tu equipo necesitas:
* **Android Studio** (versión Iguana, Ladybug o superior).
* **JDK 17** o superior configurado en el entorno.
* **Android SDK** con API 26 (Android 8.0) como mínimo y SDK de compilación actualizado.
* **Git** instalado en el sistema.
* Un emulador AVD configurado o un dispositivo físico Android con **Depuración USB** activada.

## 7. Cómo se desarrolla la app (Estructura del proyecto)
El proyecto está organizado bajo la estructura estándar de Android con Jetpack Compose y gestión reactiva de estado mediante `ViewModel`:

```text
MathApp/
├── .idea/                  # Configuración del entorno de Android Studio
├── app/                    # Módulo principal de la aplicación
│   └── src/main/
│       ├── java/           # Código fuente en Kotlin (pantallas Compose, ViewModels y lógica matemática)
│       ├── res/            # Recursos gráficos, iconos, temas y cadenas de texto
│       └── AndroidManifest.xml
├── gradle/                 # Wrapper y configuración de versiones de Gradle
├── build.gradle.kts        # Configuración de compilación a nivel de proyecto
├── settings.gradle.kts     # Definición de módulos del proyecto
├── mathapp.apk             # Instalador compilado listo para Android
├── app-debug.apk           # Compilación de depuración
├── img1.png - img4.png     # Capturas de pantalla de los módulos
└── README.md               # Documentación principal del repositorio
```

## 8. Cómo compilarla y ejecutarla en un dispositivo
1. **Clona este repositorio en tu máquina local:**
   ```bash
   git clone [https://github.com/RencriptedP2/MathApp.git](https://github.com/RencriptedP2/MathApp.git)
   ```
2. **Abre el proyecto:** Inicia **Android Studio**, selecciona *Open* y elige la carpeta raíz `MathApp`.
3. **Sincroniza Gradle:** Espera a que Android Studio descargue automáticamente las dependencias de Kotlin y Jetpack Compose.
4. **Conecta tu dispositivo:** Conecta un teléfono Android por cable USB (con la **Depuración USB** activada en *Opciones de desarrollador*) o inicia un emulador AVD.
5. **Compila y ejecuta:** Selecciona tu dispositivo en la barra superior de Android Studio y presiona **Run** (`Shift + F10`) o ejecuta `./gradlew installDebug` en la terminal.

## 9. Release y enlace de descarga
* **Versión actual:** `v1.0.0` (Android `.apk`)
* **Descarga directa del APK:** [Descargar mathapp.apk](https://github.com/RencriptedP2/MathApp/raw/main/mathapp.apk)
* **Repositorio y Releases:** [https://github.com/RencriptedP2/MathApp/releases](https://github.com/RencriptedP2/MathApp/releases)

## Datos
**MathApp** funciona de manera completamente local (*offline*) y **no requiere ni utiliza una base de datos externa** (como Firestore, Realtime Database o SQLite). Todos los cálculos, conversiones, memorias (`MC`, `MR`, `M+`, `M-`, `MS`) e historial temporal de operaciones se gestionan en memoria durante la sesión activa mediante **Compose State** y **ViewModel**, sin almacenar datos personales del usuario.

## Declaración de uso de IA
Durante el desarrollo de **MathApp** se utilizaron herramientas de inteligencia artificial (**Gemini**) como apoyo activo en las siguientes áreas:

* **Desarrollo del programa:** Asistencia en la escritura y estructuración de pantallas en **Jetpack Compose**, implementación de la lógica matemática y de conversión de unidades, y depuración de errores (*debugging*).
* **Documentación:** Estructuración, redacción y formato de este archivo `README.md`.

Todo el código generado o sugerido fue revisado, adaptado, compilado y probado manualmente por el autor en Android Studio para verificar su correcto funcionamiento.

---

## Autor y Licencia
* **Autor:** Dario Alanis Flores — [@RencriptedP2](https://github.com/RencriptedP2)
* **Licencia:** Proyecto académico distribuido bajo la **Licencia MIT**.
