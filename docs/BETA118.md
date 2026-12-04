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
- En la fila «Continuar» de Midnight se reduce el icono/altura y se quita la línea de categoría; mantiene un área de apertura de 52 dp. Otras filas no cambian.

## Validación y límites

- `clean assembleBeta lintBeta -PauraSideBySide=true --no-daemon`: `BUILD SUCCESSFUL` en 4m10s. Lint: 0 errores, 64 advertencias y 4 avisos. No se ejecutaron suites automáticas.
- Para evitar la firma incompatible con beta97 `.local` del perfil secundario (usuario Android 10), se añadió `-PauraSideBySideSuffix=.local118`. `assembleBeta lintBeta -PauraSideBySide=true '-PauraSideBySideSuffix=.local118' --no-daemon`: `BUILD SUCCESSFUL` en 2m51s. Lint: 0 errores, 67 advertencias y 4 avisos; aumento de 3 advertencias por revisar.
- Tras cachear el orden del Catálogo, la compilación incremental terminó en `BUILD SUCCESSFUL` en 3m20s; lint conserva 0 errores, 67 advertencias y 4 avisos.
- Con la caché de búsqueda añadida, `assembleBeta lintBeta -PauraSideBySide=true '-PauraSideBySideSuffix=.local118' --no-daemon` terminó en `BUILD SUCCESSFUL` en 3m11s. Lint: 0 errores, 67 advertencias y 4 avisos.
- Con el pulido visual compacto, `assembleBeta lintBeta -PauraSideBySide=true '-PauraSideBySideSuffix=.local118' --no-daemon` terminó en `BUILD SUCCESSFUL` en 3m20s. Lint: 0 errores, 67 advertencias y 4 avisos; no se ejecutaron suites automáticas.
- Rebuild tras corregir migración del snapshot: `assembleBeta lintBeta -PauraSideBySide=true '-PauraSideBySideSuffix=.local118' --no-daemon`: `BUILD SUCCESSFUL` en 2m57s; lint 0 errores, 67 advertencias y 4 hints. Sin suites automáticas.
- Build final con fila «Continuar» compacta: mismo comando, `BUILD SUCCESSFUL` en 3m06s; lint 0 errores, 67 advertencias y 4 hints. Sin suites automáticas.
- AAPT confirma `dev.senda.launcher.local118`, etiqueta `Aura Launcher Local beta118`, versión `0.84.0-beta118`, código 118.
- APK instalado final: 16,123,221 bytes; SHA-256 `05043F5E5144392387475B368BE2377DFB4848615AAC1AA20034A67B3040C224`.
- Apksigner verifica certificado SHA-256 `6caf34464b7712452473885d5258e5273e2d0ef3ff2f6ae35f94db90268aa3f0`.
- ADB instaló beta118 con `install -r`; `dumpsys package` confirma `dev.senda.launcher.local118`, versión 0.84.0-beta118/código 118. APK extraído del teléfono y APK local coinciden en SHA-256. Apertura confirmada.
- La captura portrait previa confirma el grafito Midnight, jerarquía más escueta y foco claro tras migrar el snapshot activo; un PiP de YouTube tapa parcialmente el borde derecho. La captura después de compactar «Continuar» salió negra aunque Android registró `MainActivity` como mostrada; esa fila queda sin revisión visual. No se alteraron ajustes del teléfono ni el rol Inicio.
- `git diff --check` pasó. La revisión es de código fuente; no implica medición comparativa de rendimiento en dispositivo.
- No se añaden ni ejecutan suites automáticas.
- La tipografía usada es Noto Sans local. No se incorporó SST original de Sony: los materiales disponibles no verifican una licencia/distribución del archivo tipográfico para el proyecto.
- ADB confirmó `Success`; `dumpsys package` informa versión 118/código 118 en `dev.senda.launcher.local118`, usuario Android 0. El hash SHA-256 del APK extraído del teléfono coincide con el APK local.
- Beta114 sigue instalada en `dev.senda.launcher.debug`, versión 114/código 114. Beta97 `dev.senda.launcher.local` permanece instalada en el usuario Android 10; su firma incompatible impidió actualizarla desde el usuario 0. No se desinstaló ninguna app.
- La reducción de invalidaciones se deduce de dónde se leen los estados en Compose. La captura es una revisión estática; no se ha medido consumo de CPU, GPU, energía ni fluidez en el Motorola.
- Commit final `bf7df3b` publicado en `main` de GitHub. No incluir credenciales en el repositorio.
- La compactación de «Continuar» y su registro documental aún están sin commit ni push.

## Pendientes

- Obtener captura sin PiP mediante una sesión limpia del usuario; revisar densidad/jerarquía del Inicio en pantallas pequeñas y tamaños de fuente grandes.
- Revisar en movimiento el tinte del fondo al cambiar de carátula y la cadencia con reproducción a velocidad normal, lenta y rápida.
- Medir fluidez y consumo en Motorola. No cambiar el Inicio predeterminado sin autorización específica.
