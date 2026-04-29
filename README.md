# SIPO

**HERRAMIENTAS DE PROGRAMACIÓN MÓVIL I**  
**TRABAJO COLABORATIVO – SUBGRUPO B0 13**

**ENTREGA Final**

**PRESENTADO POR:**  
William Puerta Taquinas  
Heider Leyton Lopez  
Javier Steven Gomez Gonzalez

**PROFESOR:**  
William Matallana Porras

---

App Android de demostración para un **Sistema de Intercambio de Productos** (SIPO): catálogo, detalle de producto, chat de negociación, perfil de usuario y contenido complementario (vídeo, web, ayuda) desde un menú lateral tipo drawer.

## Requisitos

- **Android Studio** (recomendado: última versión estable compatible con AGP del proyecto).
- **JDK 11** (según `compileOptions` del módulo `app`).
- **SDK Android**: `minSdk` 24, `targetSdk` 36 (ver `app/build.gradle.kts`).

## Cómo ejecutar el proyecto

1. Abre la carpeta del proyecto en Android Studio.
2. Espera a que termine la sincronización de Gradle.
3. Selecciona un emulador o un dispositivo físico con depuración USB.
4. Pulsa **Run** (▶) sobre el módulo **app**.

Compilar un APK de depuración desde terminal (en la raíz del repo):

```bash
./gradlew :app:assembleDebug
```

El APK queda en `app/build/outputs/apk/debug/`.

## Inicio de sesión (demo)

No hay backend real: cualquier correo y contraseña no vacíos activan la sesión en memoria (`SesionUsuario`). Los campos se rellenan por defecto con valores de ejemplo (revisa `LoginFragment.kt`). El nombre mostrado en **Perfil** se deriva del correo (parte antes de `@`); puedes cambiarlo en el mismo fragmento asignando `SesionUsuario.nombreMostrado` como prefieras.

En **Perfil**, con sesión activa, puedes usar **Cerrar sesión** para volver a la pantalla de login.

## Estructura principal

| Ruta | Descripción |
|------|-------------|
| `app/src/main/java/com/example/sipo/` | Código Kotlin (UI por paquetes: `catalogo`, `detalle`, `chat`, `perfil`, `login`, etc.). |
| `app/src/main/java/com/example/sipo/data/` | Modelos (`Producto`), repositorio en memoria (`ProductoRepository`), estado de sesión (`SesionUsuario`). |
| `app/src/main/res/navigation/mobile_navigation.xml` | Grafo de navegación (Jetpack Navigation). |
| `app/src/main/res/layout/` | Layouts XML con **View Binding**. |
| `app/src/main/res/drawable/` | Iconos vectoriales, placeholders e **imágenes de producto** (PNG/WebP). |

## Personalizar imágenes del catálogo

1. Coloca tus archivos en `app/src/main/res/drawable/` (nombres en **minúsculas** y **guiones bajos**, sin espacios).
2. En `ProductoRepository.kt`, asigna `imagenCatalogoResId = R.drawable.tu_archivo` en cada `Producto` (sin extensión en código).

Las mismas referencias se usan en listado y detalle según el modelo actual.

## Tecnologías destacadas

- **Kotlin**, **Material Components**, **AppCompat**
- **Navigation Component** (fragments, argumentos)
- **View Binding**
- **Coil** (carga de imágenes locales y miniaturas remotas donde aplique)
- **DrawerLayout** + menú lateral (`MenuIzquierdoFragment`)

## Licencia y alcance

Proyecto educativo / demo; los datos y flujos no sustituyen un servicio en producción ni garantías de seguridad reales.
