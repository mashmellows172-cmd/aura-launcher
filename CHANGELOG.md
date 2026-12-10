# Historial de actualizaciones de Aura Launcher

Beta119 candidata preparada el 9 de diciembre de 2026. 0.85.0-beta119, código 119. Lavado de cara minimalista estilo Niagara integrado con la esencia PS4: oculta el buscador fijo y la barra «Favoritas / Todas las apps» en Inicio, añade búsqueda animada bajo demanda, transición fluida Favoritas↔Catálogo, enlace sutil «Todas las apps →», cabecera PS4 sin caja con reloj ligero, paletas PS4 Minimal (Midnight, Clásico, Vita), filas/placas más limpias, foco luminoso fino, píldora flotante inferior con resorte, carril A–Z discreto en reposo y refresco pico dinámico (hasta 144 Hz en Motorola Edge 50 Ultra) durante interacción. Conserva lista vertical, apertura con un toque, A–Z en ambos bordes, iconos Normales, reemplazos, favoritas y widgets. `git diff --check` y revisión de fuente correctos; compilación/lint bloqueados en este entorno cloud por `HTTP 429` de Maven Central al resolver KSP `2.3.10` y ausencia de `android-37` en el contenedor. Compilación local, lint, APK/hash y revisión física pendientes. [Ficha](docs/BETA119.md).

Beta118 instalada el 4 de diciembre de 2026 como `dev.senda.launcher.local118` (usuario Android 0), conservando beta114 y beta97 del usuario secundario. 0.84.0-beta118, código 118. Optimiza caché del fondo, pulso musical, catálogo/búsqueda; compacta “Continuar” en Midnight y migra PS4 clásico en preferencias y snapshot activo del editor a Midnight, preservando otras paletas. Build/lint: `BUILD SUCCESSFUL` en 3m06s, 0 errores, 67 advertencias y 4 hints. APK 16,123,221 bytes, SHA-256 instalado/local coincide: `05043F5E5144392387475B368BE2377DFB4848615AAC1AA20034A67B3040C224`. La captura anterior confirma paleta PS5; la posterior a esta actualización salió negra aunque Android informó `MainActivity` visible. `bf7df3b` ya publicado; actualización de compactación pendiente de publicación. Rendimiento comparativo pendiente.

Beta117 integrada localmente el 3 de diciembre de 2026. 0.83.0-beta117, código 117. Catálogo PS4 con filtro de juegos declarado por Android, actividad local y metadatos del paquete; recupera el fondo reactivo a música, Ps4ArtStorage y gestos de beta99 main. Variante paralela dev.senda.launcher.local para conservar beta114. clean assembleBeta lintBeta -PauraSideBySide=true: BUILD SUCCESSFUL en 3m44s, 0 errores, 64 advertencias y 4 avisos. APK, paquete, versión, firma y hash verificados. No instalada; revisión física pendiente. Commit local main; push a GitHub pendiente de iniciar sesión del equipo principal. [Ficha](docs/BETA117.md).

Beta116 candidata publicada el 1 de diciembre de 2026. 0.82.0-beta116, código 116. Inicio dedicado a favoritas, altura ajustable, A–Z por ambos bordes, desplegables por app y botón inferior configurable. Integra materiales Sony beta115 y coreografía por familia. Compilación y lint correctos con 0 errores, 62 advertencias y 4 avisos. Entrega solicitada solo en GitHub. Revisión física pendiente. [Ficha](docs/BETA116.md).

Beta115 candidata compilada el 23 de noviembre de 2026. 0.81.0-beta115, código 115. Pulido visual PS4 aprobado: HUD con reflejo contenido, tres planos de ondas retenidas, cristal refinado del Centro rápido y foco común de lista/panel. Sin permisos, dependencias, carrusel horizontal ni ciclos ambientales en reposo. APK SHA-256 `635323E9F927949C3C63740B121D3320CCD1D109E30653DEF287DDEE420F9420`; lint XML sin incidencias. Instalación pendiente de reconectar el Motorola. [Ficha](docs/BETA115.md).

