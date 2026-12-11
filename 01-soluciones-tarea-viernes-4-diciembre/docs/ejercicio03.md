# Ejercicio 3. Relaciones y cardinalidades

[Volver al índice](../README.md)

## Caso A. Factura y LineaFactura

Composición. Cada línea pertenece a una factura y se elimina con ella.

![Diagrama UML](../img/ejercicio03-a.png)

[Código PlantUML](../diagramas/ejercicio03-a.puml)

## Caso B. Equipo y Jugador

Agregación. Un jugador puede existir sin equipo.

![Diagrama UML](../img/ejercicio03-b.png)

[Código PlantUML](../diagramas/ejercicio03-b.puml)

## Caso C. Profesor y Alumno

Asociación. Ambos pueden estar registrados sin relacionarse.

![Diagrama UML](../img/ejercicio03-c.png)

[Código PlantUML](../diagramas/ejercicio03-c.puml)

## Caso D. Impresora y Documento

Dependencia. El documento se recibe como parámetro y no se almacena.

![Diagrama UML](../img/ejercicio03-d.png)

[Código PlantUML](../diagramas/ejercicio03-d.puml)

## Caso E. PatineteElectrico, TelefonoMovil y Recargable

Realización. Ambas clases implementan la interfaz.

![Diagrama UML](../img/ejercicio03-e.png)

[Código PlantUML](../diagramas/ejercicio03-e.puml)

## Caso F. ContenidoAudiovisual, Pelicula y Serie

Generalización. Pelicula y Serie son tipos de ContenidoAudiovisual. No se exige que esta última sea abstracta.

![Diagrama UML](../img/ejercicio03-f.png)

[Código PlantUML](../diagramas/ejercicio03-f.puml)

## Caso G. Usuario y Perfil

Asociación. Cada perfil pertenece a un usuario y cada usuario tiene como máximo un perfil. Una composición requeriría justificar el ciclo de vida.

![Diagrama UML](../img/ejercicio03-g.png)

[Código PlantUML](../diagramas/ejercicio03-g.puml)

## Caso H. Proyecto y Alumno

Agregación. Cada proyecto reúne entre dos y cuatro alumnos; cada alumno participa como máximo en uno.

![Diagrama UML](../img/ejercicio03-h.png)

[Código PlantUML](../diagramas/ejercicio03-h.puml)

Las relaciones de dependencia, realización y generalización no llevan multiplicidades. En B y H también puede aceptarse una asociación justificada.
