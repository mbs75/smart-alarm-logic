# Desarrollo Asistido por IA de la Lógica de un Despertador Inteligente

## 1. Descripción del proyecto

Este proyecto implementa la lógica interna de un despertador inteligente desarrollado en Java, inspirado en las aplicaciones de alarma presentes en los smartphones modernos.

La aplicación está diseñada siguiendo principios de orientación a objetos y se centra exclusivamente en la lógica de negocio, sin utilizar interfaces gráficas, bases de datos ni servicios web.

El sistema permite gestionar múltiples alarmas, configurar repeticiones semanales, activar o desactivar alarmas, posponerlas mediante la funcionalidad Snooze y detenerlas mediante retos matemáticos opcionales.

---

## 2. Objetivos

El sistema pretende resolver los siguientes problemas:

* Gestionar múltiples alarmas de forma organizada.
* Facilitar la planificación de rutinas diarias.
* Evitar olvidos mediante alarmas configurables.
* Incorporar funcionalidades inteligentes que mejoren la experiencia de uso.
* Aplicar buenas prácticas de diseño orientado a objetos.
* Utilizar IA generativa como apoyo al desarrollo de software.

---

## 3. Tecnologías utilizadas

### Lenguaje

* Java 17

### Herramientas

* IntelliJ IDEA / Eclipse
* Git
* GitHub
* Mermaid
* ChatGPT (IA Generativa)

### Librerías

* java.time.LocalTime
* java.util.ArrayList
* java.util.Random

---

## 4. Instalación y ejecución

### Clonar repositorio

```bash
git clone https://github.com/usuario/smart-alarm.git
```

### Acceder al proyecto

```bash
cd smart-alarm
```

### Compilar

```bash
javac src/tarea/*.java
```

### Ejecutar

```bash
java tarea.Main
```

---

## 5. Estructura del proyecto

```text
Proyecto/
│
├── src/
│   └── tarea/
│       ├── Alarm.java
│       ├── AlarmManager.java
│       ├── MathChallenge.java
│       └── Main.java
│
├── docs/
│   ├── uml/
│   ├── use-cases/
│   └── screenshots/
│
├── tests/
│
└── README.md
```

---

# 6. Diseño orientado a objetos

## Clase Alarm

### Responsabilidad

Representar una alarma individual.

### Atributos

* label
* time
* activeDays
* isActive
* soundPath
* volume
* category
* requiresMathChallenge

### Funciones

* Activar o desactivar alarma.
* Gestionar snooze.
* Almacenar configuración de repetición.
* Almacenar categoría.

---

## Clase AlarmManager

### Responsabilidad

Gestionar todas las alarmas del sistema.

### Funciones

* Añadir alarmas.
* Eliminar alarmas.
* Detectar conflictos.
* Mostrar alarmas activas.
* Gestionar modo vacaciones.
* Detener alarmas.

---

## Clase MathChallenge

### Responsabilidad

Generar retos matemáticos para apagar determinadas alarmas.

### Funciones

* Generar operación aleatoria.
* Validar respuestas.

---

## Clase Main

### Responsabilidad

Simular el funcionamiento del sistema y realizar pruebas.

---

## Principios aplicados

* Encapsulación.
* Separación de responsabilidades.
* Bajo acoplamiento.
* Cohesión alta.
* Principio de responsabilidad única (SRP).

---

# 7. Diagrama de clases UML

## Diagrama Mermaid

```mermaid
classDiagram

class Alarm{
    -String label
    -LocalTime time
    -boolean[] activeDays
    -boolean isActive
    -String soundPath
    -int volume
    -String category
    -boolean requiresMathChallenge

    +snooze(int minutes)
    +setActive(boolean)
    +isActive()
    +getTime()
    +getLabel()
}

class AlarmManager{
    -List~Alarm~ alarms
    -boolean vacationMode

    +addAlarm(Alarm)
    +deleteAlarm(Alarm)
    +printUpcomingAlarms()
    +stopAlarm(Alarm,int)
    +setVacationMode(boolean)
}

class MathChallenge{
    -int num1
    -int num2
    -int answer

    +getChallengePrompt()
    +checkAnswer(int)
}

class Main

AlarmManager "1" --> "*" Alarm
AlarmManager --> MathChallenge
Main --> AlarmManager
```

## Justificación del diseño

### Alarm

Existe porque cada alarma posee un estado y configuración propia.

### AlarmManager

Centraliza la gestión de alarmas evitando duplicidad de lógica.

### MathChallenge

Se separa para cumplir el principio de responsabilidad única.

### Main

Solo sirve para pruebas y demostración del funcionamiento.

### Encapsulación

Todos los atributos son privados para proteger la coherencia interna.

### Relaciones

* Un gestor puede contener múltiples alarmas.
* Un gestor utiliza retos matemáticos cuando es necesario.
* Main utiliza el gestor para ejecutar pruebas.

---

# 8. Diagrama de casos de uso

```mermaid
flowchart LR

Usuario --> CU1[Crear alarma]
Usuario --> CU2[Eliminar alarma]
Usuario --> CU3[Activar alarma]
Usuario --> CU4[Desactivar alarma]
Usuario --> CU5[Consultar alarmas]
Usuario --> CU6[Posponer alarma]
Usuario --> CU7[Detener alarma]
Usuario --> CU8[Activar modo vacaciones]

CU7 --> CU9[Resolver reto matemático]
```

---

# 9. Especificación completa de casos de uso

---

## Caso de Uso: Crear alarma

### Objetivo

Permitir registrar una nueva alarma.

### Actor principal

Usuario

### Precondiciones

El sistema está operativo.

### Flujo principal

