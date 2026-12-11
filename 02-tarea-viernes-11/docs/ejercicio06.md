# Ejercicio 6. Diseño de un sistema completo

## Gestión de un centro deportivo

Un centro deportivo quiere desarrollar una aplicación para gestionar sus instalaciones, trabajadores, socios y actividades.

De todos los trabajadores se almacena su DNI, nombre, teléfono y salario. Existen tres tipos de trabajadores: monitores, de los que interesa conocer su especialidad deportiva; recepcionistas, de los que se almacena su turno; y técnicos de mantenimiento, de los que se almacena su área de especialización.

Todos los trabajadores deben permitir calcular su salario mensual, aunque cada tipo lo calcula de forma diferente. No se pueden crear trabajadores genéricos.

El centro deportivo tiene un nombre y una dirección. Puede disponer de varios trabajadores o ninguno. Cada trabajador pertenece a un único centro deportivo, pero puede cambiar de centro.

Cada trabajador dispone de una ficha laboral con su número identificativo y fecha de incorporación. La ficha pertenece exclusivamente al trabajador y se elimina junto con él.

El centro dispone de varias instalaciones deportivas o ninguna. Cada instalación tiene un código, un nombre y una capacidad. Las instalaciones pueden seguir existiendo aunque se elimine el centro del sistema y pueden estar asignadas, como máximo, a un centro.

Los socios se identifican mediante su DNI, nombre y correo electrónico. Pueden inscribirse en varias actividades deportivas o en ninguna.

Cada actividad tiene un código, un nombre, un horario y un precio. Una actividad puede tener varios socios inscritos o ninguno y debe estar dirigida por un único monitor. Un monitor puede dirigir varias actividades o ninguna.

Cada actividad se desarrolla en una única instalación. En una instalación pueden realizarse varias actividades o ninguna.

Tanto los socios como los trabajadores deben poder generar una tarjeta identificativa mediante la operación generarTarjeta(), que devuelve un String y está definida en la interfaz Identificable.

Representa el sistema mediante un diagrama de clases UML completo. Justifica tres decisiones de diseño, entre ellas la relación entre trabajador y ficha laboral y la elección de la interfaz Identificable.

## Resolución

Inserta aquí la fotografía del diagrama realizado en papel. Añade las justificaciones solicitadas.

[Volver al índice](../README.md)
