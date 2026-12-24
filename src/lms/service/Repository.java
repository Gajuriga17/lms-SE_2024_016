package lms.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class Repository<T> {

    private final List<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    public boolean remove(T item) {
        return items.remove(item);
    }

    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    public Optional<T> find(Predicate<T> condition) {
        return items.stream()
                .filter(condition)
                .findFirst();
    }

    public int size() {
        return items.size();
    }
}