Beta114 instalada el 22 de noviembre de 2026. 0.80.0-beta114, código 114. Sistema visual Sony unificado: foco compartido, fondo PS4 profundo sin ciclo en reposo, materiales claramente distintos para Clásica/PS5/Vita y jerarquía Noto ajustada. Revisión visual de Antigravity aplicada; se conserva la lista vertical Aura. Compilación/lint: `BUILD SUCCESSFUL` en 1m22s, lint XML sin incidencias. Actualizada por `adb install -r`; firma, versión, hash y Aura como Inicio verificados. Revisión visual/táctil pendiente. [Ficha](docs/BETA114.md).

Beta113 candidata el 21 de noviembre de 2026. 0.79.0-beta113, código 113. Centro rápido adaptativo: escena diaria compacta y prioridad temporal para reproducción, alarma o agenda sin alterar el orden guardado. Accesos conserva Linterna, Calculadora y Gemini; multimedia enseña únicamente capacidades públicas de la sesión. Compilación/lint: `BUILD SUCCESSFUL` en 3m47s, lint XML sin incidencias. No instalada ni revisada físicamente. [Ficha](docs/BETA113.md).

Beta112 instalada el 21 de noviembre de 2026. 0.78.0-beta112, código 112. Centro rápido condensado en una fila de cápsulas contextuales y despliegue localizado por gesto arriba/abajo; herramientas trasladadas a Accesos. Música se crea bajo demanda, conservando controles públicos de sesión; YouTube usa ±10 s cuando la sesión permite buscar. Compilación/lint: 0 errores, 59 advertencias y 4 avisos. Actualizada sin desinstalar; firma, versión, hash y Aura como Inicio verificados en Motorola Edge 50 Ultra. Revisión táctil pendiente. [Ficha](docs/BETA112.md).

Beta111 candidata el 21 de noviembre de 2026. 0.77.0-beta111, código 111. El Centro rápido reemplaza el reproductor fragmentado por un hub compacto de una sola superficie: carátula, estado, progreso y control principal; un gesto vertical abre transporte, búsqueda temporal disponible, fuente y ficha. La carátula reacciona al progreso real y queda quieta en pausa. “Abrir vídeo” delega en la app fuente: Aura no embebe ni simula vídeo ajeno. Compilación/lint: 0 errores, 59 advertencias y 4 avisos. Instalación y revisión física pendientes: ADB no pudo iniciar su servidor local. [Ficha](docs/BETA111.md).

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

Beta98 Local preparada el 16 de noviembre de 2026. 0.68.0-beta98, código 98. Unificación completa de ramas sobre la línea de trabajo activa de Codex (beta38–beta97). Incorpora la suite de sonido nativo PS4 verificada, ondas refinadas y cobertura total de iconos en PS4 mediante placa procedural Ps4FallbackArtwork para aplicaciones no inventariadas. Conserva estrictamente la ergonomía vertical de Aura, el Centro rápido PS4, el reproductor multimedia y los perfiles de inercia y foco.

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

Beta74 Local, 0.52.0-beta74/código 74. Edición instalable en paralelo con beta72 mediante paquete propio. Compilación y lint correctos, 0 errores. Instalada por ADB inalámbrico tras reconectar. Código y hash verificados. Beta72 conserva el rol Inicio. Respaldo actual pendiente. [Ficha](docs/BETA74.md).

Beta74 candidata, 12 de noviembre de 2026. 0.52.0-beta74, código 74. Unifica el mini reproductor y «Multimedia solo en el menú» con la ficha PS4, progreso y calidad adaptativa de beta73. Compilación y lint correctos, 0 errores, 38 advertencias y 3 avisos. No instalada por firma local distinta de la del Motorola. [Ficha y registro](docs/BETA74.md).

Beta73 se instaló por ADB inalámbrico sobre beta72 el 16 de noviembre de 2026. Se verificaron 0.51.0-beta73, código 73 y el SHA-256 instalado. [Ficha](docs/BETA73.md).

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

