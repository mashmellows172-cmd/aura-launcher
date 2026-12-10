# Aura Launcher

Beta119 candidata preparada el 9 de diciembre de 2026 (`0.85.0-beta119`, código 119). Lavado de cara minimalista estilo Niagara con esencia PS4: Inicio sin buscador fijo ni barra «Favoritas / Todas las apps», búsqueda animada bajo demanda, transición Favoritas↔Catálogo, cabecera PS4 sin caja con reloj tipográfico ligero, paletas PS4 Minimal (Midnight, Clásico, Vita), filas/placas más limpias, foco lateral luminoso fino, píldora flotante inferior con resorte y carril A–Z discreto en reposo. `git diff --check` y revisión de fuente correctos; compilación y lint locales pendientes (en cloud Maven Central devolvió `HTTP 429` para KSP `2.3.10` y el contenedor no incluye API 37). [BETA119](docs/BETA119.md).

Beta118 instalada el 4 de diciembre de 2026 como `dev.senda.launcher.local118`, sin quitar beta114 ni beta97 del usuario secundario. 0.84.0-beta118, código 118. Optimiza caché del fondo, pulso musical, catálogo/búsqueda y compacta “Continuar” en Midnight; migra el PS4 clásico en preferencias y snapshot activo del editor, preservando paletas distintas. `assembleBeta lintBeta -PauraSideBySide=true '-PauraSideBySideSuffix=.local118' --no-daemon`: `BUILD SUCCESSFUL` en 3m06s; lint 0 errores, 67 advertencias y 4 hints. APK 16,123,221 bytes, hash instalado coincide: `05043F5E5144392387475B368BE2377DFB4848615AAC1AA20034A67B3040C224`. Paleta PS5 vista en captura de la compilación previa; la captura de esta actualización salió negra pese a que Android confirmó `MainActivity` visible. Commit `bf7df3b` publicado en `main`; esta actualización visual queda pendiente de publicar. Rendimiento comparativo pendiente.

Beta117 candidata integrada localmente el 3 de diciembre de 2026. 0.83.0-beta117, código 117. Catálogo PS4 con filtros Android, actividad local y metadatos; recupera reactividad musical, arte dinámico y gestos de beta99. Variante paralela `dev.senda.launcher.local` conserva beta114. `clean assembleBeta lintBeta -PauraSideBySide=true` correcto en 3m44s: 0 errores, 64 advertencias y 4 avisos. Firma/hash verificados. No instalada; validación física pendiente. Rama única `main`; publicación GitHub requiere iniciar sesión de Git en este equipo. [BETA117](docs/BETA117.md).

Beta116 candidata publicada el 1 de diciembre de 2026. 0.82.0-beta116, código 116. Inicio dedicado a favoritas, altura ajustable, A–Z por ambos bordes, desplegables por app y botón inferior configurable. Integra materiales Sony beta115 y coreografía por familia. Compilación y lint correctos con 0 errores, 62 advertencias y 4 avisos. Entrega solicitada solo en GitHub. Revisión física pendiente. [Ficha](docs/BETA116.md).

Beta115 candidata compilada el 23 de noviembre de 2026. 0.81.0-beta115, código 115. HUD PS4 con reflejo contenido, tres planos de ondas retenidas, cristal de Centro rápido y foco compartido entre lista y panel. Conserva lista vertical, búsqueda, A–Z, widgets y preferencias. APK y lint XML sin incidencias generados; instalación pendiente de reconectar el Motorola. [Ficha](docs/BETA115.md).

Beta113 candidata el 21 de noviembre de 2026. 0.79.0-beta113, código 113. El Centro rápido prioriza temporalmente reproducción, alarma próxima o agenda sin sobrescribir el orden personal, y muestra una escena diaria sólo cuando aporta información. Accesos conserva Linterna, Calculadora y Gemini; el reproductor muestra sólo capacidades públicas reales de MediaSession. Compilación/lint correctos (`BUILD SUCCESSFUL`, 3m47s; lint XML sin incidencias). Sin instalación ni revisión física en esta entrega. [Ficha](docs/BETA113.md).

Beta112 instalada el 21 de noviembre de 2026. 0.78.0-beta112, código 112. Centro rápido reducido a una fila contextual: tocar selecciona; deslizar arriba revela sólo Música, Temporizadores, Alarma, Agenda, Nota o Accesos; deslizar abajo contrae. Herramientas bajo Accesos y YouTube con búsqueda −10/+10 cuando la sesión la permite. Compilación/lint: 0 errores, 59 advertencias y 4 avisos. Actualización sin desinstalar, firma, versión, hash y Aura como Inicio verificados; revisión táctil pendiente. [Ficha](docs/BETA112.md).

Beta111 candidata el 21 de noviembre de 2026. 0.77.0-beta111, código 111. El reproductor del Centro rápido pasa a ser un hub único y compacto: carátula, estado, progreso y control principal en una sola superficie; deslizar arriba expone transporte, búsqueda temporal si la sesión la permite, ficha y apertura de la fuente. La carátula reacciona al progreso real y se detiene al pausar. El vídeo se abre explícitamente en su app fuente, sin embeber un reproductor ajeno. Compilación/lint: 0 errores, 59 advertencias y 4 avisos. Instalación y revisión física pendientes porque ADB local no logró iniciar. [Ficha](docs/BETA111.md).

Beta110 instalada el 21 de noviembre de 2026. 0.76.0-beta110, código 110. Reproductor dentro del Centro rápido; sin miniatura multimedia en Inicio. Accesos temáticos a linterna, calculadora y Gemini. Seis perfiles PS4 incorporan movimientos de fila distintos; vista previa y avisos de supresión alineados. Compilación/lint: 0 errores, 59 advertencias, 4 avisos. Firma, versión, hash instalado e Inicio verificados. Calculadora/Gemini abiertos desde el panel; CAMERA permanece denegado. Comparación física entre perfiles pendiente. [Ficha](docs/BETA110.md).

