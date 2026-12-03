# Beta117 · Actividad PS4, catálogo y recuperación de beta99

Fecha de preparación: 2 de diciembre de 2026; integración con main: 3 de diciembre de 2026
Versión: `0.83.0-beta117` (código 117)
Base: beta116 (`95c0312`) más funcionalidades no regresivas de `origin/main` beta99 (`43b2789`)

## Cambios

- El Catálogo PS4 puede mostrar las aplicaciones que Android clasifica como juegos. El filtro depende de la categoría declarada por cada app; no se presenta como un detector infalible.
- La cabecera PS4 y el menú rápido abren la sala de actividad de Aura. Cuenta aperturas, apps usadas, días activos, favoritas y aperturas del Centro rápido. Son métricas locales de Aura, no trofeos ni datos de PSN.
- La ficha de app muestra versión, tamaño instalado y fechas de instalación/actualización cuando Android expone esos datos.
- Se recuperan la reacción del fondo PS4 a música, el color de carátula en sus ondas, el almacenamiento local de arte PS4 y los gestos rápidos para Menú Rápido, controles multimedia y Centro de Estado, que estaban en beta99 de `main`.
- `-PauraSideBySide=true` genera la variante `dev.senda.launcher.local`, con etiqueta diferenciada. El paquete normal sigue siendo `dev.senda.launcher.debug`. Cada paquete tiene sus propios datos.

## Validación

- Después de integrar `origin/main`, `clean assembleBeta lintBeta -PauraSideBySide=true --no-daemon` terminó con `BUILD SUCCESSFUL` en 3m44s. Lint: 0 errores, 64 advertencias y 4 avisos. No se ejecutaron suites automáticas.
- AAPT confirma `dev.senda.launcher.local`, código 117 y versión `0.83.0-beta117`.
- El APK final tiene 16,122,141 bytes y SHA-256 `73F307A82EF8D6E914439CBB944CC1914682623D0C491126EB12E48A832B39F9`. Apksigner verificó el certificado SHA-256 `6caf34464b7712452473885d5258e5273e2d0ef3ff2f6ae35f94db90268aa3f0`.
- Motorola Edge 50 Ultra: beta114 continúa instalada en `dev.senda.launcher.debug`, con certificado `729385fc…`. La beta117 paralela no se ha instalado.

No se ejecutan suites automáticas. No se instala ni se cambia el Inicio predeterminado hasta exportar un respaldo actual desde beta114 y revisar la restauración en el paquete paralelo.

## Límites y próximos pasos

- El filtro solo incluye las apps con `ApplicationInfo.CATEGORY_GAME`.
- La sala de actividad refleja acciones observadas desde Aura y permanece en almacenamiento local.
- Una instalación `.local` no comparte automáticamente preferencias ni archivos con `dev.senda.launcher.debug`. Antes de migrar ajustes, exportarlos desde beta114 y guardarlos fuera del repositorio.
- Revisar en el Motorola los filtros, la ficha, la sala de actividad y los ajustes restaurados. Beta114 permanece como opción de recuperación hasta completar la revisión.
