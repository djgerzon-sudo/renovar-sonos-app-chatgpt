# Party Rockers
Reproductor Android independiente basado en sonos-next. ID: com.djgerzon.partyrockers.

## Estado
- Base importada y nombre e icono inicial cambiados.
- Compilación y pruebas automatizadas: consultar Actions > Build Party Rockers APK.
- Las pruebas físicas con teléfono y bocinas siguen pendientes.
- No se ha validado todavía el rediseño ni la totalidad del prompt maestro.

## Compilar
Java 17, Android SDK 34 y Gradle 8.7. Ejecutar `gradle :app:testDebugUnitTest :app:assembleDebug`.
El flujo de GitHub Actions publica el APK de depuración como artefacto si la compilación termina correctamente.

## Referencia
Las reglas funcionales heredadas están en docs/REGLAS_FUNCIONALES.md.