Beta109 instalada el 21 de noviembre de 2026. 0.75.0-beta109, código 109. Centro rápido con arrastre directo, anclas por distancia/velocidad y expansión compartida de portada/controles. Portada única entre miniatura y reproductor. Compilación/lint: 0 errores, 58 advertencias, 4 avisos. Actualizada sobre beta108; firma, versión, hash instalado e Inicio verificados. Ampliación/contracción y portada real YouTube comprobadas en Motorola; acceso multimedia activado con autorización específica. Se probó apertura desde miniatura. Restauración de la elección temporal Miniatura: Oculta pendiente de volver a Aura. [Ficha](docs/BETA109.md).

Beta108 instalada el 21 de noviembre de 2026. 0.74.0-beta108, código 108. Corrige las variantes Sony: PS5 con foco blanco y paneles compactos; Vita con azul LiveArea, bandas de cristal y tipografía ligera. Extiende Centro rápido, multimedia, miniatura y acciones a las siete familias con sus materiales, fuentes e iconografía funcional. Conserva preferencias y recursos personales. Compilación y lint correctos: 0 errores, 58 advertencias, 4 avisos. Actualizada sobre beta107 por ADB, sin desinstalar: firma, versión, hash instalado e Inicio verificados. Comparación visual pendiente. [Ficha](docs/BETA108.md).

Beta107 entregada; registro actualizado el 20 de noviembre de 2026. 0.73.0-beta107, código 107. Tres identidades PlayStation: Clásica PS4/XMB, Next-Gen PS5 y Portátil Vita/Play; fondos originales, fuentes y superficies coordinadas. Compilación/lint del 19 de noviembre: 0 errores, 58 advertencias y 4 avisos. Android confirmó actualización con Success tras verificar firma y hash transferido; consulta posterior de versión/hash instalado y revisión visual pendientes por desconexión ADB. [Ficha](docs/BETA107.md).

Beta106 instalada el 18 de noviembre de 2026 mediante reinstalación autorizada por cambio de firma. 0.72.0-beta106, código 106. Versión/hash y Aura como Inicio verificados. Restauración contrastada por reexportación, 111 ajustes, 9 favoritas y 5 imágenes idénticos al respaldo. Firma vigente 729385fc… con copia privada. Biblioteca retro guardada, importación y reconexión de widgets/permisos pendientes. [Ficha](docs/BETA106.md).

Beta105 candidata del 18 de noviembre de 2026. 0.71.0-beta105, código 105. Cristal localizado del Centro rápido, buscador expansivo, tarjeta multimedia panorámica y reloj/clima únicos durante el plegado. Compilación y lint correctos con 0 errores. Instalación bloqueada por firma incompatible con beta104; clave compatible pendiente. Revisión visual y de fluidez pendiente. [Ficha](docs/BETA105.md).

Beta104 instalada en el Motorola el 17 de noviembre de 2026. 0.70.0-beta104, código 104. PS4 ofrece diez animaciones de lista y un plegado gradual de reloj y clima. Compilación y lint correctos con 0 errores. Firma, versión y hash instalado verificados. Plegado y reapertura comprobados en PS4. Una muestra obtuvo P95 de 15 ms. Revisión de los cinco perfiles pendiente. [Ficha](docs/BETA104.md).

Beta103 instalada en el Motorola el 17 de noviembre de 2026. 0.69.1-beta103, código 103. La cabecera PS4 cambia de tamaño con la lista en reposo. El Centro rápido decide sus prioridades al abrir. Compilación y lint correctos con 0 errores. Versión y hash instalado verificados. Muestras de deslizamiento registradas: P95 de 19 y 20 ms frente a 17 ms en beta102. El orden contextual con sesiones reales sigue pendiente de comprobación. [Ficha](docs/BETA103.md).

Beta102 instalada en el Motorola el 17 de noviembre de 2026. 0.69.0-beta102, código 102. Cabecera PS4 que se recoge al deslizar, Centro rápido dedicado a acciones del momento y ondas reactivas al tocar. Compilación y lint correctos con 0 errores. Firma, versión y hash instalados verificados. Cabecera y separación de menús comprobadas en el teléfono. Medición de ondas pendiente. [Ficha](docs/BETA102.md).

Beta101 instalada sobre Aura Launcher beta100 por ADB inalámbrico el 17 de noviembre de 2026. 0.68.3-beta101, código 101. Una sola variante beta de Aura Launcher y controles multimedia en el menú, sin fila de reproducción en Inicio ni en su vista previa. Compilación y lint correctos con 0 errores. Versión y hash instalados verificados. El 17 de noviembre se verificó beta101 como única copia de Aura instalada e Inicio predeterminado del perfil principal del Motorola. [Ficha](docs/BETA101.md).

Beta100 instalada el 17 de noviembre de 2026 por ADB inalámbrico sobre Aura Launcher (`dev.senda.launcher.debug`). Versión 0.68.2-beta100, código 100 y SHA-256 instalado verificados. Aura Launcher Local beta97 continúa como Inicio predeterminado. [Ficha](docs/BETA100.md).

Beta100 Local candidata del 17 de noviembre de 2026. 0.68.2-beta100, código 100. Integra las entregas publicadas de Antigravity con la corrección multimedia de beta99, el acabado de pulsación PS4 y cinco sonidos originales sintetizados. Compilación y lint correctos con 0 errores, 56 advertencias y 3 avisos. Revisión física pendiente. [Ficha](docs/BETA100.md).

Beta99 Local candidata del 16 de noviembre de 2026. 0.68.1-beta99, código 99. Corrige la carátula de la ficha PS4 que en beta97 cubría la barra y el contador. Base beta98. Compilación y lint correctos en 9 min 15 s con 0 errores, 56 advertencias y 3 avisos. Instalación pendiente por firma incompatible con beta97. [Ficha](docs/BETA99.md).

Beta97 Local instalada el 14 de noviembre de 2026. 0.67.0-beta97, código 97. Inercia elástica, Foco al aterrizar y Pulso de puntos para las listas de Inicio y búsqueda. Vista previa e intensidad ajustable. Compilación, lint y verificación de firma, versión y hash correctos. Prueba táctil de los efectos pendiente. [Ficha](docs/BETA97.md).

