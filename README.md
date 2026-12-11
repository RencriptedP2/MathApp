# 🧮 MathApp

Aplicación móvil nativa para Android desarrollada en **Kotlin** con **Jetpack Compose**. Diseñada para ofrecer cálculos matemáticos diarios, científicos, conversiones de unidades y resolución visual de figuras geométricas desde una interfaz moderna en modo oscuro.

---

## 1. Descripción del Proyecto
**MathApp** reúne las herramientas matemáticas más utilizadas por estudiantes y profesionales en una sola aplicación ligera, rápida e intuitiva. Su interfaz implementa **Material Design 3** con un esquema de colores oscuros (*Dark Mode*) personalizado, pensado para mejorar la legibilidad, reducir la fatiga visual y ofrecer una navegación fluida mediante un menú lateral (*Navigation Drawer*) entre sus cuatro módulos principales.

## 2. Características Principales
* **Calculadora Estándar:** Operaciones aritméticas básicas, porcentajes, inversos (`1/x`), cuadrados (`x²`), raíces cuadradas (`²√x`), gestión de memoria (`MC`, `MR`, `M+`, `M-`, `MS`) e historial de operaciones.
* **Calculadora Científica:** Funciones trigonométricas (`sin`, `cos`, `tan`) en grados (`DEG`), logaritmos (`ln`, `log`), potencias (`^`, `x²`, `x³`), raíces, factoriales (`n!`), valor absoluto (`abs`) y constantes matemáticas (\(\pi\), \(e\)).
* **Convertidor de Unidades:** Transformación instantánea de valores entre múltiples unidades dentro de las categorías de **Longitud** (metros, kilómetros, etc.), **Peso** y **Temperatura**.
* **Módulo de Geometría:** Cálculo dinámico de área y perímetro para **Rectángulo**, **Círculo** y **Triángulo**, incluyendo un gráfico ilustrativo con dimensiones en tiempo real y las fórmulas aplicadas.

## 3. Capturas de Pantalla

| Módulo de Geometría | Convertidor de Unidades | Calculadora Científica | Calculadora Estándar |
| :---: | :---: | :---: | :---: |
| ![Geometría](img1.png) | ![Convertidor](img2.png) | ![Científica](img3.png) | ![Estándar](img4.png) |

## 4. Tecnologías Utilizadas
* **Lenguaje de Programación:** Kotlin
* **UI Toolkit:** Jetpack Compose (Material 3 + Material Icons Extended)
* **Arquitectura y Estado:** AndroidX Lifecycle, ViewModel y Compose State
* **Asincronía:** Kotlin Coroutines (`kotlinx-coroutines-android`)
* **Entorno de Desarrollo:** Android Studio & Gradle Kotlin DSL (`build.gradle.kts`)
* **Control de Versiones:** Git y GitHub

## 5. Requisitos Previos
Para compilar y ejecutar este proyecto en tu entorno local necesitas:
* **Android Studio** (versión Ladybug / Iguana o superior recomendada).
* **JDK 17** o superior configurado en Android Studio.
* **Android SDK** (API 26 / Android 8.0 como mínimo recomendado).
* Un emulador AVD o un dispositivo físico Android con depuración USB activada (o instalar directamente el archivo `mathapp.apk` incluido en este repositorio).

## 6. Instalación y Uso

### Opción A: Instalar el APK directamente en Android
1. Descarga el archivo [`mathapp.apk`](https://github.com) desde la raíz de este repositorio.
2. Ábrelo en tu dispositivo Android y permite la instalación desde orígenes desconocidos si el sistema lo solicita.

### Opción B: Compilar desde el código fuente
1. **Clona este repositorio:**
   ```bash
   git clone https://github.com
   ```
2. **Abre el proyecto:**
   Inicia **Android Studio**, selecciona *Open* y busca la carpeta `MathApp`.
3. **Sincroniza Gradle:**
   Espera a que Android Studio descargue automáticamente las dependencias de Jetpack Compose y Kotlin.
4. **Ejecuta la aplicación:**
   Selecciona tu dispositivo o emulador en la barra superior y presiona **Run** (`Shift + F10`).

## 7. Estructura del Proyecto
```text
MathApp/
├── .idea/                      # Configuración del entorno de desarrollo
├── app/                        # Código fuente de la aplicación (Kotlin + Jetpack Compose)
├── gradle/                     # Wrapper y configuración de Gradle
├── build.gradle.kts            # Configuración de compilación a nivel de proyecto
├── settings.gradle.kts         # Configuración de módulos de Gradle
├── mathapp.apk                 # Instalador compilado listo para Android
├── app-debug.apk               # Compilación de depuración
├── img1.png - img4.png         # Capturas de pantalla de la interfaz
└── README.md                   # Documentación principal del repositorio
```

## 8. Contribución
Este proyecto fue desarrollado con fines académicos. Si deseas sugerir mejoras o reportar algún error:
1. Haz un *Fork* del repositorio en [RencriptedP2/MathApp](https://github.com/RencriptedP2/MathApp).
2. Crea una rama para tu mejora (`git checkout -b feature/Mejora`).
3. Realiza tus cambios y haz *Commit* (`git commit -m 'Agrega mejora en geometría'`).
4. Sube tus cambios (`git push origin feature/Mejora`) y abre un *Pull Request*.

## 9. Autor y Licencia
* **Autor:** Dario Alanis Flores [RencriptedP2](https://github.com/RencriptedP2)
* **Licencia:** Este proyecto es de uso académico y se distribuye bajo la **Licencia MIT**.
