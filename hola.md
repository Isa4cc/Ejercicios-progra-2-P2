# Ejercicios de Repaso - POO en Java
## Ejercicio 1: Sistema de Vehículos
Crea un sistema de gestión de vehículos con las siguientes características:
Clase Base: udla.ibenitez.ej1.Vehiculo
Atributos: marca (String), modelo (String), año (int), precio (double)
### Métodos:
Constructor con todos los parámetros
Getters y setters
calcularDepreciacion(): retorna el precio con 10% de descuento por cada año desde 2024
mostrarInfo(): imprime todos los datos del vehículo
### Clases Derivadas:
udla.ibenitez.ej1.Auto (hereda de udla.ibenitez.ej1.Vehiculo)
Atributo adicional: numeroPuertas (int)
Método calcularDepreciacion(): aplica 15% de descuento por año
Método mostrarInfo(): muestra info base + número de puertas
Motocicleta (hereda de udla.ibenitez.ej1.Vehiculo)
Atributo adicional: cilindrada (int)
Método calcularDepreciacion(): aplica 8% de descuento por año
Método mostrarInfo(): muestra info base + cilindrada
### Tarea:
Crea un ArrayList de tipo udla.ibenitez.ej1.Vehiculo
Agrega 2 autos y 2 motocicletas
Recorre la lista y muestra la información de cada vehículo
Calcula el valor total considerando la depreciación

<hr></hr>

## Ejercicio 2: Sistema de Empleados
Crea un sistema de nómina simple:
Clase Base: Empleado
Atributos: nombre (String), id (int), salarioBase (double)
## Métodos:
Constructor
Getters y setters
calcularSalario(): retorna salarioBase
mostrarDatos(): imprime nombre, id y salario
## Clases Derivadas:
EmpleadoTiempoCompleto (hereda de Empleado)
Atributo adicional: bonoAnual (double)
Método calcularSalario(): retorna salarioBase + (bonoAnual / 12)
EmpleadoMedioTiempo (hereda de Empleado)
Atributo adicional: horasTrabajadas (int)
Método calcularSalario(): retorna (salarioBase / 160) * horasTrabajadas
## Tarea:
Crea un array de tipo Empleado de tamaño 4
Agrega 2 empleados de tiempo completo y 2 de medio tiempo
Usa un ciclo for para calcular y mostrar el salario de cada empleado
Calcula el total de nómina
<hr></hr>


Ejercicios de Repaso - POO en Java
Ejercicio 1: Sistema de Vehículos
Crea un sistema de gestión de vehículos con las siguientes características:
Clase Base: Vehiculo
Atributos: marca (String), modelo (String), año (int), precio (double)
Métodos:
Constructor con todos los parámetros
Getters y setters
calcularDepreciacion(): retorna el precio con 10% de descuento por cada año desde 2024
mostrarInfo(): imprime todos los datos del vehículo
Clases Derivadas:
Auto (hereda de Vehiculo)
Atributo adicional: numeroPuertas (int)
Método calcularDepreciacion(): aplica 15% de descuento por año
Método mostrarInfo(): muestra info base + número de puertas
Motocicleta (hereda de Vehiculo)
Atributo adicional: cilindrada (int)
Método calcularDepreciacion(): aplica 8% de descuento por año
Método mostrarInfo(): muestra info base + cilindrada
Tarea:
Crea un ArrayList de tipo Vehiculo
Agrega 2 autos y 2 motocicletas
Recorre la lista y muestra la información de cada vehículo
Calcula el valor total considerando la depreciación
<hr></hr>
Ejercicio 2: Sistema de Empleados
Crea un sistema de nómina simple:
Clase Base: Empleado
Atributos: nombre (String), id (int), salarioBase (double)
Métodos:
Constructor
Getters y setters
calcularSalario(): retorna salarioBase
mostrarDatos(): imprime nombre, id y salario
Clases Derivadas:
EmpleadoTiempoCompleto (hereda de Empleado)
Atributo adicional: bonoAnual (double)
Método calcularSalario(): retorna salarioBase + (bonoAnual / 12)
EmpleadoMedioTiempo (hereda de Empleado)
Atributo adicional: horasTrabajadas (int)
Método calcularSalario(): retorna (salarioBase / 160) * horasTrabajadas
Tarea:
Crea un array de tipo Empleado de tamaño 4
Agrega 2 empleados de tiempo completo y 2 de medio tiempo
Usa un ciclo for para calcular y mostrar el salario de cada empleado
Calcula el total de nómina
<hr></hr>

## Ejercicio 3: Biblioteca de Medios
Crea un sistema para gestionar una biblioteca digital:
Clase Base: Medio
Atributos: titulo (String), año (int), disponible (boolean)
### Métodos:
Constructor
Getters y setters
calcularMulta(): retorna 0.0 (será sobrescrito)
mostrarInformacion(): imprime título y año
### Clases Derivadas:
Libro (hereda de Medio)
Atributo adicional: numeroPaginas (int)
Método calcularMulta(): retorna 0.50 * (numeroPaginas / 100)
Si no está disponible, aumenta la multa en 2.0
DVD (hereda de Medio)
Atributo adicional: duracionMinutos (int)
Método calcularMulta(): retorna 1.0 si duracionMinutos > 120, sino 0.50
Si no está disponible, duplica la multa
### Tarea:
Crea un ArrayList de tipo Medio
Agrega 3 libros y 3 DVDs (algunos disponibles, otros no)
Recorre la lista usando un for-each
Calcula y muestra la multa total de todos los medios