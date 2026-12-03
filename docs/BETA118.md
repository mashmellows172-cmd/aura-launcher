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
- AAPT confirma `dev.senda.launcher.local`, `0.84.0-beta118`, código 118.
- APK: 16,122,141 bytes; SHA-256 `E51388DF4A4CDAD5D2E7BD57CC2FDEE86B8E5E4AF3CDFC9261B17E99271C986C`.
- Apksigner verifica certificado SHA-256 `6caf34464b7712452473885d5258e5273e2d0ef3ff2f6ae35f94db90268aa3f0`.
- `git diff --check` pasó. La revisión es de código fuente; no implica medición de rendimiento en dispositivo.
- No se añaden ni ejecutan suites automáticas.
- No se ha instalado beta118. Beta114 continúa como opción estable; beta117 local tampoco se ha instalado.
- La reducción de invalidaciones se deduce de dónde se leen los estados en Compose. No se ha medido consumo de CPU, GPU, energía ni fluidez en el Motorola; esas métricas requieren una pasada física.
- Publicación de `main` a GitHub pendiente de iniciar sesión de GitHub/Git Credential Manager en este equipo. No incluir credenciales en el repositorio.

## Pendientes

- Revisar el diff final y sincronizar `main` al autenticarse en Git Credential Manager.
- Verificar el tinte al cambiar de carátula y la cadencia con reproducción a velocidad normal, lenta y rápida.
- Medir fluidez y consumo en Motorola después de exportar un respaldo de beta114; no cambiar el Inicio predeterminado sin autorización específica.
