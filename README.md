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
- Contador dinámico en el título: **Dispositivos (N)**; se actualiza al agregar o eliminar.
- Borde violeta de mayor grosor para tarjetas de tablet, plegable, televisor o Chromebook.

## Ejercicios de refuerzo implementados

### 1. Contador en el título
El método `actualizarContador(cantidad)` actualiza el TextView del encabezado usando el formato `Dispositivos (%1$d)`. El adaptador notifica el nuevo `itemCount` después de insertar o quitar elementos. Así, el contador refleja el tamaño real de la colección.

### 2. Tarjeta destacada
En `onBindViewHolder` se comprueba si el nombre contiene tablet, plegable, televisor o Chromebook. Si coincide, se asigna un borde violeta de 3 dp; en caso contrario se restaura el borde normal de 1 dp. Se restablece el estilo en cada enlace para evitar que una tarjeta reciclada conserve el borde de otro elemento.

## Estructura
- `app/src/main/java/com/istg/edu/ec/holamundo/`: modelo, adaptador y actividades.
- `app/src/main/res/layout/`: pantallas y tarjeta del catálogo.
- `app/src/main/res/values/integers.xml`: dos columnas para teléfonos.
- `app/src/main/res/values-sw600dp/integers.xml`: cuatro columnas para tabletas.
- `app/src/main/res/values/colors.xml` y `dimens.xml`: estilos del borde destacado.

## Tecnologías y dependencias
- Kotlin
- Android SDK 35
- RecyclerView 1.3.2
- Material Components 1.12.0
- AndroidX AppCompat 1.7.0
- JDK 17

## Verificación pendiente en Android Studio
Ejecutar en un emulador o dispositivo real y tomar capturas propias de: catálogo inicial; modo cuadrícula en teléfono; modo cuadrícula en tablet; detalle al tocar una tarjeta; contador tras agregar; contador tras eliminar; tarjeta con borde destacado. Las capturas deben añadirse a la carpeta de evidencias de la entrega después de comprobar el funcionamiento.

## Abrir en Android Studio
1. Descarga el repositorio como ZIP o clónalo.
2. En Android Studio, selecciona **Open** y elige la carpeta raíz.
3. Espera la sincronización de Gradle.
4. Ejecuta la app en un emulador o dispositivo Android.

## Autor
Jarel Isaac Carreño Espinar
