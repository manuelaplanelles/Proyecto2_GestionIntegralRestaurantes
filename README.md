# Proyecto II · Gestión integral de restaurantes

Práctica por parejas de Programación (1º DAW) en Java.

**Integrantes:**
- Manuela Planelles · Restaurante tradicional (modalidad A)
- Zakare Karapetyan Abrahamyan · Restaurante In & Out (modalidad B)

## Objetivo

Unir los dos proyectos de la fase I en una sola aplicación y crear la clase `Management` para gestionar todos los restaurantes desde un mismo sistema.

## Carpetas

- `original`: los dos proyectos de la fase I, sin cambios.
- `GestionIntegralRestaurante`: el proyecto unido (fase II).
- `documentacion`: informe técnico en PDF y diagrama de clases.

## Clases

- `Restaurante` (abstracta): parte común.
- `RestauranteTradicional` y `RestauranteInOut`: heredan de `Restaurante`.
- `Pedido`: pedidos del restaurante In & Out.
- `Management`: guarda los restaurantes en un `ArrayList<Restaurante>` y los gestiona.
- `Main`: menú de consola.

## Documentación

- [Informe técnico (PDF)](documentacion/PRO_Proyecto2_GestionIntegral_Planelles_Karapetyan.pdf)
- [Diagrama de clases](documentacion/diagrama_clases.png) (código PlantUML en `documentacion/diagrama_clases.puml`)

## Trello

[Proyecto II · Gestión integral de restaurantes](https://trello.com/b/jrC4PvaX/proyecto-ii-gestion-integral-de-restaurantes)

**Entrega:** 17 de diciembre de 2026.
