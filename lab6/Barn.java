package Lab6;

import java.util.ArrayList;
import java.util.List;

public class Barn<T extends Comparable<T>> {
    private List<T> elements;

    public Barn() {
        elements = new ArrayList<>();
    }

    // 1️⃣ Додати елемент
    public void add(T item) {
        elements.add(item);
        System.out.println("Added: " + item);
    }

    // 2️⃣ Видалити елемент
    public void remove(T item) {
        if (elements.remove(item)) {
            System.out.println("Removed: " + item);
        } else {
            System.out.println("Item not found: " + item);
        }
    }

    // 3️⃣ Показати всі елементи
    public void showAll() {
        System.out.println("Barn contents:");
        for (T item : elements) {
            System.out.println("  " + item);
        }
    }

    // 4️⃣ Знайти максимальний елемент (для непарного варіанту)
    public T findMax() {
        if (elements.isEmpty()) return null;
        T max = elements.get(0);
        for (T item : elements) {
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }
        return max;
    }
}
