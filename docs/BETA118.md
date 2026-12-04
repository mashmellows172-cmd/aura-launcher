# Beta118 · Rendimiento y limpieza visual

Fecha: 4 de diciembre de 2026
Versión: `0.84.0-beta118`, código 118  
Base: beta117 integrada localmente en `main`

## Cambios

- La lectura del pulso, color de portada y presencia multimedia ocurre en la fase de dibujo. Así, los estados animados no invalidan el bloque de `drawWithCache` que conserva las rutas y brochas del fondo Clásica.
- El tinte musical reutiliza el trazo de cresta y evita crear un gradiente por cada cambio del pulso.
- El fondo actualiza su estado musical como máximo a 60 Hz, aunque el panel tenga una pantalla de frecuencia superior. La animación sigue interpolando con tiempo de fotograma.
- La velocidad de reproducción recibida ahora ajusta la cadencia visual del pulso, acotada al rango 0.5–2.0; valores no finitos vuelven a 1.0.
- El Catálogo PS4 mantiene en memoria las secciones ordenadas por lista e idioma. Cambiar estados no relacionados con las apps ya no vuelve a ordenar cada grupo durante la recomposición.
- La normalización para búsqueda compila la expresión de marcas Unicode una sola vez y cachea las etiquetas normalizadas por lista e idioma, evitando repetir NFD/regex por cada carácter escrito.
- Filtra y elimina alias duplicados antes de pedir metadatos al `PackageManager`, reduciendo consultas Binder al preparar el catálogo.
- El Inicio PS4 sustituye las tarjetas de alarma y agenda por filas táctiles compactas, mantiene el botón del Centro rápido en su tamaño mínimo accesible y reduce el aviso para elegir Inicio.
- Si la persona aún no eligió favoritas, el recordatorio ocupa una sola fila y deja la acción «Elegir» disponible; se conserva la apertura de apps con un toque, búsqueda, lista vertical y A–Z.
- El tema PS4 toma Midnight como paleta inicial y agrega una migración de una sola vez en preferencias y snapshot activo del editor para sustituir la paleta clásica, preservando otras paletas guardadas.
- En Midnight se ocultan el subtítulo del encabezado y el acceso de trofeos en el área principal para reducir ruido; la sala de trofeos sigue en el menú.

## Validación y límites

- `clean assembleBeta lintBeta -PauraSideBySide=true --no-daemon`: `BUILD SUCCESSFUL` en 4m10s. Lint: 0 errores, 64 advertencias y 4 avisos. No se ejecutaron suites automáticas.
- Para evitar la firma incompatible con beta97 `.local` del perfil secundario (usuario Android 10), se añadió `-PauraSideBySideSuffix=.local118`. `assembleBeta lintBeta -PauraSideBySide=true '-PauraSideBySideSuffix=.local118' --no-daemon`: `BUILD SUCCESSFUL` en 2m51s. Lint: 0 errores, 67 advertencias y 4 avisos; aumento de 3 advertencias por revisar.
- Tras cachear el orden del Catálogo, la compilación incremental terminó en `BUILD SUCCESSFUL` en 3m20s; lint conserva 0 errores, 67 advertencias y 4 avisos.
- Con la caché de búsqueda añadida, `assembleBeta lintBeta -PauraSideBySide=true '-PauraSideBySideSuffix=.local118' --no-daemon` terminó en `BUILD SUCCESSFUL` en 3m11s. Lint: 0 errores, 67 advertencias y 4 avisos.
- Con el pulido visual compacto, `assembleBeta lintBeta -PauraSideBySide=true '-PauraSideBySideSuffix=.local118' --no-daemon` terminó en `BUILD SUCCESSFUL` en 3m20s. Lint: 0 errores, 67 advertencias y 4 avisos; no se ejecutaron suites automáticas.
- Rebuild final tras corregir migración del snapshot: `assembleBeta lintBeta -PauraSideBySide=true '-PauraSideBySideSuffix=.local118' --no-daemon`: `BUILD SUCCESSFUL` en 2m57s; lint 0 errores, 67 advertencias y 4 hints. Sin suites automáticas.
- AAPT confirma `dev.senda.launcher.local118`, etiqueta `Aura Launcher Local beta118`, versión `0.84.0-beta118`, código 118.
- APK instalado final: 16,123,221 bytes; SHA-256 `BADE501C7DD1134F35C01A920F3854B9343D49F8E8C2888462F2EF7C187A46EE`.
- Apksigner verifica certificado SHA-256 `6caf34464b7712452473885d5258e5273e2d0ef3ff2f6ae35f94db90268aa3f0`.
- ADB instaló beta118 con `install -r`; `dumpsys package` confirma `dev.senda.launcher.local118`, versión 0.84.0-beta118/código 118. APK extraído del teléfono y APK local coinciden en SHA-256. Apertura confirmada.
- La captura portrait confirma el grafito Midnight, la jerarquía de texto más escueta y el foco claro después de migrar el snapshot activo; un PiP de YouTube tapa parcialmente el borde derecho. No se alteraron ajustes del teléfono ni el rol Inicio para limpiar la captura.
- `git diff --check` pasó. La revisión es de código fuente; no implica medición comparativa de rendimiento en dispositivo.
- No se añaden ni ejecutan suites automáticas.
- La tipografía usada es Noto Sans local. No se incorporó SST original de Sony: los materiales disponibles no verifican una licencia/distribución del archivo tipográfico para el proyecto.
- ADB confirmó `Success`; `dumpsys package` informa versión 118/código 118 en `dev.senda.launcher.local118`, usuario Android 0. El hash SHA-256 del APK extraído del teléfono coincide con el APK local.
- Beta114 sigue instalada en `dev.senda.launcher.debug`, versión 114/código 114. Beta97 `dev.senda.launcher.local` permanece instalada en el usuario Android 10; su firma incompatible impidió actualizarla desde el usuario 0. No se desinstaló ninguna app.
- La reducción de invalidaciones se deduce de dónde se leen los estados en Compose. La captura es una revisión estática; no se ha medido consumo de CPU, GPU, energía ni fluidez en el Motorola.
- Publicación de `main` a GitHub pendiente de iniciar sesión de GitHub/Git Credential Manager en este equipo. No incluir credenciales en el repositorio.

## Pendientes

- Obtener captura sin PiP mediante una sesión limpia del usuario; revisar densidad/jerarquía del Inicio en pantallas pequeñas y tamaños de fuente grandes.
- Revisar en movimiento el tinte del fondo al cambiar de carátula y la cadencia con reproducción a velocidad normal, lenta y rápida.
- Medir fluidez y consumo en Motorola. No cambiar el Inicio predeterminado sin autorización específica.
- Publicar `main` al completar la autenticación GitHub local.
