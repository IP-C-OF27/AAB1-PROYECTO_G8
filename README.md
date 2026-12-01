# Proyectos integradores de fin de bimestre

**Asignaturas:** Fundamentos Computacionales e Introducción a la Programación  
**Modalidad:** Grupos de tres estudiantes  
**Duración:** 10 días  
**Producto final:** Miniespecificación, algoritmo y aplicación de consola en Java.

## Objetivo

Desarrollar una solución computacional a una problemática cotidiana o social mediante el análisis, la elaboración de miniespecificaciones y algoritmos, y su posterior implementación en Java.

Cada grupo seleccionará **un proyecto en Fundamentos Computacionales** y resolverá el mismo problema en las dos asignaturas:

- **Fundamentos Computacionales:** análisis, miniespecificación, algoritmo y pruebas de escritorio.
- **Introducción a la Programación:** implementación en Java, ejecución y verificación de resultados.

## Alcance y restricciones

Las soluciones deben utilizar los contenidos estudiados durante el primer bimestre: variables, tipos de datos, operadores, entrada y salida, condicionales simples, compuestos y anidados, y ciclos `while`. Pueden emplearse contadores, acumuladores, promedios, porcentajes y validaciones.

**No se requiere ni se permite utilizar arreglos, colecciones, funciones o métodos propios, ciclos `for` o `do-while`, búsqueda de máximos o mínimos ni programación orientada a objetos adicional.** En Java, la solución se implementará dentro de `main`.

---

## Proyecto 2. Sistema de seguimiento de hábitos saludables

### Problemática

Mantener hábitos saludables constituye un desafío para muchas personas, especialmente estudiantes que deben distribuir su tiempo entre actividades académicas, responsabilidades personales y descanso.

La falta de seguimiento de la hidratación, el sueño y la actividad física puede dificultar la identificación de hábitos que necesitan atención. Una herramienta sencilla de registro puede ayudar a observar las rutinas diarias.

### Descripción del proyecto

Se propone desarrollar una aplicación de consola que permita realizar el seguimiento durante **siete días consecutivos** de tres hábitos personales:

- Consumo diario de agua, expresado en litros.
- Horas de sueño.
- Minutos dedicados a actividad física.

Al iniciar, el usuario establecerá una meta diaria para cada hábito. En cada jornada, la aplicación determinará qué metas se cumplen y presentará un resumen de los tres indicadores.

### Resultados esperados

1. Cantidad total de agua consumida durante la semana.
2. Promedio diario de horas de sueño.
3. Tiempo total dedicado a actividad física.
4. Número de días en que se cumplió la meta de hidratación.
5. Número de días en que se cumplió la meta de descanso.
6. Número de días en que se cumplió la meta de actividad física.
7. Cantidad de días en que se cumplieron simultáneamente las tres metas.
8. Porcentaje general de cumplimiento de las metas (metas cumplidas respecto de las 21 evaluaciones posibles).

La aplicación debe validar cantidades no negativas y evitar que las horas de sueño o los minutos de actividad física superen la duración de un día.

**Propósito social:** Fomentar la observación de hábitos personales relacionados con el bienestar.

> **Consideración:** La herramienta presenta información descriptiva; no es un sistema de diagnóstico ni de recomendación médica.

---

### Resultados esperados

1. Cantidad total de movimientos económicos registrados.
2. Total de ingresos.
3. Total de gastos.
4. Total de gastos por cada categoría.
5. Balance económico final (ingresos menos gastos).
6. Porcentaje de ingresos utilizado en gastos.
7. Dinero disponible para ahorro (cero cuando el balance sea negativo).
8. Diferencia entre el ahorro disponible y la meta establecida.
9. Valoración del cumplimiento de la meta.

Se deben validar las opciones y los valores económicos, que deben ser mayores que cero. Si no se registran ingresos, el programa debe evitar divisiones entre cero y presentar un resultado coherente. También debe contemplar el caso de finalizar sin movimientos.

**Propósito social:** Fortalecer la organización de los recursos económicos y promover hábitos de planificación financiera.

---

## Entregables

| N.º | Entregable | Asignatura |
|---|---|---|
| 1 | Análisis del problema | Fundamentos Computacionales |
| 2 | Miniespecificación | Fundamentos Computacionales |
| 3 | Algoritmo completo | Fundamentos Computacionales |
| 4 | Pruebas de escritorio | Fundamentos Computacionales |
| 5 | Proyecto desarrollado en Java | Introducción a la Programación |
| 6 | Evidencia de ejecución y pruebas | Introducción a la Programación |
| 7 | Presentación y defensa del proyecto | Ambas |

Las pruebas de escritorio y la ejecución del programa Java deben producir resultados equivalentes al usar los mismos datos.

## Organización sugerida de los diez días

| Día | Actividad |
|---|---|
| 1 | Selección del proyecto y comprensión de la problemática. |
| 2 | Análisis de requisitos y datos de entrada y salida. |
| 3 | Desarrollo de la miniespecificación. |
| 4 | Elaboración y revisión del algoritmo. |
| 5 | Inicio de la implementación en Java. |
| 6 | Implementación de las condiciones y cálculos. |
| 7 | Implementación del procesamiento con `while`. |
| 8 | Pruebas y corrección de errores. |
| 9 | Preparación de entregables y exposición. |
| 10 | Presentación y defensa del proyecto. |

## Condición de participación

Los tres integrantes deberán comprender **ambas soluciones**: la algorítmica y la desarrollada en Java. Durante la defensa, cualquiera de los integrantes podrá ser consultado sobre el análisis, las decisiones del algoritmo, las condiciones, las iteraciones y los resultados de las pruebas.

La finalidad del proyecto es construir una herramienta funcional para una necesidad concreta, no solamente ejecutar operaciones matemáticas aisladas.
