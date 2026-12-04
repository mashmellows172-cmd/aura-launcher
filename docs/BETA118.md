# Beta118 · Caché del fondo PS4 y animación musical

Fecha: 3 de diciembre de 2026  
Versión: `0.84.0-beta118`, código 118  
Base: beta117 integrada localmente en `main`

## Cambios

- La lectura del pulso, color de portada y presencia multimedia ocurre en la fase de dibujo. Así, los estados animados no invalidan el bloque de `drawWithCache` que conserva las rutas y brochas del fondo Clásica.
- El tinte musical reutiliza el trazo de cresta y evita crear un gradiente por cada cambio del pulso.
- El fondo actualiza su estado musical como máximo a 60 Hz, aunque el panel tenga una pantalla de frecuencia superior. La animación sigue interpolando con tiempo de fotograma.
- La velocidad de reproducción recibida ahora ajusta la cadencia visual del pulso, acotada al rango 0.5–2.0; valores no finitos vuelven a 1.0.
- El Catálogo PS4 mantiene en memoria las secciones ordenadas por lista e idioma. Cambiar estados no relacionados con las apps ya no vuelve a ordenar cada grupo durante la recomposición.
- La normalización para búsqueda compila la expresión de marcas Unicode una sola vez y cachea las etiquetas normalizadas por lista e idioma, evitando repetir NFD/regex por cada carácter escrito.

## Validación y límites

- `clean assembleBeta lintBeta -PauraSideBySide=true --no-daemon`: `BUILD SUCCESSFUL` en 4m10s. Lint: 0 errores, 64 advertencias y 4 avisos. No se ejecutaron suites automáticas.
- Para evitar la firma incompatible con beta97 `.local` del perfil secundario (usuario Android 10), se añadió `-PauraSideBySideSuffix=.local118`. `assembleBeta lintBeta -PauraSideBySide=true '-PauraSideBySideSuffix=.local118' --no-daemon`: `BUILD SUCCESSFUL` en 2m51s. Lint: 0 errores, 67 advertencias y 4 avisos; aumento de 3 advertencias por revisar.
- Tras cachear el orden del Catálogo, la compilación incremental terminó en `BUILD SUCCESSFUL` en 3m20s; lint conserva 0 errores, 67 advertencias y 4 avisos.
- Con la caché de búsqueda añadida, `assembleBeta lintBeta -PauraSideBySide=true '-PauraSideBySideSuffix=.local118' --no-daemon` terminó en `BUILD SUCCESSFUL` en 3m11s. Lint: 0 errores, 67 advertencias y 4 avisos.
- AAPT confirma `dev.senda.launcher.local118`, etiqueta `Aura Launcher Local beta118`, versión `0.84.0-beta118`, código 118.
- APK instalado final: 16,123,221 bytes; SHA-256 `F91D7251449009F0D58C3A148D6A704F199B5A5FCDF45257FBB2BAED6F3172F4`.
- Apksigner verifica certificado SHA-256 `6caf34464b7712452473885d5258e5273e2d0ef3ff2f6ae35f94db90268aa3f0`.
- ADB instaló beta118 y la actualizó dos veces con `install -r`; `dumpsys package` confirma código/versión 118. Tras la última actualización, el APK extraído coincide en SHA-256 con el APK local y la app volvió a abrir, con proceso activo. No se modificó el rol Inicio ni se interactuó con controles.
- `git diff --check` pasó. La revisión es de código fuente; no implica medición comparativa de rendimiento en dispositivo.
- No se añaden ni ejecutan suites automáticas.
- ADB confirmó `Success`; `dumpsys package` informa versión 118/código 118 en `dev.senda.launcher.local118`, usuario Android 0. El hash SHA-256 del APK extraído del teléfono coincide con el APK local.
- Beta114 sigue instalada en `dev.senda.launcher.debug`, versión 114/código 114. Beta97 `dev.senda.launcher.local` permanece instalada en el usuario Android 10; su firma incompatible impidió actualizarla desde el usuario 0. No se desinstaló ninguna app.
- La reducción de invalidaciones se deduce de dónde se leen los estados en Compose. No se ha medido consumo de CPU, GPU, energía ni fluidez en el Motorola; esas métricas requieren una pasada física.
- Publicación de `main` a GitHub pendiente de iniciar sesión de GitHub/Git Credential Manager en este equipo. No incluir credenciales en el repositorio.

## Pendientes

- Revisar el tinte al cambiar de carátula y la cadencia con reproducción a velocidad normal, lenta y rápida.
- Medir fluidez y consumo en Motorola; la apertura quedó confirmada, pero la escena PS4 y animaciones no se revisaron en movimiento. No cambiar el Inicio predeterminado sin autorización específica.
- Publicar `main` al completar la autenticación GitHub local.
