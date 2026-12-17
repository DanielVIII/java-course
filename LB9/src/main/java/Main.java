import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public final class Main {
    public static void main(String[] args) throws IOException {
        Path dataDir = Paths.get("data", "v10");
        Path src = dataDir.resolve("words.txt");
        Path dst = dataDir.resolve("copy.txt");
        Path out = dataDir.resolve("output.txt");

        FileCopyUtil.copy(src, dst);
        System.out.println("файл скопирован: " + dst);

        List<String> allLines = Files.readAllLines(src, StandardCharsets.UTF_8);
        StatsCounter.Stats st = StatsCounter.count(allLines);
        System.out.println("строк: " + st.lines() + ", слов: " + st.words() + ", символов: " + st.chars());

        List<String> filtered = WordFilter.filterPalindromes(allLines);
        Files.write(out, filtered, StandardCharsets.UTF_8);
        System.out.println("палиндромов записано: " + filtered.size());

        System.out.println("txt-файлы (нерекурсивно):");
        for (Path p : DirLister.listTxtNonRecursive(dataDir)) {
            System.out.println("  " + p);
        }

        System.out.println("txt-файлы (Files.walk):");
        for (Path p : DirLister.listTxtWalk(dataDir)) {
            System.out.println("  " + p);
        }
    }
}