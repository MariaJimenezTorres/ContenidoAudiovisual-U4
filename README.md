[README.md](https://github.com/user-attachments/files/35490582/README.md)
# Sistema de Contenido Audiovisual — Unidad 4

Proyecto en Java sobre gestión de contenidos audiovisuales (`Pelicula`, `SerieDeTV`, `Documental`, `Actor`, `Temporada` e `Investigador`) aplicando **código limpio y refactorización**, **principios SOLID**, **patrón MVC**, **archivos CSV** y **pruebas unitarias con JUnit 5**.

## Cambios realizados
- Implementación de clases del modelo y entidades asociadas (`Actor`, `Temporada`, `Investigador`).
- Lectura y escritura de datos en `data/contenidos.csv` mediante `GestorArchivoCsv` con manejo de excepciones.
- Refactorización con nombres claros, métodos pequeños y reutilizables, eliminación de duplicación y comentarios útiles.
- Aplicación de principios SOLID (SRP, OCP, LSP, ISP y DIP) y separación en capas MVC (`model`, `view`, `controller`).
- Pruebas unitarias en JUnit 5 dentro de `test/`.

## Estructura del código
- `src/model/`: Clases del modelo (`ContenidoAudiovisual`, `Pelicula`, `SerieDeTV`, `Documental`, `Actor`, `Temporada`, `Investigador`).
- `src/repository/`: `LectorContenido`, `GuardadorContenido` y `GestorArchivoCsv`.
- `src/controller/`: `ControladorContenido`.
- `src/view/`: `ConsolaVista` y `Main`.
- `test/`: Pruebas unitarias (`ModeloTest`, `GestorArchivoCsvTest`, `ControladorContenidoTest`).
- `data/contenidos.csv`: Datos iniciales y persistencia en CSV.
- `diagrama_clases.png`: Diagrama de clases actualizado del sistema.

## Cómo clonar y ejecutar el proyecto
1. Clona el repositorio:
   ```bash
git clone https://github.com/MariaJimenezTorres/ContenidoAudiovisual-U4.git