Beta96 Local instalada el 14 de noviembre de 2026. 0.66.1-beta96, código 96. Menos trabajo por fotograma en desplazamiento, acentos y reproductor PS4. Compilación y lint correctos. Firma, versión y hash instalados verificados. Comparación de fluidez pendiente. [Ficha](docs/BETA96.md).

Beta95 Local instalada el 14 de noviembre de 2026. 0.66.0-beta95, código 95. Centro rápido con fila fija y plegable y estudio de temas con vista previa interactiva. Compilación y lint correctos. Firma, versión y hash instalados verificados. Revisión interactiva pendiente. [Ficha](docs/BETA95.md).

Beta94 Local instalada el 14 de noviembre de 2026. 0.65.2-beta94, código 94. Halo elíptico en la cabecera PS4 y luz que sigue las curvas superiores del Centro rápido. Compilación y lint correctos. Firma, versión y hash instalados verificados. Revisión visual pendiente. [Ficha](docs/BETA94.md).

Beta93 Local instalada el 14 de noviembre de 2026. 0.65.1-beta93, código 93. Se retiró Actividades de Inicio y Compartir. El acento de selección PS4 conecta cabecera, marco, botón y Centro rápido. El panel añade controles visibles de expansión y aprovecha mejor las pantallas bajas. Compilación y lint correctos. Firma, versión y hash instalados verificados. Revisión visual pendiente. [Ficha](docs/BETA93.md).

Beta92 Local instalada el 14 de noviembre de 2026. 0.65.0-beta92, código 92. Ficha Vita, tarjetas de actividad PS5 y cabecera PS4 reactiva. Salto A–Z con llegada visual, confirmación de saltos multimedia, reordenamiento con deshacer y cierre de ficha por gesto. Compilación y lint correctos. Actualización ADB sobre beta91 con firma, versión y hash verificados. Revisión interactiva pendiente. [Ficha](docs/BETA92.md).

Beta91 Local instalada el 14 de noviembre de 2026. 0.64.0-beta91, código 91. El Centro rápido PS4 incorpora temporizadores simultáneos y una miniatura opcional de reproductor, temporizadores o nota fijada. Compilación y lint correctos. Actualización ADB sobre beta90 con firma, versión y hash verificados. Interacción y avisos con pantalla apagada pendientes de prueba. [Ficha](docs/BETA91.md).

Beta90 Local compilada el 13 de noviembre de 2026. 0.63.0-beta90, código 90. Gestos para ampliar, contraer y cerrar Centro rápido, y saltos de −10/+30 s en sesiones compatibles. Compilación y lint correctos. Instalada por ADB inalámbrico sobre beta89, con firma, versión y hash verificados. Pruebas de gestos pendientes. [Ficha](docs/BETA90.md).

Beta89 Local instalada el 13 de noviembre de 2026. 0.62.0-beta89, código 89. Transición desde Inicio, tarjetas y accesos ordenables, estados vacíos útiles, progreso multimedia confirmado y acento PS4 compartido. Compilación y lint correctos. Firma, versión y hash verificados. Interacción pendiente de revisión. [Ficha](docs/BETA89.md).

Beta88 Local instalada el 13 de noviembre de 2026. 0.61.0-beta88, código 88. Accesos configurables, tarjeta multimedia expandible y selección A–Z integrada con el material del Centro rápido. Compilación y lint correctos. Firma, versión y hash verificados. Pruebas de interacción pendientes. [Ficha](docs/BETA88.md).

Beta87 Local instalada el 13 de noviembre de 2026. 0.60.3-beta87, código 87. El Centro rápido consulta la próxima alarma al abrir y funciona aunque su tarjeta de Inicio esté oculta. Compilación y lint correctos. Firma, versión y hash verificados. Prueba de la tarjeta pendiente. [Ficha](docs/BETA87.md).

Beta86 Local instalada el 13 de noviembre de 2026. 0.60.2-beta86, código 86. Centro rápido, buscador y cabecera PS4 comparten un acabado azul. El cierre permanece visible al desplazar las tarjetas. Compilación y lint correctos. Firma, versión y hash verificados. Revisión visual pendiente. [Ficha](docs/BETA86.md).

Beta85 Local compilada el 13 de noviembre de 2026. 0.60.1-beta85, código 85. Tarjeta multimedia del Centro rápido con carátula adaptable, progreso celeste y controles circulares. Compilación y lint correctos. Instalada por ADB inalámbrico sobre beta83, con firma, versión y hash verificados. Revisión visual pendiente. [Ficha](docs/BETA85.md).

Beta84 Local compilada el 13 de noviembre de 2026. 0.60.0-beta84, código 84. Centro rápido PS4 con acceso inferior y tarjetas de música, alarma y agenda. Compilación y lint correctos. Instalación pendiente por desconexión de ADB. [Ficha](docs/BETA84.md).

Beta83 Local instalada el 13 de noviembre de 2026. 0.59.1-beta83, código 83. El buscador conserva el cursor y la composición del teclado en un estado local. Compilación y lint correctos. Firma, versión y hash instalado verificados. Prueba con teclado real pendiente. [Ficha](docs/BETA83.md).

Beta82 Local compilada el 13 de noviembre de 2026. 0.59.0-beta82, código 82. Reloj y clima coordinados, buscador con apertura de luz y reproductor con carátula, minimización táctil y progreso confirmado. Compilación y lint correctos. Instalada por ADB inalámbrico el 13 de noviembre de 2026, con firma, versión y hash verificados. [Ficha](docs/BETA82.md).

Beta81 Local compilada el 13 de noviembre de 2026. 0.58.0-beta81, código 81. Pronóstico táctil, lente de búsqueda, destello A–Z, carátula animada y revelado de tema. Compilación y lint correctos. Instalación pendiente por desconexión de ADB. [Ficha](docs/BETA81.md).

