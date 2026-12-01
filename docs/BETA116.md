# Beta116 · Inicio y navegación inspirados en Niagara

1 de diciembre de 2026. 0.82.0-beta116, código 116. Integra Sony beta115 5a7637e y coreografía 3f88695. Rama codex/beta116-niagara.

## Cambios visibles

- Inicio dedicado a favoritas y bloques del usuario. Todas las apps se abre con el botón o A–Z. Catálogo y favoritas conservan posiciones independientes. Atrás e Inicio recuperan favoritas y cancelan saltos pendientes.
- Altura de Inicio ajustable de 0 a 40 % desde los tamaños de Inicio. Se reserva espacio medido para dos filas; en pantallas compactas y con el buscador abierto se prioriza el contenido. Se reducen los controles permanentes de edición de las filas.
- Navegación alfabética adicional desde el borde opuesto. El arrastre vertical continuo selecciona letras y muestra una burbuja junto al dedo. El rail visible conserva su interacción y accesibilidad.
- Deslizar una app hacia el final de lectura abre un diálogo temático con accesos Android reales, hasta seis apps relacionadas y widgets de esa aplicación disponibles para añadir a Inicio. El gesto se refleja en RTL. La configuración relacionada y las imágenes personales conservan sus identidades originales.
- Botón inferior configurable. Toque y deslizamiento hacia arriba pueden abrir búsqueda, Centro rápido o una aplicación. Mantener pulsado abre su editor. La restauración de respaldo actualiza sus acciones en ejecución.
- Se integran las escenas de clima y las transiciones por familia de la rama de coreografía con los materiales Sony recientes. Las fichas históricas beta113 de ambas líneas se preservan por separado.

## Skills y decisiones

animated-sprites quedó instalada en C:/Users/victus/.agents/skills/animated-sprites mediante npx skills add https://github.com/elithrar/dotfiles --skill animated-sprites --global --agent codex --yes. Se consultó su guía de revisión para conservar anclajes y distinguir comprobación estructural de aceptación perceptual. También se aplicaron ponytail, caveman y animate.

El popup es central porque el diálogo compartido no expone origen de fila. Los widgets se añaden mediante el flujo existente de Android; su vinculación/configuración sigue siendo una acción del usuario. Apps relacionadas limitadas a seis por aplicación. Estas asociaciones y los botones se incluyen en el respaldo.

## Validación final

El 1 de diciembre de 2026, assembleBeta lintBeta --max-workers=2 terminó con BUILD SUCCESSFUL en 3 min 50 s. Resultado de lint, 0 errores, 62 advertencias y 4 avisos. git diff --check correcto. No se añadieron ni ejecutaron suites automáticas.

La primera compilación detectó el import de DisposableEffect pendiente y se corrigió. La siguiente ejecución de lint detectó lectura no observable del idioma del dispositivo en el editor del botón. Se cambió a LocalConfiguration.current.locales[0], manteniendo activa la regla. Las dos comprobaciones finales se ejecutaron sobre el código completo.

Revisión cruzada de fuente concluida. Se corrigieron el límite de altura para reservar dos filas, la cancelación de saltos al volver a favoritas y la recarga de botones después de restaurar respaldos. La última revisión confirmó esas correcciones y la limpieza de la burbuja lateral al cancelar. Las posiciones del gesto se observan fuera de la composición de Inicio; la burbuja actualiza su colocación en el ámbito local.

AAPT confirma dev.senda.launcher.debug, código 116 y 0.82.0-beta116. Apksigner verifica la firma del candidato. APK guardado fuera de Git en C:/Users/victus/Documents/Aura-private-beta116/aura-beta116.apk. SHA-256 e1740ae193f0eaabb8abd49525db4214fdf649b3bd7a0719c13764d6f8872a84.

## Entrega y pendientes

El usuario indicó «déjalo en GitHub solamente». Esta entrega publica el código y la documentación. La revisión visual y gestual en el Motorola queda pendiente. La fluidez y la fidelidad perceptual requieren comprobación física. El APK candidato conserva la firma local de compilación; compatibilidad con la instalación del teléfono pendiente de contrastar cuando se solicite instalar.

Comprobar en dispositivo la ida y vuelta entre favoritas/catálogo, arrastre desde ambos bordes, cancelación horizontal/vertical, texto grande, altura máxima, edición/restauración del botón, apertura de accesos reales y vinculación de widgets. El popup muestra acciones para añadir widgets a Inicio. Los accesos disponibles dependen de cada aplicación y de Android.