Beta58 candidata,0.39.0/code58: glow PS4 móvil restaurado, perfil Seda, cambio de minuto y siete entradas/salidas multimedia; prioridad de iconos propios para apps del sistema en cinco temas. Build/lint correctos4m32s,0 errores. Restauración parcial; terceros pospuestos. Ver BETA58.md; instalación bloqueada por firma.

Beta57 candidata,0.38.0/code57,3nov2026: cinco refinamientos PS4 aprobados: barra funcional visible, placas definidas, Quick Menu agrupado, ficha jerarquizada y fondo azul profundo estático. Build/lint correctos4m30s,0 errores; instalación bloqueada por firma incompatible con beta55. Ver docs/BETA57.md.

Beta56 candidata,0.37.0/code56,3nov2026: preferencia120Hz ligada a interacción y liberación al reposar/pausar/ahorro/modo ligero; fondo estático conservado. Compilación/lint correctos, instalación bloqueada por firma incompatible. Ver docs/BETA56.md.

## 0.36.4-beta55 · 3 de noviembre de 2026 · comparación de foco PS4

Foco visual asentado al terminar el desplazamiento, audio de navegación conservado. Build/lint3m11s, 0 errores/35 advertencias/3 avisos. Instalada y versión/hash verificados. Muestras13,50% y24,39% jank: no demuestran mejora; no considerar resuelto. [Evidencia](docs/BETA55.md).

Beta54 estática (0.36.3/code54),3nov2026: reloj del fondo PS4 detenido para comparación solicitada, demás efectos conservados. Build/lint0 errores; instalación, versión/hash verificados. Medición pendiente por NotificationShade. Ver docs/BETA54.md y docs/MASTER.md.

Beta53 (0.36.2/code53),3nov2026: fondo PS4 retenido, animado mediante capa gráfica para evitar reconstruir curvas cada frame. Compilación/lint0 errores; instalada y versión/hash comprobados. Comparación física y paridad de fluidez pendientes. Matriz de temas en docs/THEME-FIDELITY.md; registro en docs/MASTER.md.

Beta52 (0.36.1/code52),3nov2026: pulido fiel PS4, títulos estables, foco/fondo con menos pasadas y menú240ms. Compilación/lint correctos,0 errores/35 advertencias/3 avisos; instalada por ADB, versión/hash verificados. Revisión visual final y comparación pendientes por desconexión. Registro maestro: [docs/MASTER.md](docs/MASTER.md).

Beta51 instalada (0.36.0/code51),3nov2026: centro de estado con acciones reales, movimiento adaptativo PS4 reversible, entradas que no se repiten al volver, fundido reducido150ms y diálogos sin rebote. Respaldo15 conserva adaptación y actualiza preferencias al restaurar. DeepSeek local supervisado con propuestas defectuosas rechazadas. Compilación/lint correctos6m33s,0 errores/35 advertencias/3 avisos; sin suites automáticas. Firma compatible y hash verificados. Instalada por ADB tras reconexión; versión y hash verificados. Inicio PS4 y centro de estado comprobados; métricas pendientes. Ver docs/BETA51.md.

Beta50 (0.35.1/code50),2nov2026: migración de firma autorizada con respaldo verificado e instalación/restauración completadas. Respaldo14 añade desbloqueo/modo ligero, correcciones de foco Gboard y búsqueda por gesto acotada al avatar. Base beta49 conservada. Compilación/lint correctos,0 errores/33 advertencias/3 avisos. APK instalado verificado por versión/firma/hash. Exportación posterior coincide en101 ajustes y5 imágenes. Permisos especiales/widgets pueden requerir reconfiguración. Ver docs/BETA50.md.

Beta49 (0.35.0/code49),29oct2026: diagnóstico opt-in60s de frames y modo ligero reversible. Compilación/lint correctos, instalada con firma/versión/hash verificados. Revisión física pendiente; ver docs/BETA49.md.

Beta48 (0.34.0/code48),29oct2026: foco PS4 compartido con luz/sonido, fondo con capa de dibujo independiente, comparación Original/Mi edición y reproductor con luz y carátula estable. Compilación/lint correctos, instalada con firma/versión/hash verificados. Comparación física pendiente; ver docs/BETA48.md.

