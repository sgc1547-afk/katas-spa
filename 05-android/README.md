# Módulo móvil Android – GA8-220501096-AA2-EV01 y EV02

Contiene solo el código fuente que se reemplaza en un proyecto nuevo de Android Studio.

## HolaMundo (AA2-EV01)
1. Android Studio → **New Project** → **Empty Views Activity**.
2. Name: `HolaMundo` · Package: `co.katasspa.holamundo` · Language: **Java** · Minimum SDK: API 24.
3. Reemplazar `MainActivity.java`, `res/layout/activity_main.xml` y `res/values/strings.xml` con los de esta carpeta.
4. Ejecutar en el emulador (botón ▶) y generar el APK: **Build → Build App Bundle(s) / APK(s) → Build APK(s)**.

## KatasSpaApp (AA2-EV02)
1. **New Project** → **Empty Views Activity** · Name: `KatasSpa` · Package: `co.katasspa.app` · Language: **Java** · Minimum SDK: API 24.
2. Copiar los 3 archivos `.java` en `app/src/main/java/co/katasspa/app/`.
3. Copiar `activity_main.xml` y `activity_agendar.xml` en `res/layout/` y `strings.xml` en `res/values/`.
4. En `AndroidManifest.xml` reemplazar el contenido por el de esta carpeta (si el tema generado tiene otro nombre, dejar el que creó Android Studio).
5. Encender la API (puerto 8081) y ejecutar en el emulador. El emulador llega al computador con `10.0.2.2`.
6. Generar el APK: **Build → Build APK(s)**. Queda en `app/build/outputs/apk/debug/app-debug.apk`.