Beta80 Local instalada el 13 de noviembre de 2026. 0.57.0-beta80, código 80. Clima PS4 con cinta de luz sincronizada, recorrido por la cabecera, escena de pronóstico y vista previa repetible de hasta 12 segundos. Compilación y lint correctos. Versión y hash instalados verificados. Revisión visual pendiente. [Ficha](docs/BETA80.md).

Beta79 Local instalada el 13 de noviembre de 2026. 0.56.0-beta79, código 79. Transiciones PS4 configurables con vista previa para menú rápido, ficha de app, multimedia y clima. Compilación y lint correctos con 0 errores. Firma, versión y hash instalado verificados. Revisión visual pendiente. [Ficha](docs/BETA79.md).

Beta78 Local instalada el 13 de noviembre de 2026. 0.55.0-beta78, código 78. PS4 con placas azules, dos ondas reactivas, cabecera compacta y cápsula A–Z. Compilación y lint correctos con 0 errores. Firma, versión y hash instalado verificados. Revisión visual pendiente. [Ficha](docs/BETA78.md).

Beta77 Local instalada el 13 de noviembre de 2026. 0.54.1-beta77, código 77. Marco PS4 alineado con la baldosa durante el scroll en Inicio y búsqueda. Compilación y lint correctos, 0 errores. Firma, versión y hash instalado verificados. Prueba visual de scroll rápido pendiente. [Ficha](docs/BETA77.md).

Beta76 Local instalada, 12 de noviembre de 2026. 0.54.0-beta76/código 76. Mensaje PS4 junto al logo de Aura, sin línea extra bajo reloj/clima; 18 frases propias y rotación cada cinco minutos usando el reloj existente. Compilación/lint correctos (3m6s, 0 errores, 40 advertencias, 3 avisos); install -r, firma, versión y hash verificados. Revisión visual pendiente. [Ficha](docs/BETA76.md).

Beta75 Local instalada, 12 de noviembre de 2026. 0.53.0-beta75, código 75. Marco PS4 móvil durante scroll con destello al asentarse; ficha desde el icono por pulsación larga con acciones de favoritas e iconos. Un toque conserva la apertura. Compilación/lint correctos (3m31s; 0 errores, 40 advertencias y 3 avisos). Install -r con firma y hash verificados; original beta72 intacta. Validación visual pendiente. [Ficha](docs/BETA75.md).

Beta74 candidata, 12 de noviembre de 2026. 0.52.0-beta74, código 74. Unifica el mini reproductor y «Multimedia solo en el menú» con la ficha PS4, progreso y calidad adaptativa de beta73. Compilación y lint correctos, 0 errores, 38 advertencias y 3 avisos. No instalada por firma local distinta de la del Motorola. [Ficha y registro](docs/BETA74.md).

Beta73 candidata, 11 de noviembre de 2026. 0.51.0-beta73, código 73. Ficha PS4 multimedia con carátula desde su origen, progreso de sesión y búsqueda soportada; calidad decorativa adaptativa por ventanas de métricas, sin limitar FPS ni modificar gestos. Compilación/lint finales correctos (0 errores, 57 s); versión y firma del APK verificadas. No instalada ni validada con una sesión real. Ver docs/BETA73.md.

Beta72 instalada por ADB inalámbrico el 11 de noviembre de 2026. 0.50.0-beta72, código 72. Materiales PS4 coherentes, ambiente multimedia desde carátula local, 21 glifos de sistema y respuesta propia por tema. Compilación/lint correctos (0 errores); revisión independiente de fuente sin hallazgos concretos. Actualización install -r sobre beta71 con firma compatible; versión y hash instalado verificados. Revisión visual, reproducción real y métricas pendientes. Ver docs/BETA72.md.

Revisión beta71, 11 de noviembre de 2026: tres trazas Reactivas válidas (2149 cuadros; 9 Late Present, 0.419 %). Intervalo habitual de presentación 8.35 ms en la primera muestra. Estático no confirmado: muestras descartadas. Selector e intensidad finales verificados en Reactivo/50 %. Comparación y latencia pendientes; Ambiental aplazado. Ver docs/BETA71.md.

Beta71 instalada por ADB inalámbrico el 11 de noviembre de 2026. 0.49.0-beta71, código 71. Fondo PS4 reactivo al arrastre, foco, pulsación, búsqueda y paneles; Estático/Reactivo e intensidad persistentes. Coordinador finito y geometría retenida. Compilación/lint correctos (0 errores); firma, versión y hash instalado verificados. Comparación física pendiente; no se declara resuelto el lag. Ambiental aplazado. Ver docs/BETA71.md.

Beta70 instalada y revisada en el Motorola el 11 de noviembre de 2026. 0.48.1-beta70, código 70. Reproductor PS4 adaptable al ancho real, con controles compactos y sin nombres partidos. Compilación/lint con 0 errores, firma, versión y hash instalado verificados. Clima y tamaños de beta69 comprobados y ajustes temporales restaurados. Ver docs/BETA70.md y docs/BETA69.md.

Beta69 instalada por ADB inalámbrico el 11 de noviembre de 2026. 0.48.0-beta69, código 69. Panel meteorológico con Open-Meteo autorizado, iluminación horaria PS4, tamaños de Inicio y reproductor renovado. APK compilado, firma, versión y hash instalado verificados. Compilación y lint finales correctos con 0 errores. Panel meteorológico y tamaños comprobados; la revisión multimedia motivó beta70. Ver docs/BETA69.md.

Beta68 instalada por ADB inalámbrico el 11 de noviembre de 2026. 0.47.0-beta68, código 68. Cabecera PS4 integrada, superficies con luz de interacción, controles plateados y transición de fichas afinada. Propuestas locales de Ollama revisadas y corregidas. Compilación y lint correctos, versión y hash instalado verificados. Cabecera y apertura/cierre de ficha comprobados. Muestra de arrastre registrada con discrepancia entre contadores de Android; evaluación de cadencia pendiente. Ver docs/BETA68.md.

