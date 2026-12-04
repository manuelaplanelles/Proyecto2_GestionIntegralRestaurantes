# Gestión integral de restaurantes (proyecto unido)

Aquí va el proyecto de la fase II: una sola aplicación Java que une los dos proyectos de la carpeta `original`.

- `Restaurante` (abstracta): una sola versión, común a las dos modalidades.
- `RestauranteTradicional` y `RestauranteInOut`: heredan de `Restaurante`.
- `Management`: gestiona todos los restaurantes con un `ArrayList<Restaurante>`.
- `Main`: menú de consola.

Requisitos: JDK 21 y Maven.