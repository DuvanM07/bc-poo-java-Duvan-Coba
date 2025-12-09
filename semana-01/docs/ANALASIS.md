# Semana 01 – Análisis y Desarrollo de Actividades
## Centro Deportivo Fitness Pro
**Estudiante:** Jair Duvan Coba Medina  
**Ficha:** 3228970A

---

# 1. Actividad 1: Identificación de Objetos del Centro Deportivo

A continuación se identifican cinco objetos del dominio "Fitness Pro", junto con su definición, atributos y comportamientos.

---

## Objeto 1: Socio
- **¿Qué es?** Persona registrada que utiliza los servicios del gimnasio.
- **Atributos:** nombre, documento, edad, teléfono, tipo de membresía.
- **Métodos o comportamientos:** registrarse, asistir, pagar membresía, actualizar datos.

---

## Objeto 2: Entrenador
- **¿Qué es?** Profesional encargado de guiar a los socios y dirigir clases.
- **Atributos:** nombre, especialidad, horario, certificaciones.
- **Métodos o comportamientos:** impartir clases, crear rutinas, evaluar progreso, asesorar.

---

## Objeto 3: Clase Deportiva
- **¿Qué es?** Actividad grupal realizada dentro del centro deportivo.
- **Atributos:** tipo de clase, duración, nivel, cupos disponibles, entrenador asignado.
- **Métodos o comportamientos:** iniciar clase, registrar asistencia, finalizar clase.

---

## Objeto 4: Equipo de Gimnasio
- **¿Qué es?** Máquina o herramienta utilizada para el entrenamiento físico.
- **Atributos:** tipo de equipo, marca, estado, fecha de mantenimiento.
- **Métodos o comportamientos:** usarse, reportar fallas, realizar mantenimiento.

---

## Objeto 5: Membresía
- **¿Qué es?** Plan adquirido por un socio para acceder a los servicios del gimnasio.
- **Atributos:** número de membresía, tipo de plan, fecha de inicio, fecha de fin, precio.
- **Métodos o comportamientos:** activar, renovar, verificar vigencia, calcular costo.

---

# 2. Actividad 2: Comparación entre Programación Estructurada y Programación Orientada a Objetos

A continuación se presentan las diferencias principales entre ambos paradigmas y su aplicación al dominio del gimnasio.

---

## Programación Estructurada
- Organiza el programa mediante funciones y variables sueltas.
- Los datos y las funciones están separados.
- Adecuada para programas pequeños.
- Difícil de mantener cuando el programa crece.
- Ejemplo aplicado: una membresía sería manejada mediante variables independientes y funciones sueltas.

**Ventajas:** simple, rápida para cosas pequeñas.  
**Desventajas:** poca organización, difícil de escalar y mantener.

---

## Programación Orientada a Objetos (POO)
- Organiza el programa mediante clases y objetos.
- Los datos y las funciones forman una sola unidad: la clase.
- Permite reutilización, escalabilidad y mejor organización.
- Ejemplo aplicado: una membresía se representa mediante una clase `GymMembership` con atributos y métodos propios.

**Ventajas:** estructura clara, reutilizable, mantenible.  
**Desventajas:** más compleja al inicio.

---

## Comparación aplicada al dominio “Fitness Pro”

| Característica | Programación Estructurada | Programación Orientada a Objetos |
|----------------|---------------------------|----------------------------------|
| Manejo de una membresía | Variables sueltas | Clase `GymMembership` |
| Organización | Baja | Alta |
| Escalabilidad | Limitada | Alta |
| Reutilización | Muy baja | Alta |

---

# 3. Actividad 3: Primera Clase en Java

Para esta actividad se creó la clase `GymMembership` con:
- Tres atributos principales: número de membresía, nombre del socio y tipo de plan.
- Un constructor encargado de inicializar los atributos.
- Un método `showInfo()` para mostrar en consola la información de la membresía.
- Una clase `Main` donde se instanciaron tres objetos de esta clase.

Esta actividad permitió comprender cómo funcionan las clases en Java y cómo interactúan los objetos entre sí.

---

# 4. Actividad 4: Instanciación de Objetos

En esta actividad se crearon cinco objetos distintos de la clase `GymMembership`, cada uno representando una membresía real del gimnasio.

Cada objeto contiene datos diferentes y, al ejecutar el programa, se muestra la información de cada una en consola mediante el método `showInfo()`.

Esto refuerza el entendimiento sobre:
- cómo se instancian objetos,
- cómo se llama a sus métodos,
- y cómo el programa puede manejar múltiples instancias de una misma clase.

---

# Conclusión

La Semana 01 permitió comprender los conceptos fundamentales de la Programación Orientada a Objetos, identificar objetos del mundo real, diferenciar los paradigmas de programación y crear las primeras clases en Java. Esta base será esencial para continuar con las siguientes semanas del bootcamp y desarrollar proyectos más avanzados dentro del dominio "Fitness Pro".
