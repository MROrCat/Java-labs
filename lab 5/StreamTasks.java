import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamTasks {
    private final Path peopleFilePath;

    public StreamTasks(String fileName) {
        if (fileName == null || fileName.isBlank()) {
            throw new IllegalArgumentException("Имя файла не может быть пустым");
        }
        this.peopleFilePath = Path.of(fileName);
    }

    // Задача 7.1
    public Polyline buildPolyline(List<Point> points) {
        if (points == null) {
            throw new IllegalArgumentException("Список точек не может быть null");
        }
        Point[] processed = points.stream()
                .distinct()
                .sorted(Comparator.comparingInt(Point::getX))
                .map(p -> new Point(p.getX(), Math.abs(p.getY())))
                .toArray(Point[]::new);

        return new Polyline(processed);
    }

    // Задача 7.2
    public Map<Integer, List<String>> groupPeopleByNumber() {
        try (Stream<String> lines = Files.lines(peopleFilePath)) {
            return lines
                    .filter(line -> !line.isBlank() && line.contains(":"))
                    .map(line -> line.split(":", 2))
                    .filter(parts -> !parts[0].isBlank() && !parts[1].isBlank())
                    .collect(Collectors.groupingBy(
                            parts -> Integer.parseInt(parts[1].trim()),
                            Collectors.mapping(
                                    parts -> formatName(parts[0].trim()),
                                    Collectors.toList()
                            )
                    ));
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return Collections.emptyMap();
        }
    }

    private String formatName(String rawName) {
        String lower = rawName.toLowerCase();
        return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
    }

    @Override
    public String toString() {
        return "StreamTasks{peopleFilePath=" + peopleFilePath + "}";
    }
}