Beta47 (0.33.2/code47),29oct2026: volumen relativo hasta300%, niveles previos conservados y foco PS4 con menos trabajo repetido. Compilación/lint correctos e instalada con firma/versión/hash verificados. Comparación física posterior pendiente: NotificationShade cubre Aura. Ver docs/BETA47.md.

Beta46 instalada29oct2026: familia PS4 con cinco señales originales, entradas de menor amplitud y menor sobre dibujo de fondo. Compilación/lint correctos; versión/firma/hash posterior verificados. Diagnóstico físico breve mejora pero conserva jank significativo; no afirmar fluidez completa. Ver docs/BETA46.md.


Beta45 candidata (0.33.0/code45),29oct2026: seis entradas tras desbloqueo, selector/preview/intensidad y multimedia adaptativo de beta44. Compilación/lint final3m14s,0 errores/31 advertencias/3 avisos; revisión fuente completada. APK firmado/hash en docs/BETA45.md. NO instalada por firma incompatible; sin métricas físicas ni promoción a main. Preferencias unlock aún fuera del respaldo JSON.


Documento de texto principal para continuar el proyecto desde cualquier equipo. Orden: versión más reciente primero. Cada entrada distingue cambios, evidencia y límites. No se inventan fechas de entregas antiguas: se usa la versión y su documento fuente. El registro se reconstruyó el25 de octubre de2026.

## 0.31.0-beta42 · 28 de octubre de2026 · candidato local, NO instalado

Encabezado PS4 compacto con clima/fecha desplegables; Quick Menu lateral con audio; ficha de app con categoría Android y hasta5 shortcuts reales. Mantiene un toque para abrir y acceso TalkBack al bloqueo. Componentes delegados y revisión independiente, corrección de accesibilidad aplicada.

assembleBeta/lintBeta final correcto en1m18s;0 errores/30 advertencias/3 avisos. APK con firma original. Instalación detenida: el Motorola ya contiene beta43/code43 con certificado diferente. Esa fuente no está en esta rama ni apareció tras fetch. Recuperar código y firma de esa entrega antes de integrar/actualizar; no degradar ni borrar datos. [BETA42](docs/BETA42.md).

## 0.30.0-beta41 · 28 de octubre de2026 · fondo vivo PS4

Tres cintas luminosas independientes reemplazan las franjas paralelas. Parallax amortiguado ligado a la lista, energía durante scroll y pulso al cambiar foco. Clock en RESUMED, parada con ahorro/reduceMotion y geometría reutilizada. Skills PS4 Fidelity, UI/UX Pro Max, Deferring State Reads y Using Efficient Effects; revisión independiente sin hallazgos concretos.

Compilación/lint2m24s:0 errores/30 advertencias/3 avisos. Instalada con firma original, code41 y hash posterior verificados. Revisión visual acotada de movimiento en reposo y desplazamiento; sin FPS/batería medidos. Observación intermitente de encabezado en una captura pendiente de reproducción. [BETA41](docs/BETA41.md).

## 0.29.0-beta40 · 28 de octubre de 2026 · PS4 vertical

Referencia visual del usuario aplicada: iconos nativos a color sobre placas cuadradas, foco central blanco/cian con escala finita320ms, títulos Noto Sans Light y fondo propio de cintas azules animadas. Conserva lista vertical, búsqueda, A–Z, un toque, widgets, gestos, packs y reemplazos. Revisor independiente detectó pérdida de contenedor explícito AUTO PS4; corregida y confirmada. No se restauró el menú horizontal ni se simuló la beta38 cloud ausente.

Compilación/lint correctos en2m12s:0 errores/30 advertencias/3 avisos. Firma original e instalación code40 por actualización verificadas mediante APK posterior, versión y hash. Revisión visual limitada en Motorola confirmó foco al desplazar y sección A–Z; PiP cubrió parte del reproductor. Sin suites automáticas, FPS medidos ni equivalencia100% afirmada. [BETA40](docs/BETA40.md).

