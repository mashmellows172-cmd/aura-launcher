# Beta117 local · Actividad PS4 y ficha de paquetes

Fecha de preparación: 2 de diciembre de 2026
Versión: `0.83.0-beta117` (código 117)
Base: beta116 (`95c0312`)

## Cambios

- El Catálogo PS4 puede mostrar las aplicaciones que Android clasifica como juegos. El filtro depende de la categoría declarada por cada app; no se presenta como un detector infalible.
- La cabecera PS4 y el menú rápido abren la sala de actividad de Aura. Cuenta aperturas, apps usadas, días activos, favoritas y aperturas del Centro rápido. Son métricas locales de Aura, no trofeos ni datos de PSN.
- La ficha de app muestra versión, tamaño instalado y fechas de instalación/actualización cuando Android expone esos datos.
- `-PauraSideBySide=true` genera la variante `dev.senda.launcher.local`, con etiqueta diferenciada. El paquete normal sigue siendo `dev.senda.launcher.debug`. Cada paquete tiene sus propios datos.

## Validación

- `clean`, `assembleBeta` y `lintBeta` terminaron con `BUILD SUCCESSFUL`. Lint: 0 errores, 64 advertencias y 4 avisos. No se ejecutaron suites automáticas.
- AAPT confirma `dev.senda.launcher.local`, código 117 y versión `0.83.0-beta117`.
- Apksigner verifica el certificado SHA-256 `1583149b571a5a2be7c44bbd10e0d74f096b99457373b8f6d6dfb52b8e1169a0`.
- APK: `app/build/outputs/apk/beta/app-beta.apk`, 16,105,757 bytes. SHA-256: `94F653FBAFFE7ABCD0F542C5CF46BED5C3A2696EB65E0FA7CB4511E9A1C9B0FF`.
- Motorola Edge 50 Ultra: beta114 continúa instalada en `dev.senda.launcher.debug`, con certificado `729385fc…`. La beta117 paralela no se ha instalado.

No se ejecutan suites automáticas. No se instala ni se cambia el Inicio predeterminado hasta exportar un respaldo actual desde beta114 y revisar la restauración en el paquete paralelo.

## Límites y próximos pasos

- El filtro solo incluye las apps con `ApplicationInfo.CATEGORY_GAME`.
- La sala de actividad refleja acciones observadas desde Aura y permanece en almacenamiento local.
- Una instalación `.local` no comparte automáticamente preferencias ni archivos con `dev.senda.launcher.debug`. Antes de migrar ajustes, exportarlos desde beta114 y guardarlos fuera del repositorio.
- Revisar en el Motorola los filtros, la ficha, la sala de actividad y los ajustes restaurados. Beta114 permanece como opción de recuperación hasta completar la revisión.