Beta67 instalada por ADB inalámbrico el 10 de noviembre de 2026. 0.46.0-beta67, código 67. Pack PS4 de 15 iconos de clima con transiciones. Corregido el filtro de actividades de Inicio. En el Motorola se verificaron el sol plateado y los resultados de McDonald’s y Mercado Libre. Quedan por revisar las demás animaciones y su fluidez. Ver docs/BETA67.md.

Beta66 instalada por ADB inalámbrico el 10 de noviembre de 2026. 0.45.0-beta66, código 66. Ocho iconos meteorológicos PS4 de acabado plateado con animación por evento y muestra interactiva. Compilación y lint correctos. Versión y hash instalado verificados. Revisión visual en el Motorola pendiente. Ver docs/BETA66.md.

Beta65 instalada el 10 de noviembre de 2026. 0.44.1-beta65, código 65. Entrada Cinta PS4 con apertura más amplia, reloj escalonado y barrido visible. Compilación, lint, firma y hash instalado verificados. Confirmación tras desbloqueo pendiente. Ver docs/BETA65.md.

Beta64 instalada por ADB inalámbrico el 10 de noviembre de 2026. 0.44.0-beta64, código 64. Marco viajero, entrada PS4, fichas desde su placa, salida del menú rápido y señales de confirmación. Compilación y lint correctos con 0 errores. Versión y hash instalado verificados. Prueba visual de transiciones pendiente. Ver docs/BETA64.md.

Beta63 instalada el 9 de noviembre de 2026. 0.43.0-beta63, código 63. Selector y muestra de intensidad del reloj, más escenas PS4 de clima por evento. Compilación y lint correctos, 0 errores. Versión, firma y hash instalado verificados. Ver docs/BETA63.md.

Beta62 instalada el 9 de noviembre de 2026. 0.42.0-beta62, código 62. Reloj y clima PS4 ampliados con barridos breves. Compilación y lint correctos con 0 errores. Firma, versión y hash instalado comprobados. Revisión visual en el Motorola y comparación breve documentadas en docs/BETA62.md.

Beta61 instalada,4nov2026,0.41.0/code61: favoritas por arrastre con Guardar/Cancelar, paletas PS4 Azul clásico/Medianoche/Blanco y borrador de sonidos con muestra. Build/lint2m18s,0 errores/35 advertencias/3 avisos; firma/versión/hash e instalación verificados. Revisión física de gestos/paletas pendiente. Ver docs/BETA61.md.

Beta61 candidata,4nov2026,0.41.0/code61: favoritas por arrastre con borrador/Guardar/Cancelar, paletas PS4 completas y sonidos previsualizables. Compilación/lint en curso; no instalada. Última entrega física beta60. Ver docs/BETA61.md.

Beta60 instalada el4 de noviembre de2026:0.40.0-beta60/code60. Build/lint2m37s,0 errores/35 advertencias/3 avisos; firma compatible, actualización ADB y versión/hash posterior verificados. Sin revisión visual ni mejora de fluidez acreditada. Ver docs/BETA60.md.

Beta60 checkpoint de desarrollo,4nov2026,0.40.0/code60: Continuar PS4, avatar con Quick Menu, reproductor con carátula/controles y editor con acentos/intensidad/placas. Compilación/lint en curso; NO instalada. Ver docs/BETA60.md. Última instalada beta58; lag permanece abierto.

Beta59 candidata,4nov2026,0.39.1/code59: ajustes de caché, tiempos PS4 y centro de estado; aliases concretos de iconos. Build/lint2m37s,0 errores/35 advertencias/3 avisos. Firma compatible verificada; NO instalada por ADB offline. Lag y alcance completo pendientes. Ver docs/BETA59.md.

Beta58 instalada el4 de noviembre de2026: 0.39.0-beta58/code58, fuente4aa155f recompilada en este equipo con firma compatible2eb417c5…; actualización ADB sin desinstalar. Build/lint3m1s,0 errores/35 advertencias/3 avisos; versión/hash del teléfono verificados. Fluidez y revisión visual pendientes. Ver docs/BETA58.md y docs/MASTER.md.

Beta58 candidata,0.39.0/code58: glow móvil, Seda, reloj y multimedia temático; recuperación parcial de iconos de sistema. Ver docs/BETA58.md. No instalada por firma incompatible; última entrega física documentada beta55.

Beta57 candidata,0.38.0/code57: cinco refinamientos PS4 aprobados; ver docs/BETA57.md. Última entrega física documentada:beta55. Instalación bloqueada por firma mientras no se recupere la clave compatible.

Beta56 candidata,0.37.0/code56: refresco por interacción con liberación en reposo. No instalada; validación en docs/BETA56.md. Última instalación documentada:beta55.

Beta55 (0.36.4/code55), 3nov2026: foco visual PS4 solo al terminar el swipe. Compilación/lint correctos e instalación/hash verificados. Dos muestras no confirman mejora; fluidez sigue pendiente. Ver docs/BETA55.md y docs/MASTER.md.

Beta54 estática (0.36.3/code54),3nov2026: reloj del fondo PS4 detenido para comparación solicitada, demás efectos conservados. Build/lint0 errores; instalación, versión/hash verificados. Comparación completada: resultado mixto, sin solución demostrada. Ver docs/BETA54.md y docs/MASTER.md.

Beta53 (0.36.2/code53),3nov2026: fondo PS4 retenido, animado mediante capa gráfica para evitar reconstruir curvas cada frame. Compilación/lint0 errores; instalada y versión/hash comprobados. Comparación física y paridad de fluidez pendientes. Matriz de temas en docs/THEME-FIDELITY.md; registro en docs/MASTER.md.

Beta52 (0.36.1/code52),3nov2026: pulido fiel PS4, títulos estables, foco/fondo con menos pasadas y menú240ms. Compilación/lint correctos,0 errores/35 advertencias/3 avisos; instalada por ADB, versión/hash verificados. Revisión visual final y comparación pendientes por desconexión. Registro maestro: [docs/MASTER.md](docs/MASTER.md).

