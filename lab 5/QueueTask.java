import java.util.*;

public class QueueTask<T> {
    private final Queue<T> queue;

    public QueueTask(Collection<T> elements) {
        if (elements == null) {
            throw new IllegalArgumentException("Коллекция не может быть null");
        }
        this.queue = new ArrayDeque<>(elements);
    }

    public boolean isSegmentEqual(int i, int j) {
        if (i < 0 || j >= queue.size() || i >= j) {
            throw new IllegalArgumentException(
                    "Некорректные индексы: нужно 0 <= i < j < " + queue.size()
            );
        }

        int index = 0;
        T reference = null;
        boolean allEqual = true;

        // Проходим по всей очереди, сохраняя ее исходное состояние
        int size = queue.size();
        for (int k = 0; k < size; k++) {
            T current = queue.poll();
            if (index == i) {
                reference = current;
            } else if (index > i && index <= j) {
                if (!Objects.equals(reference, current)) {
                    allEqual = false;
                }
            }
            queue.offer(current);
            index++;
        }

        return allEqual;
    }

    @Override
    public String toString() {
        return "QueueTask{queue=" + queue + "}";
    }
}
