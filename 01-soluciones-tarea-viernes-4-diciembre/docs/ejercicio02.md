# Ejercicio 2. Detectives UML

[Volver al índice](../README.md)

## Correcciones

| Error | Justificación |
| --- | --- |
| ContenidoMultimedia es concreta | Debe ser abstracta: no existen contenidos genéricos. |
| reproducir() es concreto | Se propone abstracto para exigir una implementación específica en cada subclase. |
| titulo y duracion son públicos | Deben ser privados para encapsular el estado. |
| Se duplican atributos | titulo y duracion se definen en la superclase. |
| Flechas de herencia invertidas | El triángulo debe apuntar a la superclase. |
| Relación incorrecta con Descargable | Se utiliza realización: línea discontinua con triángulo vacío hacia la interfaz. |
| Falta descargar() en las clases concretas | Ambas deben implementar la operación. |

## Diagrama corregido

![Diagrama UML](../img/ejercicio02.png)

[Código PlantUML](../diagramas/ejercicio02.puml)