Instalada **0.36.0-beta51/code51**,3 de noviembre de2026: centro de estado, movimiento adaptativo y transiciones accesibles. Compilación/lint y firma compatibles verificados. **Instalada por ADB; versión y hash del teléfono verificados.** Rama codex/beta51-adaptive-status. [Evidencia y pendientes](docs/BETA51.md).

Última entrega instalada **0.35.1-beta50/code50**,2 de noviembre de2026. Migración autorizada, respaldo/restauración contrastados, corrección de Gboard y respaldo de desbloqueo/modo ligero. Fuente vigente codex/beta50-migration. [Evidencia y límites](docs/BETA50.md).

Beta49 (0.35.0/code49),29oct2026: diagnóstico opt-in60s de frames y modo ligero reversible. Compilación/lint correctos, instalada con firma/versión/hash verificados. Revisión física pendiente; ver docs/BETA49.md.

Beta48 (0.34.0/code48),29oct2026: foco PS4 compartido con luz/sonido, fondo con capa de dibujo independiente, comparación Original/Mi edición y reproductor con luz y carátula estable. Compilación/lint correctos, instalada con firma/versión/hash verificados. Comparación física pendiente; ver docs/BETA48.md.

Beta47 (0.33.2/code47),29oct2026: volumen relativo hasta300%, niveles previos conservados y foco PS4 con menos trabajo repetido. Compilación/lint correctos e instalada con firma/versión/hash verificados. Comparación física posterior pendiente: NotificationShade cubre Aura. Ver docs/BETA47.md.

Beta46 instalada29oct2026: familia PS4 con cinco señales originales, entradas de menor amplitud y menor sobre dibujo de fondo. Compilación/lint correctos; versión/firma/hash posterior verificados. Diagnóstico físico breve mejora pero conserva jank significativo; no afirmar fluidez completa. Ver docs/BETA46.md.


Beta45 candidata (0.33.0/code45),29oct2026: seis entradas tras desbloqueo, selector/preview/intensidad y multimedia adaptativo de beta44. Compilación/lint final3m14s,0 errores/31 advertencias/3 avisos; revisión fuente completada. APK firmado/hash en docs/BETA45.md. NO instalada por firma incompatible; sin métricas físicas ni promoción a main. Preferencias unlock aún fuera del respaldo JSON.


Launcher Android personal, implementado desde cero con APIs públicas. No está afiliado a Niagara.

## Compilar

Requiere Android Studio, JDK 17 y Android SDK Platform 37 / Build Tools.

```powershell
.\gradlew.bat assembleDebug
```

En este notebook, sigue [la configuración local verificada](docs/LOCAL-DEVELOPMENT.md) y ejecuta `./gradlew.bat assembleBeta lintBeta`. Los scripts antiguos pueden incluir pruebas o usar otra clave del entorno; no ejecutarlos por defecto. Evita desinstalar Aura para actualizar: usa `adb install -r` solo tras comparar firma y versión con la app instalada.

Última beta instalada y verificada: **0.36.0-beta51**,3 de noviembre. [Entrega y límites](docs/BETA51.md). Los APK y claves de firma quedan fuera del repositorio.

Candidato local **0.31.0-beta42**: encabezado compacto PS4, Quick Menu y ficha con shortcuts. Compilación/lint correctos. **No instalado**: el teléfono contiene beta43 con otra firma; recuperar su código y clave antes de integrar. [Estado beta42](docs/BETA42.md).

[Historial completo por actualización](CHANGELOG.md) · [Trabajar desde otro equipo](docs/DEVELOPMENT.md) · [Estado para continuar](docs/CONTINUITY.md).

## Beta41 · fondo vivo PS4

Cintas luminosas con movimiento orgánico, parallax ligado a la lista y luz reactiva al foco. Animación detenida en segundo plano, ahorro y movimiento reducido. Compilación/lint e instalación verificadas; [evidencia y límites](docs/BETA41.md).

## Beta40 · PS4 vertical

Iconos nativos a color, placas cuadradas, Noto Sans Light, foco central animado y cintas azules. Compilación/lint, firma e instalación verificadas; revisión visual física acotada. [Entrega y límites](docs/BETA40.md). Sin equivalencia100% ni FPS medidos; rama de validación sin promover a main.

## Beta39

Favoritas sin estrellas repetidas, siete efectos de lista y siete despliegues por tema, fuentes refinadas y galería de fondos recuperada. Compilación/lint/firma e instalación verificados; revisión visual física y rendimiento pendientes. [Entrega y límites](docs/BETA39.md).

## Rama de validación beta38

Editor seguro con Undo/Redo y Room, revisión SIII y módulos de rendimiento. [Estado y límites](docs/BETA38.md). Rama `codex/phase1-theme-editor`; instalada, no fusionada a main. Medición física pendiente.

## Nuevo en beta34

- Corrección de fuentes en encabezado, tarjetas, audio y reloj Sense, implementada por OpenCode y revisada por Codex.
- [Prompts, resultados y validación de la delegación](docs/delegation/README.md).

## Nuevo en beta33

- 176 iconos PS4 derivados del inventario real, con placas azules y símbolos blancos/azul hielo.
- Tipografías propias de cada familia aplicadas en listas, buscador, menús y encabezados.
- [Muestra de iconos](artwork/ps4/app-icons/preview.png) y [muestra tipográfica/procedencia](artwork/theme-fonts/README.md).

## Nuevo en beta32

- PS4 vuelve a usar la navegación de Aura: lista vertical, favoritas, búsqueda y A–Z.
- Un toque abre cada app; gestos y widgets vuelven a la estructura común.
- Se retira la pantalla de consola de beta31 conservando tipografía, ondas y acabado azul.

## Nuevo en beta31

- Pantalla PS4 independiente: funciones, carrusel horizontal, Biblioteca con búsqueda y menú rápido lateral.
- Noto Sans, iconos de la guía Sony, selección ampliada y fondo azul-negro con ondas.
- [Procedencia y límites de fidelidad](artwork/ps4/README.md); los recursos oficiales disponibles no constituyen un kit HD.

