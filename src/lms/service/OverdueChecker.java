package lms.service;

import java.util.function.IntConsumer;

public class OverdueChecker implements Runnable {
    private final LibraryController controller;
    private final long intervalMillis;
    private final IntConsumer callback;

    public OverdueChecker(LibraryController controller, long intervalMillis, IntConsumer callback) {
        this.controller = controller;
        this.intervalMillis = intervalMillis;
        this.callback = callback;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            callback.accept(controller.countOverdue());
            try {
                Thread.sleep(intervalMillis);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}