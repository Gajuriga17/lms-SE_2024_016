package lms.ui;

import lms.service.LibraryController;

import javax.swing.*;
import java.util.List;

public class ImportWorker extends SwingWorker<Integer, Integer> {
    private final LibraryController controller;
    private final JProgressBar progressBar;
    private final JButton importButton;
    private final Runnable onDone;

    public ImportWorker(LibraryController controller, JProgressBar progressBar,
                        JButton importButton, Runnable onDone) {
        this.controller = controller;
        this.progressBar = progressBar;
        this.importButton = importButton;
        this.onDone = onDone;
    }

    @Override
    protected Integer doInBackground() throws Exception {
        String[][] books = {
                {"IMP001", "The Pragmatic Programmer", "Andrew Hunt"},
                {"IMP002", "Design Patterns", "Gang of Four"},
                {"IMP003", "Refactoring", "Martin Fowler"},
                {"IMP004", "Head First Java", "Kathy Sierra"},
                {"IMP005", "Clean Architecture", "Robert C. Martin"},
                {"IMP006", "Introduction to Algorithms", "Thomas Cormen"},
                {"IMP007", "Code Complete", "Steve McConnell"},
                {"IMP008", "The Mythical Man-Month", "Frederick Brooks"},
                {"IMP009", "Working Effectively with Legacy Code", "Michael Feathers"},
                {"IMP010", "Java Concurrency in Practice", "Brian Goetz"}
        };
        int added = 0;
        for (int i = 0; i < books.length; i++) {
            try {
                controller.addItem("Book", books[i][0], books[i][1], books[i][2]);
                added++;
            } catch (IllegalArgumentException ignored) {
                // id already exists, skip it
            }
            Thread.sleep(400);
            publish((i + 1) * 100 / books.length);
        }
        return added;
    }

    @Override
    protected void process(List<Integer> chunks) {
        progressBar.setValue(chunks.get(chunks.size() - 1));
    }

    @Override
    protected void done() {
        importButton.setEnabled(true);
        onDone.run();
    }
}