## Nuevo en beta30

- Reconstrucción específica Galaxy SIII: 20 de176 apps con recursos preparados (9 iconos IA y11 equivalencias históricas por función);156 pendientes. El resto conserva su icono normal.
- Corrección del selector manual para usar el mismo recurso SIII de su vista previa.
- Tema PS4 introducido en beta29: fondo de ondas azules, favoritas horizontales y barra de funciones. La fidelidad de navegación continúa en desarrollo.

## Nuevo en beta28

- 176 apps del inventario real del Motorola, seis variantes por app:1.056 recursos, además del catálogo de32 funciones. Cobertura completa de esa captura; el acabado histórico individual continúa en revisión.
- SVG editables y WebP precalculado para evitar trazados pesados al desplazar la lista. [Muestra](artwork/installed-app-icons/preview.png).
- Galería por app y tamaño, selector A–Z accesible, superficies y fondos por tema, protección de lectura del wallpaper y comparación visual reversible. Respaldo11/importación1–11.
- Son reinterpretaciones derivadas de las identidades de las apps; no son1056 iconos oficiales históricos. Tus reemplazos y el modo Normales conservan prioridad.

## Nuevo en beta27

- 30 señales sonoras originales, configurables y desactivadas inicialmente; respetan silencio, No molestar y sonidos táctiles del sistema.
- Familia sonora automática o independiente, volumen y eventos; audio del índice opcional y limitado. Pool ligado a visibilidad de Inicio.
- Respaldo10/importación1–10. [Entrega intermedia y evidencia](docs/BETA27.md).

## Nuevo en beta26

- 192 variantes vectoriales originales:32 funciones por cada una de las seis familias de tema.
- Galería con tamaños32/42/60dp y fondo claro/oscuro. Selección manual por aplicación, además de asignación exacta para funciones del sistema.
- Los iconos normales, reemplazos personales, packs externos y colección retro conservan su prioridad. Sin permisos nuevos ni cambio del respaldo9.
- Maestros SVG y generador reproducible en [artwork/icon-families](artwork/icon-families/README.md).

## Nuevo en beta25

- Seis identidades históricas diferenciadas en reloj, tarjetas, clima y controles; muestra interactiva del tema en el editor.
- Widget automático de reproducción con sesiones y controles opcionales, carátula acotada y modo básico sin acceso especial.
- 108 mensajes por tema y franja horaria; animaciones decorativas ligadas al ciclo de vida y ajustes de accesibilidad.
- Respaldo9 compatible con formatos1–9. [Detalles y procedencia de recursos](docs/BETA25.md).

## Nuevo en beta23

- Barrido del símbolo meteorológico detrás de toda la franja reloj/clima, con seis acabados por tema. Controles de modo, duración e intensidad; movimiento reducido y ciclo de vida respetados.
- Tarjetas de alarma/agenda con jerarquía y estilo del tema. Texto grande puede aumentar su altura mínima.
- Editor con selectores y deshacer accesibles primero; vista previa opcional con los mismos componentes y regla de anchura que Inicio.
- Respaldo7/importación1–7, 30 pruebas JVM y comprobación de contraste de las paletas reales.

## Nuevo en beta22

- Editor visual de inicio con cuatro zonas, selección de bloques, deshacer, restablecimiento reversible y guardado explícito. Conserva el borrador y su historial al recrear la actividad.
- Ordenar bloques afecta solo a su zona. Los cambios de un deslizador se deshacen como un gesto.
- Aura Alloy: tema original inspirado en Motorola RAZR V3, con reloj LCD azul, metal grabado e iconos propios. Nothing sigue como principal.
- Importación de fondos con limpieza de archivos parciales y protección frente a cancelaciones. Las imágenes anteriores desaparecen al cambiar su origen.
- Fuentes distribuibles: `python tools/package-source.py --output beta/Aura-source.zip` desde un checkout Git. Excluye compilaciones, claves, evidencia privada y recursos personales.

## Nuevo en beta21

- Biblioteca retro local opcional: [preparar e importar recursos](docs/RETRO-LIBRARY.md). El APK y el código fuente no incluyen imágenes de fabricantes.
- Fondos seleccionables por tema e iconos importados con proporciones y transparencia conservadas.
- Caché de iconos acotada, recogida de estado ligada a visibilidad, tipos de fila y ciclo breve del clima. [Alcance de rendimiento](docs/perf-audit-2026-10-22-app.md).
- Desarrollo de beta20 incluido: avatar, clima desde el widget público de Prognoza y distribución configurable de alarma, agenda y widgets; regresiones pendientes identificadas en QA.

## Nuevo en beta19

- Elección explícita por tema: iconos Temáticos, Normales o Monocromáticos; Normales muestra los originales sin máscara ni recolor de Aura.
- Doble toque disponible en los huecos del inicio al acotar los accesos del reloj, fecha, clima y filas de aplicaciones.
- Cuatro temas retro renovados: Sense con reloj de láminas; TouchWiz con naturaleza/agua; LG con esmalte y cintas; Xperia con formas angulares y ondas.
- Ilustraciones originales para 17 categorías de aplicaciones y fallback al icono de cada app; formas personalizadas también en esos dibujos.

## Incluido desde beta18

- Tema principal Aura · Nothing: negro AMOLED uniforme, Geist/Geist Mono locales con licencia OFL, reloj original de puntos e iconos monocromáticos.
- Acabado naranja CMF opcional, controles neutros, contadores cápsula y letra A–Z de señal.
- Estilo de iconos automático, monocromático o a color por tema; vista previa y restablecimiento del estilo principal antes de aplicar.
- Respaldo formato 4 compatible al importar formatos 1–3. No modifica favoritos ni permisos al aplicar el tema.

## Incluido desde beta17

