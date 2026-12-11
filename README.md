# 🧮 MathApp

Aplicación móvil nativa para Android desarrollada en **Kotlin** con **Jetpack Compose**. Diseñada para ofrecer cálculos matemáticos diarios, científicos, conversiones de unidades y resolución visual de figuras geométricas desde una interfaz moderna en modo oscuro.

---

## 1. ¿Qué es la app?
**MathApp** es una aplicación móvil nativa para Android que reúne en un solo lugar las herramientas matemáticas más utilizadas por estudiantes y profesionales: calculadora estándar, calculadora científica, convertidor de unidades y solucionador visual de geometría. Su interfaz implementa **Material Design 3** con un esquema de colores oscuros (*Dark Mode*) personalizado, pensado para mejorar la legibilidad, reducir la fatiga visual y ofrecer una navegación fluida mediante un menú lateral (*Navigation Drawer*).

### Módulos principales
* **Calculadora Estándar:** Operaciones aritméticas básicas, porcentajes, inversos (`1/x`), cuadrados (`x²`), raíces cuadradas (`²√x`), gestión de memoria (`MC`, `MR`, `M+`, `M-`, `MS`) e historial de operaciones.
* **Calculadora Científica:** Funciones trigonométricas (`sin`, `cos`, `tan`) en grados (`DEG`), logaritmos (`ln`, `log`), potencias (`^`, `x²`, `x³`), raíces, factoriales (`n!`), valor absoluto (`abs`) y constantes matemáticas (π, e).
* **Convertidor de Unidades:** Transformación instantánea de valores entre múltiples unidades dentro de las categorías de **Longitud** (metros, kilómetros, centímetros, pulgadas, pies, millas), **Peso** (kilogramos, gramos, libras, onzas) y **Temperatura** (Celsius, Fahrenheit, Kelvin).
* **Módulo de Geometría:** Cálculo dinámico de área y perímetro para **Rectángulo**, **Círculo** y **Triángulo**, incluyendo un gráfico ilustrativo con dimensiones en tiempo real y las fórmulas aplicadas.

### Capturas de pantalla

| Módulo de Geometría | Convertidor de Unidades | Calculadora Científica | Calculadora Estándar |
| :---: | :---: | :---: | :---: |
| ![Geometría](img1.png) | ![Convertidor](img2.png) | ![Científica](img3.png) | ![Estándar](img4.png) |

---

## 2. ¿Por qué esta idea y no otra?
Muchos estudiantes y usuarios diarios necesitan alternar constantemente entre una calculadora básica, una científica, un conversor de unidades y tablas de fórmulas geométricas. Las aplicaciones existentes suelen estar saturadas de publicidad invasiva, cobran por mostrar fórmulas o requieren conexión a internet. 

**MathApp** nació para resolver este problema ofreciendo una herramienta todo-en-uno **100% offline, libre de anuncios y con retroalimentación visual** (como el trazado dinámico de figuras geométricas con sus fórmulas), priorizando la rapidez y una interfaz moderna en modo oscuro.

---

## 3. Tecnologías usadas

### En la aplicación
* **Lenguaje de programación:** Kotlin
* **UI Toolkit:** Jetpack Compose (Material Design 3 + Material Icons Extended)
* **Arquitectura y gestión de estado:** AndroidX Lifecycle, ViewModel y Compose State
* **Asincronía:** Kotlin Coroutines (`kotlinx-coroutines-android`)

### En el desarrollo
* **IDE:** Android Studio
* **Sistema de compilación:** Gradle Kotlin DSL (`build.gradle.kts`)
* **Control de versiones:** Git y GitHub
* **Asistencia de Inteligencia Artificial:** Modelos de lenguaje (LLM) utilizados como herramienta de apoyo en el desarrollo, depuración y documentación.

---

## 4. Prerrequisitos
Para instalar y ejecutar la aplicación en un teléfono o tableta Android se necesita únicamente:
* Dispositivo con **Android 8.0 (API 26)** o superior.
* Al menos **30 MB** de espacio de almacenamiento disponible.
* Permiso habilitado para instalar aplicaciones desde orígenes desconocidos (al instalar mediante archivo `.apk`).
* *No requiere conexión a internet ni creación de cuentas.*

---

