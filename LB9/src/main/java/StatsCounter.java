import java.util.List;

public class StatsCounter {
    public record Stats(int lines, int words, int chars) {}

    public static Stats count(List<String> lines) {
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
}