- Doble toque para bloquear desde el logo o el fondo libre, configurable y con acceso de accesibilidad voluntario.
- Motor visual nuevo: Profundidad, Pliegue 3D, Onda, Órbita y Deslizamiento; recuperación gradual y opción Sin efecto.
- Índice A–Z magnético/con resorte, indicador de letra ampliado y háptica opcional.
- Transiciones de diálogos coherentes, vista previa finita y ajustes independientes de lista, índice y menús.
- Respaldo formato 3, compatible al importar formatos 1 y 2.

## Incluido desde beta16

- Próxima alarma y agenda opcional de siete días, con accesos a sus aplicaciones.
- Editor de temas con vista previa, acentos, formas, paquete de iconos y fondo recordados por tema.
- Gestos configurables sobre el logo o el fondo libre; acceso a notificaciones opcional mediante accesibilidad.
- Orientación configurable, pulsación larga en el fondo y respaldo versión 2 compatible con versión 1.

## Incluido desde beta15

- Menú **Personalización y respaldo**: tamaño de texto e iconos, separación y alto contraste.
- Paquetes de iconos appfilter por tema, con prioridad de los PNG individuales y fallback a Android.
- Exportar/importar JSON local mediante el selector de archivos, imágenes embebidas y resumen antes de restaurar. Los widgets no se transfieren entre dispositivos.

## Funciones incluidas

- Catálogo de apps lanzables, búsqueda local sin distinguir acentos y apertura de apps. Los iconos se decodifican fuera del hilo de interfaz y se mantienen en una caché LRU acotada para reducir trabajo al desplazarse.
- Índice alfabético fijo a la derecha: toque directo o arrastre vertical para recorrer iniciales.
- Favoritos locales: añadir/quitar desde estrellas o pulsación larga, reordenar y quitar desde el editor.
- Organización local: ocultar una app desde su menú de pulsación larga y restaurarla desde **Apps ocultas**.
- Pieles persistentes: **Aura · Nothing** (principal, negro AMOLED, Geist e iconos monocromáticos), Aura Bloom (homenaje a HTC Sense), Aura Prism (homenaje a Samsung TouchWiz), Aura Flow (homenaje a LG), Aura Horizon (homenaje a Xperia) y Aura Alloy (homenaje al RAZR V3). Además conserva AMOLED puro, Oscuro, Claro y Seguir el sistema.
- Cada piel aplica un fondo abstracto original, color de acento, forma animada del soporte de iconos y su propio ritmo de transición. La distribución, el catálogo y la navegación permanecen iguales. Las referencias a fabricantes son homenajes; no se incluyen recursos ni marcas de ellos.
- Cabecera interactiva con accesos a alarmas, calendario y app de clima elegida por el usuario.
- Widgets Android reales: añadir desde el menú, autorizar con Android, configurar con su proveedor, cambiar altura, ordenar y quitar. Hasta cuatro, guardados localmente por ID. Escuchan actualizaciones mientras Aura está visible.
- Catálogo actualizado al instalar, desinstalar o activar/desactivar aplicaciones; favoritos y ocultas se conservan cuando un paquete deja de estar disponible temporalmente.
- Motor Aura Motion reescrito en beta17 con perfiles de profundidad, pliegue 3D, onda, órbita y deslizamiento; transformaciones ligadas a la velocidad, recuperación gradual, halo de búsqueda y controles de intensidad y movimiento reducido.
- Puedes asignar un fondo de tu galería a cada piel y elegir un PNG de icono para cada app desde su menú de pulsación larga. Los reemplazos se guardan por tema, localmente, y son reversibles.

Aura no necesita conexión, no recopila datos y no incluye analítica, publicidad ni pagos. Los temas, favoritos y apps ocultas se guardan localmente con DataStore.

## Verificación

Beta25: compilación optimizada, lint, revisión de código y firma. Consulta [QA beta25](docs/QA-beta25.md) para evidencia de instalación y límites. No se ejecutaron suites automáticas nuevas en esta entrega. Los resultados de betas anteriores son históricos.

Compila contra Android API 37. Beta14 cuenta con 11 pruebas unitarias y análisis estático. Los pasos y la evidencia de dispositivo están en `../replica/test-plan.md`; las herramientas Android de regresión están en `e2e/`. Beta17 reemplaza el motor de movimiento anterior. El experimento beta13 permanece fuera de esta entrega, en `work/paused-motion-beta13` del workspace.

## Licencia

MIT; consulta [LICENSE](LICENSE).




Muestra histórica de beta14 optimizada, después del reinicio y sin PiP: arranque COLD de 169 ms; 397 frames, 14 con retraso (3,5 %); PSS 304.157 KB; sin nuevos errores AndroidRuntime de Aura. La carga y el estado del teléfono difieren de la muestra debug: no es una comparación causal ni una garantía sostenida.

Muestra beta16: arranque frío 253 ms; 1/500 frames con retraso; sin nuevos errores AndroidRuntime de Aura durante ocho desplazamientos. Dispositivo con PiP activo; alcance y límites en [QA beta16](docs/QA-beta16.md).

Muestra beta17 con Pliegue 3D y bloqueo activo: 4/596 frames con retraso durante ocho desplazamientos; sin nuevos errores AndroidRuntime de Aura. Bloqueo real y desbloqueo con huella comprobados. Alcance: [QA beta17](docs/QA-beta17.md).

## Recursos tipográficos

El código Aura mantiene su licencia MIT. Geist y Geist Mono tienen licencia SIL OFL1.1; sus avisos completos se incluyen en `app/src/main/assets/licenses/`. No se redistribuyen tipografías propietarias de Nothing.

## Coordinación entre agentes

Leer [el centro de coordinación](docs/coordination/README.md), STATE.json y el contrato asignado. Contexto compartido en GitHub; una rama por tarea, entrega documentada y revisión antes de integrar. No asumir conexión activa por existir estos archivos.

Checkpoint actual: [beta44 en desarrollo](docs/BETA44.md), sin validación final ni instalación; no confundir con entrega.

Estado posterior: beta45 instalada con firma/hash/versión comprobados y respaldo de ajustes importado. Ver docs/BETA45.md para pendientes de widgets, permisos y biblioteca retro.
