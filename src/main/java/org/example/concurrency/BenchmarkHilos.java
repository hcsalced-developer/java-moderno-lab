package org.example.concurrency;

import java.time.Duration;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BenchmarkHilos {

    public  static void main(String[] args) {
        ejecutar("hilos tradicionales", Executors.newFixedThreadPool(200), 10_000);
        ejecutar("Virtual threads", Executors.newVirtualThreadPerTaskExecutor(), 10_000);
    }

    static void llamarApiLenta() throws InterruptedException {
        Thread.sleep(Duration.ofSeconds(1));
    }

    static void ejecutar(String name, ExecutorService service, int tareas) {
        long inicioTiempo = System.nanoTime();
        try (service) {
            for (int i = 0; i < tareas; i++) {
                service.submit(() -> {
                    llamarApiLenta();
                    return null;
                });
            }
        }
        long finalTiempo = System.nanoTime();
        double segundos = (finalTiempo - inicioTiempo) / 1_000_000_000.0;
        System.out.printf("%s: %.2f segundos%n", name, segundos);
    }

}