## Preparación local · 28 de octubre de 2026 · sin nueva versión

Instalación posterior completada: ADB vinculado, identidad Motorola autorizada verificada y certificados previo/candidato compatibles. `adb install -r` correcto; versión0.28.0-beta39/code39, firma original y hash del APK instalado verificados. Datos conservados mediante actualización, sin cambios de permisos ni ajustes; no se afirma aceptación visual o rendimiento.

Reutilizado checkout Windows existente y herramientas instaladas. Configuración de sesión y local.properties privado preparados; clave original conservada fuera de Git. Recompilación local beta39 con assembleBeta/lintBeta correcta en43s, lint0 errores/30 advertencias/3 avisos y certificado original verificado. Sin suites automáticas ni cambios de interfaz. Conexión ADB e instalación pendientes de vinculación; no hay validación visual nueva. La variante beta38 del chat cloud con Ps4Carousel.kt no aparece en las ramas GitHub consultadas y debe transferirse, sin recrearla de memoria. Ver [instrucciones locales](docs/LOCAL-DEVELOPMENT.md).

## 0.28.0-beta39 · 27 de octubre de2026 · rama de validación

Favoritas con indicador discreto en vez de estrellas repetidas; siete efectos de lista+Sin efecto; siete despliegues por tema para reloj/clima/reproductor/widgets. PS4 separa su clima/visualizador de Xperia. Pesos de fuentes corregidos y galería de fondos con filtros, búsqueda y ampliación; colecciones de siete familias. Respaldo13 compatible con1–13.

Compilación/lint correctos en3m34s:0 errores,30 advertencias,3 avisos. APK firmado con clave original y hash verificado; no instalado por ausencia del Motorola. Siete revisiones locales por tema tras bloqueo de cuota de Antigravity. Sin métricas físicas ni promoción a main. [BETA39](docs/BETA39.md).

## 0.27.0-beta38 · 26 de octubre de2026 · rama de validación

Editor de temas con Memento (50 pasos), Undo/Redo agrupado por gesto, variantes y borrador Room, copia privada de fondos y vista previa reutilizando componentes reales. Revisión SIII a tamaño Inicio:20 candidatos existentes/156 pendientes; no se generaron ni activaron iconos nuevos. Módulos Macrobenchmark/Baseline Profiles y protocolo de reposo añadidos.

Compilación beta/performance, módulos de medición y lint correctos:3m9s;0 errores,30 advertencias,3 avisos. APK firmado con certificado original. Instalada mediante actualización; versión38 y hashes verificados en Motorola y Descargas. **Sin mediciones físicas; perfiles propios pendientes de generar.** Rama codex/phase1-theme-editor, sin fusionar a main. Fase2 no iniciada. [BETA38](docs/BETA38.md).

## 0.26.2-beta37 · 26 de octubre de2026

Formas coherentes para iconos temáticos/nativos y paneles RAZR; foco en tarjetas, diálogos por tema, filas de altura adaptable y pesos Noto reales en PS4. Transiciones con asentamiento suave, origen reiniciado y vista previa que respeta movimiento reducido. Refinamiento de clave de caché validado tras auditoría OpenCode; recomendación incorrecta sobre foco rechazada.

Validación final: compilación/lint2m20s,0 errores/26 advertencias/3 avisos; firma, code37 e instalación/Descargas verificados por hash. Sin suites automáticas ni FPS medidos. Revisión física pendiente. [BETA37](docs/BETA37.md). Cierre del plan nocturno H1–H6 con sus límites documentados.

## 0.26.1-beta36 · 26 de octubre de2026

Nothing:176 iconos de apps y32 funciones sin contenedor circular añadido. Siluetas dot-matrix de mayor tamaño y trazos más completos; fallback sin placa y contraste semántico en capas monocromas. Conserva iconos normales, packs, reemplazos y contenedores elegidos explícitamente. Otros temas sin cambios de recursos.

