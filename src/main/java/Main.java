import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class Main {

    public static void copy(Path src, Path dst) throws IOException {
        if (!Files.exists(src)) {
            throw new IOException("file not found: " + src);
        }
        Files.copy(src, dst, StandardCopyOption.REPLACE_EXISTING);
    }

    public static boolean isPalindrome(String line) {
        if (line == null) {
            return false;
        }
        String s = line.strip().toLowerCase(Locale.ROOT);
        if (s.isEmpty() || s.chars().anyMatch(Character::isWhitespace)) {
            return false;
        }
        int i = 0;
        int j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static List<String> filterPalindromes(List<String> lines) {
        return lines.stream().filter(Main::isPalindrome).collect(Collectors.toList());
    }

    public static Stats stats(List<String> lines) {
        int linesCount = lines.size();
        int words = 0;
        int chars = 0;
        for (String line : lines) {
            chars += line.length();
            String trimmed = line.strip();
            if (!trimmed.isEmpty()) {
                words += trimmed.split("\\s+").length;
            }
        }
        return new Stats(linesCount, words, chars);
    }

    public static List<Path> listTxtNonRecursive(Path dir) throws IOException {
        try (Stream<Path> stream = Files.list(dir)) {
            return stream.filter(Files::isRegularFile)
                         .filter(p -> p.getFileName()
                                       .toString()
                                       .toLowerCase(Locale.ROOT)
                                       .endsWith(".txt"))
                         .sorted()
                         .collect(Collectors.toList());
        }
    }

    public static List<Path> listTxtWalk(Path dir) throws IOException {
        try (Stream<Path> stream = Files.walk(dir)) {
            return stream.filter(Files::isRegularFile)
                         .filter(p -> p.getFileName()
                                       .toString()
                                       .toLowerCase(Locale.ROOT)
                                       .endsWith(".txt"))
                         .sorted()
                         .collect(Collectors.toList());
        }
    }

    public record Stats(int lines, int words, int chars) {

    }

    public static void main(String[] args) throws IOException {
        Path dataDir = Paths.get("data", "v10");
        Path src = dataDir.resolve("words.txt");
        Path dst = dataDir.resolve("copy.txt");
        Path out = dataDir.resolve("output.txt");

        copy(src, dst);
        System.out.println("файл скопирован: " + dst);

        List<String> allLines = Files.readAllLines(src, StandardCharsets.UTF_8);
        Stats st = stats(allLines);
        System.out.println("строк: " + st.lines() + ", слов: " + st.words() + ", символов: " + st.chars());

        List<String> filtered = filterPalindromes(allLines);
        Files.write(out, filtered, StandardCharsets.UTF_8);
        System.out.println("палиндромов записано: " + filtered.size());

        System.out.println("txt-файлы (нерекурсивно):");
        for (Path p : listTxtNonRecursive(dataDir)) {
            System.out.println("  " + p);
        }

        System.out.println("txt-файлы (Files.walk):");
        for (Path p : listTxtWalk(dataDir)) {
            System.out.println("  " + p);
        }
    }
}