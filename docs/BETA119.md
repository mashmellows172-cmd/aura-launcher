# Beta119 · Lavado de cara minimalista Niagara + PS4

Fecha: 9 de diciembre de 2026
Versión: `0.85.0-beta119`, código 119
Base: beta118 (`c5c86d7`) en `main`

## Cambios

- **Inicio minimalista estilo Niagara (`HomeScreen.kt`)**:
  - Se oculta el buscador fijo y la barra permanente «Favoritas / Todas las apps» en Inicio para liberar espacio vertical y reducir ruido visual.
  - La búsqueda pasa a ser bajo demanda con entrada y salida animadas (`AnimatedVisibility`), activable desde el botón flotante inferior, gestos configurados en `"SEARCH"` o accesos del dispositivo; se cierra automáticamente con Atrás, limpiar búsqueda o solicitud de Inicio.
  - Al navegar al Catálogo (mediante el índice A–Z en ambos bordes o el enlace sutil «Todas las apps →» al final de Favoritas), aparece una barra compacta con «← Inicio» y el filtro «Juegos» para PS4.
  - Transición animada (`AnimatedContent`) entre Favoritas y Catálogo respetando reducción de movimiento, alto contraste y ahorro de energía.
- **Esencia PS4 en acabado Minimal (`HomeScreen.kt`, `Ps4PaletteColors.kt`, `Ps4Material.kt`, `Ps4Theme.kt`, `Ps4HeaderMotion.kt`, `QuickCenter.kt`)**:
  - Cabecera PS4 rediseñada sin caja pesada alrededor del reloj y clima: tipografía ligera (`ExtraLight`, espaciado refinado) flotando sobre las ondas, con barra superior más limpia (48 dp) y avatar circular.
  - Paletas PS4 (`Midnight`, `Clásico` y `Vita`) ajustadas con fondos más profundos, bordes más finos y halos más contenidos; se preservan los identificadores persistidos de preferencias.
  - Filas de apps PS4 más limpias y aireadas: placa `ps4TilePlate` con trazo de 0.75 dp y menor relleno (`iconSize + 6.dp`), subtítulo de categoría visible solo en la fila enfocada y respuesta táctil de resorte (`0.975f`).
  - Foco viajero (`ps4TravelFrame`) refinado a una barra lateral luminosa minimalista + contorno translúcido fino de 1 dp en lugar de un halo grueso.
  - Botón inferior (`QuickCenterButton`) transformado en píldora flotante centrada con animación de resorte al pulsar, conservando toque, deslizar arriba, pulsación larga para configurar y acciones de accesibilidad.
- **Índice A–Z y animaciones (`AlphabetRail.kt`, `NiagaraAlphabetEdge.kt`)**:
  - El carril A–Z descansa en opacidad reducida (`0.48f`) y oculta el marco de selección mientras el usuario está en Favoritas, revelándose suavemente al tocar, deslizar o entrar al Catálogo.
  - El indicador emergente del borde opuesto (`NiagaraAlphabetEdge`) adopta cápsula circular con aparición por resorte.
- **Adaptación a Motorola Edge 50 Ultra (`RefreshRatePolicy.kt`)**:
  - En API 30+, la sugerencia de refresco durante interacción solicita ahora la tasa máxima soportada por el panel en la resolución actual (p. ej. 144 Hz en la pantalla pOLED LTPO del Motorola Edge 50 Ultra, con respaldo mínimo de 120 Hz) en lugar de quedar fijada en 120 Hz, y libera el hint tras 1.5 s en reposo para conservar batería.
- **Conservación**: se mantienen lista vertical, apertura con un toque, búsqueda, A–Z en ambos bordes, iconos Normales, reemplazos personales, favoritas, widgets y datos de usuario.

## Validación y límites

- `git diff --check` pasó sin incidencias de formato.
- Revisión manual de código fuente y sitios de llamada (`AlphabetRail`, `AppSections`, `QuickCenterButton`, `ThemeLivePreview`, `AlphabetSettingsDialog`) completada sin desajustes de firma ni símbolos faltantes.
- **Compilación y lint bloqueados en este entorno cloud**: al ejecutar `bash ./gradlew assembleBeta lintBeta --no-daemon`, Maven Central respondió `HTTP/2 429` al resolver `com.google.devtools.ksp:2.3.10`, y el SDK local del contenedor (`/opt/android-sdk/platforms`) llega hasta API 36 mientras el proyecto declara `compileSdk = 37`. No se modificó `build.gradle.kts` ni se degradaron versiones para forzar la compilación.
- No se añadieron ni ejecutaron suites automáticas.
- Sin APK compilado, sin hash, sin instalación en Motorola ni revisión visual/física en dispositivo todavía.

## Pendientes

- Compilar y ejecutar lint en el equipo principal (`assembleBeta lintBeta -PauraSideBySide=true '-PauraSideBySideSuffix=.local119' --no-daemon` o la variante paralela elegida) para verificar 0 errores y generar APK/hash reales.
- Revisión visual y táctil en el Motorola Edge 50 Ultra (Inicio minimalista, búsqueda bajo demanda, transición Favoritas↔Catálogo, foco PS4, píldora flotante y A–Z).
- Siguiente iteración planeada: pulido visual y de animaciones del resto de temas (Nothing, Razr y demás familias).