Validación: lámina óptica de176 iconos y diff revisados; compilación/lint correctos,0 errores/26 advertencias/3 avisos. Firma, code36 y hashes de instalación/Descargas verificados. Sin suites ni FPS medidos; revisión visual física pendiente. [BETA36](docs/BETA36.md).

## 0.26.0-beta35 · 26 de octubre de2026

Cambios: siete efectos A–Z y opción sin efecto; apartado dedicado con vista previa interactiva, intensidad, respuesta, tamaño/permanencia de burbuja y vibración. Dos columnas con texto grande. Persistencia y respaldo12 implementados por OpenCode y revisados; UI por Codex. Conserva ergonomía y ajustes personales.

Validación: compilación/lint correctos;0 errores,26 advertencias,3 avisos. Instalación code35, firma y hashes local/transferencia/Descargas verificados. Sin suites ni medición FPS; revisión visual física pendiente. [Entrega](docs/BETA35.md).

## 0.25.1-beta34 · 26 de octubre de2026

Cambios: corrección implementada por OpenCode tras auditoría delegada y validada por Codex. El mensaje del encabezado, las etiquetas de tarjetas, el título del audio y el reloj flip Sense heredan la tipografía del tema, eliminando familias genéricas que se imponían a las fuentes de beta33. Los iconos y la navegación de Aura se mantienen.

Validación: diff revisado, compilación/lint correctos (0 errores,26 advertencias,3 avisos); firma, instalación code34 y hashes del APK/Descargas verificados. Sin suites automáticas ni afirmaciones de revisión visual de todos los temas. Informe del revisor contrastado; alerta de caché descartada por no corresponder al flujo real.

Fuente: [BETA34.md](docs/BETA34.md) y [trabajo delegado](docs/delegation/README.md).

## 0.25.0-beta33 · 26 de octubre de2026

Cambios: catálogo PS4 de176 apps inventariadas con placas azules e identidades blancas/azul hielo, recursos precalculados y prioridad de modos Normales/packs/reemplazos conservada. Tipografías locales distintas para las siete familias principales, aplicadas a los15 roles de interfaz. Droid Sans y Roboto de época; alternativas libres identificadas para LG, RAZR y PS4. La estructura y gestos de Aura de beta32 se mantienen.

Validación: revisión óptica de iconos/fuentes, compilación y lint correctos (0 errores,26 advertencias,3 avisos). Instalación code33 y hashes de APK/Descargas verificados. Revisión física de todos los temas y medición de FPS pendientes. Recursos modernos son interpretaciones, no pack oficial Sony ni certificación de fuentes propietarias idénticas.

Fuente: [BETA33.md](docs/BETA33.md).

## 0.24.1-beta32 · 26 de octubre de2026

Cambios: PS4 recupera la estructura común de Aura: favoritas y apps verticales, búsqueda permanente, A–Z y gestos. Se retiran el carrusel, la Biblioteca separada y las acciones PSN. Apertura con un toque, objetivos de toque más amplios y foco visible. Se conservan el acabado azul, las ondas y Noto Sans. Índices alfabéticos corregidos para contar cada favorita.

Validación: compilación/lint y entrega se detallan en [BETA32.md](docs/BETA32.md). Instalación posterior por ADB inalámbrico confirmada:Success, code32 y hashes de APK/Descargas coincidentes. Datos y preferencias conservados por diseño; no se afirma revisión nativa si el teléfono está ausente.

## 0.24.0-beta31 · 25 de octubre de2026

Cambios: pantalla PS4 independiente con funciones horizontales, carrusel con selección ampliada, Biblioteca y búsqueda, menú rápido lateral, perfil/hora, Noto Sans y recursos originales de la guía Sony. Fondo de ondas azul-negro y énfasis de350ms. Accesos reales; funciones PSN remiten a PlayStation App. Skill ps4-theme-fidelity instalada localmente.

Validación: compilación/lint correctos (0 errores,16 advertencias,3 avisos); firma, hash e instalación code31 comprobados. Revisión visual nativa pendiente de desbloqueo. No es una certificación de equivalencia exacta con firmware9.x; los PNG de Sony no son HD.

Fuente: [BETA31.md](docs/BETA31.md).

