# Memo

App Android para memorizar letras de canciones con repaso activo (active recall). Sin anuncios y sin internet.

- **Leer**: la letra completa, por estrofas.
- **Ocultar**: esconde de 0 % a 100 % de las palabras; toca una palabra (o un renglón) para verla. 🔀 cambia qué palabras se ocultan.
- **Iniciales**: solo la primera letra de cada palabra.
- **Orden**: el primer verso de cada estrofa, para aprender la estructura; incluye práctica tipo tarjeta.
- **Escenario** (🎤): letra grande con desplazamiento automático; ajusta tamaño y velocidad, toca la letra para pausar. La pantalla no se apaga mientras corre.
- **Tarjetas**: ves los versos anteriores y recuerdas el que sigue. Calificas Otra vez / Difícil / Bien / Fácil y el repaso se espacia solo (tipo Anki). En Inicio aparece el repaso del día de todas tus canciones.

- **Juegos** (🎮): cuatro minijuegos de memoria con puntos, combos y récord por canción:
  - *Arma el verso*: las palabras salen revueltas y las tocas en orden.
  - *Memorama*: volteas discos y juntas el inicio de cada verso con su final.
  - *Palabra perdida*: falta una palabra y eliges entre 4 contra el reloj.
  - *Ordena las líneas*: una estrofa revuelta que acomodas en orden.
  Los juegos cuentan para el repaso: lo que fallas vuelve antes a tus tarjetas, y acertar un verso pendiente cuenta como "Bien".
- **XP y niveles**: ganas XP con tarjetas y juegos y subes de Aficionado a Leyenda.
- **Widget** (4×2): versos por repasar, racha, botón Repasar y un verso del día con iniciales. Se agrega desde los widgets del teléfono.
- **Diseño escenario retro**: marquesina con focos, telón, discos de vinil como progreso y boletos para cada canción. Temas *Teatro de noche* y *Cartel de día*.

Las letras se pegan como texto. Deja una línea vacía entre estrofas y marca secciones con `[Coro]`, `[Verso 2]`, etc.

- **Avisos**: recordatorio diario a la hora que elijas con cuántos versos te tocan; racha de días y semana en Inicio.
- **Vibración** al tocar, calificar y terminar (se puede apagar en Ajustes).

## Descargar el APK

GitHub lo compila solo en cada cambio: pestaña **Actions** → la última ejecución con palomita verde → **Memo-apk** (viene en .zip).

## Actualizar sin perder datos

Cada APK usa la misma firma (`firma/debug.keystore`) y sube su número de versión solo, así se instala encima del anterior. No cambies `appId` en `capacitor.config.json` ni borres `firma/`.
En Ajustes puedes copiar un respaldo de tus canciones y restaurarlo.
