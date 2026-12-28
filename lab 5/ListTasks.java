import java.util.*;

public class ListTasks<T> {
    private final List<T> l1;
    private final List<T> l2;

    public ListTasks(List<T> l1, List<T> l2) {
        if (l1 == null || l2 == null) {
            throw new IllegalArgumentException("Списки не могут быть null");
        }
        this.l1 = new ArrayList<>(l1);
        this.l2 = new ArrayList<>(l2);
    }

    public List<T> getCommonElements() {
        Set<T> set2 = new HashSet<>(l2);
        Set<T> resultSet = new LinkedHashSet<>();

        for (T item : l1) {
            if (set2.contains(item)) {
                resultSet.add(item);
            }
        }
        return new ArrayList<>(resultSet);
    }

    @Override
    public String toString() {
        return "ListTasks{L1=" + l1 + ", L2=" + l2 + "}";
    }
}
