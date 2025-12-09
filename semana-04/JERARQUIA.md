# Jerarquía de Herencia – Fitness Pro

## Diagrama

                          +------------------+
                          |     Persona      |
                          |------------------|
                          | - nombre         |
                          | - edad           |
                          |------------------|
                          | + obtenerInfo()  |
                          +---------+--------+
                                    |
                 ----------------------------------------
                 |                                      |
      +--------------------+                 +----------------------+
      |       Socio        |                 |     Entrenador       |
      |---------------------|                 |----------------------|
      | - tipoMembresia    |                 | - especialidad       |
      |---------------------|                 |----------------------|
      | + obtenerInfo()    |  overrides →    | + obtenerInfo()      |
      +---------------------+                 +----------------------+


## Descripción
- `Persona` es la clase padre con atributos generales.
- `Socio` y `Entrenador` extienden de Persona usando `extends`.
- Cada subclase redefine (Override) el método `obtenerInfo()`.  
