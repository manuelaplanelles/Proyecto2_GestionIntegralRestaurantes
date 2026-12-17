# Gestión integral de restaurantes (proyecto unido)

Proyecto de la fase II: una sola aplicación Java que une los dos proyectos de la carpeta `original`.

- `Restaurante` (abstracta): una sola versión, común a las dos modalidades. Se le ha añadido el `id`.
- `RestauranteTradicional` y `RestauranteInOut`: heredan de `Restaurante`.
- `Pedido`: pedidos del restaurante In & Out.
- `Management`: gestiona todos los restaurantes con un `ArrayList<Restaurante>`.
- `Main`: menú principal y submenú según el tipo de restaurante.

## Cómo ejecutarlo

Requisitos: JDK 21 y Maven.

1. Abrir la carpeta `GestionIntegralRestaurante` en IntelliJ como proyecto Maven.
2. Ejecutar `Main` (paquete `com.mycompany.gestionintegral`).
3. Elegir las opciones del menú escribiendo su número. Los decimales se escriben con coma (12,5).