## 5. Cómo instalar la aplicación (.apk)
1. Descarga el archivo [`mathapp.apk`](https://github.com) desde este repositorio o desde la sección de Releases.
2. Abre el archivo descargado desde el gestor de archivos o la barra de notificaciones de tu dispositivo Android.
3. Si el sistema muestra una advertencia de seguridad, selecciona **Configuración** y activa **Permitir desde esta fuente**.
4. Presiona **Instalar** y espera a que finalice el proceso para abrir **MathApp**.

---

## 6. Requisitos para desarrollar la app
Si deseas clonar el código fuente y modificar o auditar el proyecto en tu computadora, necesitas:
* **Android Studio** (versión Iguana, Ladybug o superior).
* **JDK 17** o superior configurado en el entorno.
* **Android SDK** con API 26 como mínimo (y API 34/35 recomendada para compilar).
* **Git** instalado para clonar el repositorio.
* Un dispositivo físico Android con **Depuración USB** activada o un emulador AVD configurado.

---

## 7. Cómo se desarrolla la app (Estructura del proyecto)
El proyecto está estructurado siguiendo las convenciones estándar de Android moderno con Kotlin y Jetpack Compose:

```text
MathApp/
├── app/
│   └── src/main/
│       ├── java/com/.../mathapp/   # Código fuente en Kotlin (pantallas Compose, ViewModels y lógica matemática)
│       ├── res/                    # Recursos gráficos, íconos, temas y cadenas de texto
│       └── AndroidManifest.xml     # Configuración general y permisos de la aplicación
├── gradle/                         # Wrapper y librerías de Gradle
├── build.gradle.kts                # Configuración de compilación a nivel de proyecto
├── settings.gradle.kts             # Configuración de módulos de Gradle
├── mathapp.apk                     # Instalador compilado listo para Android
├── img1.png - img4.png             # Capturas de pantalla de la interfaz
└── README.md                       # Documentación principal del repositorio
```

---

## 8. Cómo compilar y ejecutar en un dispositivo
1. **Clona este repositorio en tu computadora:**
   ```bash
   git clone https://github.com
   ```
2. **Abre el proyecto:** Inicia **Android Studio**, haz clic en **Open** y selecciona la carpeta `MathApp`.
3. **Sincroniza Gradle:** Espera a que Android Studio descargue automáticamente todas las dependencias de Kotlin y Jetpack Compose.
4. **Conecta tu dispositivo:** Conecta tu teléfono Android mediante cable USB (con la **Depuración USB** activa en *Opciones de desarrollador*) o inicia un emulador.
5. **Compila y ejecuta:** Selecciona tu dispositivo en la barra superior de herramientas y presiona el botón **Run** (`Shift + F10`).

---

## 9. Release / Enlace de descarga
Puedes descargar la última versión compilada de la aplicación directamente desde los siguientes enlaces:
* **Descarga directa del APK:** [mathapp.apk (v1.0)](https://github.com)
* **Página de Releases del repositorio:** [Releases de MathApp](https://github.com)

---

## Datos (Base de datos)
**MathApp** funciona de manera **100% local en memoria** durante la sesión del usuario. No utiliza servicios de base de datos externos (como Firestore o Realtime Database) ni almacenamiento persistente en SQLite, por lo que no recopila ni almacena datos personales.

---

## Declaración de Uso de Inteligencia Artificial
En cumplimiento con las normas de integridad académica del curso, se declara que se utilizaron herramientas de **Inteligencia Artificial Generativa** como asistente durante el desarrollo de **MathApp**. Específicamente, la IA se empleó para:
* Apoyo en la redacción y estructuración de componentes de interfaz en **Jetpack Compose**.
* Asistencia en la lógica de fórmulas matemáticas y conversión de unidades.
* Depuración de errores de compilación y optimización del código en **Kotlin**.
* Estructuración y redacción de la documentación técnica (`README.md`).

*Todo el código generado fue revisado, probado, integrado y adaptado manualmente por el autor para garantizar el correcto funcionamiento de la aplicación.*

## Autor y Licencia
* **Autor:** Dario Alanis Flores — [@RencriptedP2](https://github.com/RencriptedP2)
* **Licencia:** Proyecto de uso académico distribuido bajo la **Licencia MIT**.
