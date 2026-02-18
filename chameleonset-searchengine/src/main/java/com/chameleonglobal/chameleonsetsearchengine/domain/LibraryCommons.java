package com.chameleonglobal.chameleonsetsearchengine.domain;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

public class LibraryCommons {

    public static void processBatch(ExecutorService executor, List<Callable<Void>> tasks) {
        try {
            executor.invokeAll(tasks); // Executa em paralelo
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            tasks.clear(); // Limpa para o próximo lote
        }
    }

}
