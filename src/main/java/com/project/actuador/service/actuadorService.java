package com.project.actuador.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class actuadorService {

    private final Queue<String> pedidos = new ConcurrentLinkedDeque<>();

    private final ExecutorService executor = Executors.newFixedThreadPool(
            Runtime.getRuntime().availableProcessors()
    );

    public void adicionar(String pedido) {
        pedidos.add(pedido);
    }

    @Scheduled(fixedRate = 100)
    private void processar() {
        List<String> batch = new ArrayList<>();

        while(!pedidos.isEmpty() && batch.size() < 1000) {
            batch.add(pedidos.poll());
        }

        if (!batch.isEmpty()) {
            executor.submit(() -> save(batch));
        }
    }

    private void save(List<String> batch) {

        System.out.println(Thread.currentThread().getName() + " Salvando pedido " + batch);

        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
