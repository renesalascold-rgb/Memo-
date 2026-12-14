# Memo

App Android para memorizar letras de canciones con repaso activo (active recall). Sin anuncios y sin internet.

- **Leer**: la letra completa, por estrofas.
- **Ocultar**: esconde de 0 % a 100 % de las palabras; toca una palabra (o un renglón) para verla. 🔀 cambia qué palabras se ocultan.
- **Iniciales**: solo la primera letra de cada palabra.
- **Orden**: el primer verso de cada estrofa, para aprender la estructura; incluye práctica tipo tarjeta.
- **Escenario** (🎤): letra grande con desplazamiento automático; ajusta tamaño y velocidad, toca la letra para pausar. La pantalla no se apaga mientras corre.
- **Tarjetas**: ves los versos anteriores y recuerdas el que sigue. Calificas Otra vez / Difícil / Bien / Fácil y el repaso se espacia solo (tipo Anki). En Inicio aparece el repaso del día de todas tus canciones.

Las letras se pegan como texto. Deja una línea vacía entre estrofas y marca secciones con `[Coro]`, `[Verso 2]`, etc.

- **Avisos**: recordatorio diario a la hora que elijas con cuántos versos te tocan; racha de días y semana en Inicio.
- **Vibración** al tocar, calificar y terminar (se puede apagar en Ajustes).

## Descargar el APK

GitHub lo compila solo en cada cambio: pestaña **Actions** → la última ejecución con palomita verde → **Memo-apk** (viene en .zip).

## Actualizar sin perder datos

Cada APK usa la misma firma (`firma/debug.keystore`) y sube su número de versión solo, así se instala encima del anterior. No cambies `appId` en `capacitor.config.json` ni borres `firma/`.
En Ajustes puedes copiar un respaldo de tus canciones y restaurarlo.
