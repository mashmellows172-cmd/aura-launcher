# Beta118 · Caché del fondo PS4 y animación musical

Fecha: 3 de diciembre de 2026  
Versión: `0.84.0-beta118`, código 118  
Base: beta117 integrada localmente en `main`

## Cambios

- La lectura del pulso, color de portada y presencia multimedia ocurre en la fase de dibujo. Así, los estados animados no invalidan el bloque de `drawWithCache` que conserva las rutas y brochas del fondo Clásica.
- El tinte musical reutiliza el trazo de cresta y evita crear un gradiente por cada cambio del pulso.
- El fondo actualiza su estado musical como máximo a 60 Hz, aunque el panel tenga una pantalla de frecuencia superior. La animación sigue interpolando con tiempo de fotograma.
- La velocidad de reproducción recibida ahora ajusta la cadencia visual del pulso, acotada al rango 0.5–2.0; valores no finitos vuelven a 1.0.

## Validación y límites

- `clean assembleBeta lintBeta -PauraSideBySide=true --no-daemon`: `BUILD SUCCESSFUL` en 4m10s. Lint: 0 errores, 64 advertencias y 4 avisos. No se ejecutaron suites automáticas.
- Para evitar la firma incompatible con beta97 `.local` del perfil secundario (usuario Android 10), se añadió `-PauraSideBySideSuffix=.local118`. `assembleBeta lintBeta -PauraSideBySide=true '-PauraSideBySideSuffix=.local118' --no-daemon`: `BUILD SUCCESSFUL` en 2m51s. Lint: 0 errores, 67 advertencias y 4 avisos; aumento de 3 advertencias por revisar.
- AAPT confirma `dev.senda.launcher.local118`, etiqueta `Aura Launcher Local beta118`, versión `0.84.0-beta118`, código 118.
- APK instalado: 16,123,221 bytes; SHA-256 `066CB74549A3BE5EE70F4485B842CE508501125B354B0B290DF5A9B6D0BEB39C`.
- Apksigner verifica certificado SHA-256 `6caf34464b7712452473885d5258e5273e2d0ef3ff2f6ae35f94db90268aa3f0`.
- `git diff --check` pasó. La revisión es de código fuente; no implica medición de rendimiento en dispositivo.
- No se añaden ni ejecutan suites automáticas.
- ADB confirmó `Success`; `dumpsys package` informa versión 118/código 118 en `dev.senda.launcher.local118`, usuario Android 0. El hash SHA-256 del APK extraído del teléfono coincide con el APK local.
- Beta114 sigue instalada en `dev.senda.launcher.debug`, versión 114/código 114. Beta97 `dev.senda.launcher.local` permanece instalada en el usuario Android 10; su firma incompatible impidió actualizarla desde el usuario 0. No se desinstaló ninguna app.
- La reducción de invalidaciones se deduce de dónde se leen los estados en Compose. No se ha medido consumo de CPU, GPU, energía ni fluidez en el Motorola; esas métricas requieren una pasada física.
- Publicación de `main` a GitHub pendiente de iniciar sesión de GitHub/Git Credential Manager en este equipo. No incluir credenciales en el repositorio.

## Pendientes

- Revisar el tinte al cambiar de carátula y la cadencia con reproducción a velocidad normal, lenta y rápida.
- Medir fluidez y consumo en Motorola; beta118 solo se instaló, no se abrió ni se probó visualmente. No cambiar el Inicio predeterminado sin autorización específica.
- Publicar `main` al completar la autenticación GitHub local.
