# Tarea 13 – Catálogo de dispositivos con RecyclerView

**Instituto Superior Tecnológico Guayaquil (ISTG)**  
**Asignatura:** Programación Móvil – DSHI-314  
**Estudiante:** Jarel Isaac Carreño Espinar

## Descripción
Aplicación Android en Kotlin que presenta un catálogo de dispositivos usando RecyclerView y tarjetas Material Design.

## Funcionalidades
- Ocho dispositivos iniciales con iconos ilustrativos.
- Vista de lista y cuadrícula con cambio desde la interfaz.
- Dos columnas en teléfonos y cuatro columnas en dispositivos con ancho mínimo de 600 dp.
- Conservación del modo de visualización al girar la pantalla.
- Agregar un dispositivo al inicio de la lista.
- Eliminar un elemento mediante pulsación prolongada.
- Abrir una pantalla de detalle al tocar una tarjeta.

## Estructura
- `app/src/main/java/com/istg/edu/ec/holamundo/`: modelo, adaptador y actividades.
- `app/src/main/res/layout/`: pantallas y tarjeta del catálogo.
- `app/src/main/res/values/integers.xml`: dos columnas para teléfonos.
- `app/src/main/res/values-sw600dp/integers.xml`: cuatro columnas para tabletas.

## Tecnologías y dependencias
- Kotlin
- Android SDK 35
- RecyclerView 1.3.2
- Material Components 1.12.0
- AndroidX AppCompat 1.7.0
- JDK 17

## Abrir en Android Studio
1. Descarga el repositorio como ZIP o clónalo.
2. En Android Studio, selecciona **Open** y elige la carpeta raíz.
3. Espera la sincronización de Gradle.
4. Ejecuta la app en un emulador o dispositivo Android.

## Evidencias
Sube en `evidencias/` las capturas reales de: catálogo en lista, catálogo en cuadrícula, detalle, dispositivo agregado y dispositivo eliminado. Las ilustraciones de diseño no sustituyen las capturas de ejecución.

## Autor
Jarel Isaac Carreño Espinar
