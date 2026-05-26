# BancoDAW

Proyecto de recuperacion del modulo Entornos de Desarrollo · 1º DAW
Curso 2025/2026 · IES La Mar (Xabia)

Alumno: Robert Marroco Checkley
Profesora: Anabel Devesa Soler

## Descripcion

Aplicacion Java sencilla que gestiona clientes, cuentas bancarias y
operaciones para una pequeña entidad bancaria. Las cuentas pueden ser
corrientes o de ahorro, y sobre cada una se pueden realizar ingresos
y retiradas.

## Estructura de clases

- Cliente
- CuentaBancaria (abstracta)
- CuentaCorriente
- CuentaAhorro
- Operacion
- Main

## Como ejecutar

Abrir el proyecto en IntelliJ IDEA y ejecutar la clase Main.

Tambien se puede compilar y ejecutar desde terminal:

    javac -d out src/*.java
    java -cp out Main

## Estado del proyecto

- Entrega 1: analisis y diagrama UML
- Entrega 2: estructura de clases y Git inicial
- Entrega 3: metodos ingresar y retirar, JUnit, depuracion y Javadoc
- Entrega 4: Git avanzado, fork, pull request y reflexion final
