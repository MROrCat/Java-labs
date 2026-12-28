import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class SetTask {
    private static final Set<Character> DEAF_CONSONANTS = Set.of(
            'к', 'п', 'с', 'т', 'ф', 'х', 'ц', 'ч', 'ш', 'щ'
    );
    private final Path filePath;

    public SetTask(String fileName) {
        if (fileName == null || fileName.isBlank()) {
            throw new IllegalArgumentException("Имя файла не может быть пустым");
        }
        this.filePath = Path.of(fileName);
    }

    public Set<Character> findDeafConsonantsInOddWords() {
        String content;
        try {
            content = Files.readString(filePath);
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return Collections.emptySet();
        }

        // Разбиваем текст на слова (только русские и латинские буквы)
        String[] words = content.toLowerCase().split("[^а-яёa-z]+");
        Set<Character> commonDeaf = null;
        int wordNumber = 0;

        for (String word : words) {
            if (word.isEmpty()) continue;
            wordNumber++;

            // Берем только нечетные слова (1-е, 3-е, 5-е...)
            if (wordNumber % 2 != 0) {
                Set<Character> currentWordDeaf = new HashSet<>();
                for (char ch : word.toCharArray()) {
                    if (DEAF_CONSONANTS.contains(ch)) {
                        currentWordDeaf.add(ch);
                    }
                }

                if (commonDeaf == null) {
                    commonDeaf = new TreeSet<>(currentWordDeaf);
                } else {
                    commonDeaf.retainAll(currentWordDeaf); // пересечение
                }
            }
        }

        return commonDeaf == null ? Collections.emptySet() : commonDeaf;
    }

    @Override
    public String toString() {
        return "SetTask{filePath=" + filePath + "}";
    }
}
