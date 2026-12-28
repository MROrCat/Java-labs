import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class ExamTask {
    private final Path filePath;

    public ExamTask(String fileName) {
        if (fileName == null || fileName.isBlank()) {
            throw new IllegalArgumentException("Имя файла не может быть пустым");
        }
        this.filePath = Path.of(fileName);
    }

    public void solve() {
        // Ключ: балл (по убыванию), Значение: список "Фамилия Имя" учеников школы №50
        TreeMap<Integer, List<String>> scoreGroups = new TreeMap<>(Collections.reverseOrder());

        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            String firstLine = reader.readLine();
            if (firstLine == null) {
                throw new IllegalArgumentException("Файл пуст");
            }
            int n = Integer.parseInt(firstLine.trim());

            for (int i = 0; i < n; i++) {
                String line = reader.readLine();
                if (line == null || line.isBlank()) continue;

                String[] parts = line.trim().split("\\s+");
                if (parts.length != 4) {
                    throw new IllegalArgumentException("Неверный формат строки: " + line);
                }

                String fullName = parts[0] + " " + parts[1];
                int school = Integer.parseInt(parts[2]);
                int score = Integer.parseInt(parts[3]);

                if (school < 1 || school > 99 || score < 1 || score > 100) {
                    throw new IllegalArgumentException("Некорректные данные в строке: " + line);
                }

                if (school == 50) {
                    scoreGroups.computeIfAbsent(score, k -> new ArrayList<>()).add(fullName);
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return;
        }

        if (scoreGroups.isEmpty()) {
            System.out.println("Ученики школы №50 не найдены.");
            return;
        }

        Iterator<Map.Entry<Integer, List<String>>> it = scoreGroups.entrySet().iterator();
        List<String> firstPlace = it.next().getValue();

        if (firstPlace.size() > 2) {
            System.out.println(firstPlace.size());
        } else if (firstPlace.size() == 2) {
            firstPlace.forEach(System.out::println);
        } else {
            // Первый балл набрал 1 человек
            System.out.println(firstPlace.get(0));
            if (it.hasNext()) {
                List<String> secondPlace = it.next().getValue();
                if (secondPlace.size() == 1) {
                    System.out.println(secondPlace.get(0));
                }
            }
        }
    }

    @Override
    public String toString() {
        return "ExamTask{filePath=" + filePath + "}";
    }
}