## Pendiente · próxima actualización

- Beta117: validar en el Motorola el filtro de juegos, la sala de actividad local y los detalles de paquetes. Revisar también los gestos pendientes de beta116 y su fidelidad perceptual.
- Migración: antes de usar `dev.senda.launcher.local`, exportar desde beta114 un respaldo nuevo y restaurarlo en la instalación paralela. La instalación original queda intacta y el rol Inicio se conserva hasta una decisión explícita.
- PlayStation: conservar la estructura y ergonomía de Aura (lista vertical, búsqueda, A–Z y apertura con un toque) mientras se afina la identidad visual Sony.
- Nothing: iconos con silueta nativa, monocromáticos y sin contenedores circulares; conservar lectura dot-matrix.
- Moto Razr: pulido profundo, metal/LCD y guiños al formato plegable, sin mezclar arbitrariamente generaciones. El tema actual parte del RAZR V3; cualquier evolución moderna debe quedar documentada.
- SIII: continuar las 156 apps pendientes según `artwork/touchwiz-s3/coverage.json`, con referencias o IA identificada y evidencia individual por icono.
- Estos puntos están solicitados, todavía NO se presentan como implementados.

## 0.23.1-beta30

Cambios: Reconstrucción SIII20/176 (9 IA,11 equivalencias históricas);156 pendientes. Selector manual usa el recurso de la vista previa. Calendario y correo incorrectos descartados.

Validación y límites: Compilación/lint e instalación verificadas; revisión nativa visual completa pendiente.

Fuente: [BETA30.md](docs/BETA30.md).

## 0.23.0-beta29

Cambios: SIII sustituye fallback genérico por catálogo explícito:6/176 apps. Primer tema PS4: ondas azules, favoritas horizontales y barra de funciones.

Validación y límites: Compilación/lint e instalación documentadas; prototipo PS4 pendiente de pulido.

Fuente: [BETA29.md](docs/BETA29.md).

## 0.22.0-beta28

Cambios: Inventario de176 apps;1.056 interpretaciones de seis familias, SVG editables y WebP precalculados. Galería por app.

Validación y límites: Cobertura del inventario no equivale a fidelidad histórica. TouchWiz fue reemplazado posteriormente por reconstrucción SIII.

Fuente: [BETA28.md](docs/BETA28.md).

## 0.21.0-beta27

Cambios: 30 sonidos originales por tema; volumen y eventos configurables, desactivados inicialmente. Respeto de silencio/No molestar y reproducción.

Validación y límites: Entrega intermedia; límites en documento de versión.

Fuente: [BETA27.md](docs/BETA27.md).

## 0.20.0-beta26

Cambios: 32 funciones por seis familias:192 variantes. Selección reversible por app y galería de tamaños.

Validación y límites: Son funciones e interpretaciones; no192 apps históricas.

Fuente: [BETA26.md](docs/BETA26.md).

## 0.19.0-beta25

Cambios: Contratos visuales de seis temas; media con sesiones opcionales y controles; mensajes por tema/franja horaria.

Validación y límites: Detalles y verificación en documento de versión.

Fuente: [BETA25.md](docs/BETA25.md).

## beta24

Cambios: Escenas atmosféricas por condición y tema sustituyen el bitmap viajero: puntos, nubes, ondas, cintas, auroras y segmentos LCD.

Validación y límites: La condición depende del texto accesible del proveedor; fallback neutro. Véase documento de versión.

Fuente: [BETA24.md](docs/BETA24.md).

## 0.18.0-beta23

Cambios: Barrido meteorológico detrás del reloj; tarjetas y editor con jerarquía temática y alturas accesibles.

Validación y límites: Este efecto fue sustituido después; no describe el clima actual.

Fuente: [BETA23.md](docs/BETA23.md).

## 0.17.0-beta22

Cambios: Editor de cuatro zonas; deshacer/restablecer; borrador persistente; fondos con transacción local; tema Alloy inspirado en RAZR V3.

Validación y límites: Checkpoint local documentado; consultar límites de validación.

