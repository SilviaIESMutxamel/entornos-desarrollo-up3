# Ejercicio 1. De Java a UML

[Consultar el enunciado](../../02-tarea-viernes-11/docs/ejercicio01.md)

Echad un ojo a los dos métodos que reciben el porcentaje de descuento. Si tenéis una entrada de 10 € y le aplicáis un 20 % de descuento, ¿cuál de los dos métodos cambia el precio de la entrada?

![Ejercicio 1. De Java a UML](../img/ejercicio01.png)

[Código PlantUML](../diagramas/ejercicio01.puml)

`calcularPrecioFinal()` hace el cálculo y devuelve 8. Es un método privado y, por tanto, lleva el signo `-`. El que guarda esos 8 € en el atributo `precio` es `aplicarDescuento()`. Este último es público y devuelve `void`.

Fijaos también en el constructor. La clase tiene cuatro atributos, pero al crear la entrada solo le pasamos tres datos. ¿Dónde está el cuarto? En el propio constructor se asigna `false` a `utilizada`. Por eso no aparece entre los parámetros.

Al pasar de Java a UML, respetad los nombres y los tipos del código original. En este caso, la representación completa del método es + validar(): boolean. Recordad que UML incluye la visibilidad, el nombre del método, los parámetros y el tipo de retorno.

[Volver al índice](../README.md)
