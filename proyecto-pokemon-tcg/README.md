INTEGRANTES
Juan Camilo Alvarez Medina - 2569416
Joan Manuel Arcila Cano - 2569151
Juan Jose Cardona Rodriguez - 2569066

## Arquitectura

La aplicación Swing inicia desde `App`, que conecta `Gui` con `ControladorPartida`.
El controlador crea y coordina `Partida`, mientras `Gui` e `InterfazPelea`
presentan la interfaz y recogen las interacciones del usuario. Las reglas de la
partida permanecen en las clases de `logica`.

La separación MVC sigue en progreso: las vistas todavía consultan algunos datos
del modelo directamente, y la creación/validación del mazo personalizado aún
está repartida entre `Gui` y `CartaFactory`.