1. El usuario introduce hora.
2. Introduce nombre.
3. Configura días de repetición.
4. El sistema valida los datos.
5. Se crea la alarma.

### Flujos alternativos

* Existe una alarma activa con la misma hora.

### Postcondiciones

La alarma queda almacenada.

### Reglas de negocio

No se permiten alarmas activas duplicadas.

---

## Caso de Uso: Eliminar alarma

### Objetivo

Eliminar una alarma existente.

### Actor principal

Usuario

### Precondiciones

Existe una alarma registrada.

### Flujo principal

1. Seleccionar alarma.
2. Confirmar eliminación.
3. El sistema la elimina.

### Flujos alternativos

La alarma no existe.

### Postcondiciones

La alarma desaparece del sistema.

### Reglas de negocio

Solo pueden eliminarse alarmas existentes.

---

## Caso de Uso: Posponer alarma

### Objetivo

Retrasar temporalmente una alarma.

### Actor principal

Usuario

### Precondiciones

La alarma está sonando.

### Flujo principal

1. El usuario pulsa Snooze.
2. Se añaden minutos configurados.
3. Se actualiza la hora.

### Flujos alternativos

Tiempo inválido.

### Postcondiciones

La alarma se reprograma.

### Reglas de negocio

El retraso debe ser positivo.

---

## Caso de Uso: Detener alarma

### Objetivo

Finalizar una alarma activa.

### Actor principal

Usuario

### Precondiciones

La alarma está activa.

### Flujo principal

1. Solicitar detener.
2. Verificar si requiere reto matemático.
3. Finalizar alarma.

### Flujos alternativos

Respuesta incorrecta al reto.

### Postcondiciones

La alarma queda detenida.

### Reglas de negocio

Si existe reto matemático debe resolverse correctamente.

---

## Caso de Uso: Activar modo vacaciones

### Objetivo

Deshabilitar temporalmente las alarmas.

### Actor principal

Usuario

### Precondiciones

Existen alarmas configuradas.

### Flujo principal

1. Activar modo vacaciones.
2. El sistema marca el estado.
3. Las alarmas no sonarán.

### Flujos alternativos

Ninguno.

### Postcondiciones

Todas las alarmas quedan suspendidas temporalmente.

### Reglas de negocio

No se eliminan las alarmas.

---

# 10. Reflexión técnica

## Decisiones de diseño

Se decidió separar claramente la gestión de alarmas de la lógica de retos matemáticos para mantener responsabilidades independientes.

La representación de los días mediante un array booleano simplifica la comprobación de repeticiones semanales.

El gestor centralizado permite controlar conflictos entre alarmas y futuras ampliaciones.

## Problemas encontrados

* Gestión de alarmas repetitivas.
* Validación de conflictos.
* Modelado de funcionalidades avanzadas.

## Mejoras futuras

* Perfil de sueño.
* Sonidos dinámicos.
* Despertar circadiano.
* Persistencia de datos.
* Sistema de notificaciones.

## Deuda técnica

* Falta de pruebas unitarias.
* Uso de String para categorías en lugar de Enum.
* Ausencia de un Scheduler real.

## Patrones aplicados

* Manager Pattern.
* Separation of Concerns.
* Encapsulation.

---

# 11. Uso de Inteligencia Artificial

## Herramientas utilizadas

* ChatGPT

## Ejemplos de prompts utilizados

### Diseño

```text
Diseña las clases necesarias para implementar un despertador inteligente en Java siguiendo principios SOLID.
```

### UML

```text
Genera un diagrama UML Mermaid para un sistema de alarmas inteligente.
```

### Refactorización

```text
Analiza este código Java y sugiere mejoras de encapsulación y responsabilidad única.
```

## Código generado por IA

La IA ayudó a:

* Diseñar la arquitectura inicial.
* Generar ejemplos UML.
* Proponer estructuras de clases.
* Revisar código.

## Código modificado manualmente

* Ajustes en AlarmManager.
* Validación de conflictos.
* Personalización de categorías.
* Corrección de errores de compilación.

## Problemas detectados

* Algunas propuestas violaban SRP.
* UML excesivamente complejo.
* Métodos redundantes.

## Validación realizada

* Compilación manual.
* Revisión de lógica.
* Pruebas de ejecución desde Main.

## Aprendizajes obtenidos

La IA acelera el desarrollo y la documentación, pero todas las respuestas deben validarse críticamente antes de incorporarlas al proyecto.

---

# 12. Capturas de ejecución

Se incluyen en:

```text
docs/screenshots/
```

Ejemplos:

* Creación de alarmas.
* Activación de modo vacaciones.
* Uso de Snooze.
* Reto matemático.
* Consulta de alarmas activas.

---

# 13. Git y GitHub

## Estrategia de ramas

```text
main
develop

feature/alarm-management
feature/snooze
feature/math-challenge
feature/documentation
```

## Ejemplos de commits

```text
feat: add alarm creation feature
feat: implement snooze functionality
feat: add math challenge alarm mode
fix: resolve duplicate alarm validation
docs: add UML diagrams
refactor: simplify alarm manager logic
```

---

# 14. Autoevaluación

| Criterio                       | Peso |
| ------------------------------ | ---- |
| Diseño orientado a objetos     | 25%  |
| Calidad del código             | 20%  |
| Uso correcto de Git/GitHub     | 15%  |
| Diagramas UML                  | 15%  |
| Especificación de casos de uso | 10%  |
| Documentación README           | 10%  |
| Reflexión sobre IA             | 5%   |

## Valoración personal

El proyecto cumple los requisitos funcionales básicos y varias funcionalidades avanzadas (modo vacaciones, detección de conflictos y reto matemático). La arquitectura facilita futuras ampliaciones manteniendo una separación clara de responsabilidades.