Fuente: [BETA22.md](docs/BETA22.md).

## 0.16.0-beta21

Cambios: Biblioteca retro ZIP opcional; fondos e iconos de colección personal, caché acotada y prioridad de reemplazos.

Validación y límites: Importación validada; recursos personales se transfieren por separado.

Fuente: [BETA21.md](docs/BETA21.md).

## 0.14.0-beta19

Cambios: Modos Temáticos/Normales/Monocromáticos; bloqueo en huecos; cuatro temas retro e ilustraciones de categorías.

Validación y límites: Los iconos normales conservan su identidad.

Fuente: [BETA19.md](docs/BETA19.md).

## 0.13.0-beta18

Cambios: Lenguaje Nothing/CMF, AMOLED, Geist/Geist Mono y reloj de puntos; acento naranja opcional.

Validación y límites: Tratamiento circular original sujeto a la nueva petición: retirar contenedores circulares.

Fuente: [BETA18.md](docs/BETA18.md).

## 0.12.0-beta17

Cambios: Doble toque para bloquear; accesibilidad voluntaria; motor visual de lista/índice/menús y movimiento reducido.

Validación y límites: Bloqueo real y desbloqueo por huella registrados en conversación.

Fuente: [BETA17.md](docs/BETA17.md).

## 0.11.0-beta16

Cambios: Próxima alarma, agenda opcional y gestos de inicio con accesos independientes.

Validación y límites: Permisos opcionales y consultas solo mientras Inicio es visible.

Fuente: [BETA16.md](docs/BETA16.md).

## 0.10.0-beta15

Cambios: Tamaños de texto/iconos/espacios, alto contraste, paquetes Android y personalización/respaldo.

Validación y límites: Consultar documento de versión para alcance.

Fuente: [BETA15.md](docs/BETA15.md).

## 0.9.0-beta14

Cambios: Uso diario y widgets, temas y accesos de reloj, calendario y clima.

Validación y límites: La validación histórica está en el documento original; no se repitió al generar esta cronología.

Fuente: [BETA14.md](docs/BETA14.md).

## Versiones sin ficha independiente en este índice

La evolución anterior a beta14 y beta20 no se reconstruye como entrega independiente sin evidencia suficiente. Avatar, proveedor Prognoza y distribución del dashboard aparecen recogidos en las notas posteriores. Las notas y los commits originales se conservan; la ausencia de entrada no significa ausencia de trabajo.

## Cómo registrar la siguiente entrega

Antes de publicar una versión, añadir arriba una entrada con versión/código, fecha real, cambios visibles, correcciones, validación ejecutada, límites conocidos y enlace a su ficha. Si se instala, anotar resultado y hash del APK; si no se instala, decirlo. Mover aquí únicamente cambios completados desde Pendiente. Hacer commit de código, recursos y documentación juntos. No registrar tokens, claves, cuentas ni respaldos del teléfono.

## Checkpoint29oct: beta44 sin entregar
Widget multimedia activo/compacto y optimizaciones en fuente; validación final pendiente. Parada cuota89%. Leer docs/BETA44.md antes de continuar. No usar APK del proceso previo como entrega validada.

## Migración beta45 instalada29oct2026
Reinstalación explícitamente autorizada tras verificar respaldo/APK recuperación. Versión/firma/hash posterior confirmados. Restauración de preferencias pendiente de desbloquear Aura; no afirmar datos restaurados ni aceptación visual. Ver docs/BETA45.md.

## Restauración completada29oct2026
Aura validó e importó el respaldo actual:7 favoritas,5 imágenes,96 ajustes; interfaz confirmó «Ajustes restaurados». Copia privada compatible cambia únicamente sound_family PS4→AUTO (temaPS4 conserva familia resueltaPS4); original intacto. Inicio observado con encabezado PS4 y menú rápido. Biblioteca retro ZIP preservada, importación independiente pendiente; widgets/permisos/rol HOME requieren reconfiguración. No se activaron permisos ni se cambió launcher predeterminado. Desbloqueos/reproductor no tienen aún aceptación visual física completa.
