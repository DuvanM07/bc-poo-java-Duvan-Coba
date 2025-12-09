# Análisis de Polimorfismo – Fitness Pro

## 1. Sobrecarga (Overloading)

### Métodos Sobrecargados en FitnessManager
- `agregarActividad(Actividad actividad)`
- `agregarActividad(String nombre, int duracion)`
- `agregarActividad(String nombre, int duracion, String nivel)`

### Justificación
El gimnasio puede agregar actividades:
- Como objeto ya creado
- Con solo nombre y duración
- Como rutina con nivel específico

Esto da flexibilidad al sistema.

---

## 2. Sobrescritura (Overriding)

| Método | Clase Padre | Subclase Rutina | Subclase ClaseGrupal |
|--------|-------------|------------------|------------------------|
| `obtenerDescripcion()` | ✔ | ✔ @Override | ✔ @Override |

Cada subclase modifica el comportamiento del método agregando detalles propios (nivel, cupos).

---

## 3. Polimorfismo Dinámico

### Código usado:

```java
ArrayList<Actividad> actividades = new ArrayList<>();

actividades.add(new Rutina("Cardio", 40, "Intermedio"));
actividades.add(new ClaseGrupal("Zumba", 50, 25));
