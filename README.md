# Java Moderno Lab

Prácticas de características modernas de Java (21+).

## Medios de pago
Cálculo de comisiones usando **sealed interfaces**, **records**,
**pattern matching en switch** y **record patterns**.
El compilador garantiza que todos los medios de pago estén cubiertos (exhaustividad).

## Tecnologías
Java 25 · Gradle · JUnit 5

## Ejecutar tests
./gradlew test

## Virtual threads
Benchmark: 10.000 tareas que esperan 1 segundo (simulan llamadas a una API).

| Executor | Tiempo |
|---|---|
| Pool de 200 hilos tradicionales | 50,29 s |
| Virtual threads | 1,06 s |

**Conclusión:** los virtual threads no hacen más rápida cada tarea, pero permiten
que miles esperen I/O al mismo tiempo (escala, no velocidad). Con trabajo de CPU
no hay mejora, y con recursos limitados (pool de conexiones) el límite lo pone el recurso.