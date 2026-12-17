import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class MainTest {

    @Test
    void palindromeDetection() {
        // Было Main.isPalindrome, стало WordFilter.isPalindrome
        assertTrue(WordFilter.isPalindrome("level"));
        assertTrue(WordFilter.isPalindrome("Level"));
        assertTrue(WordFilter.isPalindrome("radar"));
        assertFalse(WordFilter.isPalindrome("java"));
        assertFalse(WordFilter.isPalindrome("two words"));
        assertFalse(WordFilter.isPalindrome(""));
        assertFalse(WordFilter.isPalindrome(null));
    }

    @Test
    void filterKeepsOnlyPalindromes() {
        List<String> in = List.of("level", "java", "radar", "hello");
        // Было Main.filterPalindromes, стало WordFilter.filterPalindromes
        assertEquals(List.of("level", "radar"), WordFilter.filterPalindromes(in));
    }

    @Test
    void statsCountsLinesWordsChars() {
        // Было Main.Stats и Main.stats, стало StatsCounter.Stats и StatsCounter.count
        StatsCounter.Stats s = StatsCounter.count(List.of("one two", "three"));
        assertEquals(2, s.lines());
        assertEquals(3, s.words());
        assertEquals("one two".length() + "three".length(), s.chars());
    }

    @Test
    void copyThrowsWhenSourceMissing(@TempDir Path dir) {
        Path missing = dir.resolve("nope.txt");
        Path dst = dir.resolve("out.txt");
        // Было Main.copy, стало FileCopyUtil.copy
        assertThrows(IOException.class, () -> FileCopyUtil.copy(missing, dst));
    }

    @Test
    void copyWorksAndListsTxt(@TempDir Path dir) throws IOException {
        Path src = dir.resolve("a.txt");
        Files.writeString(src, "level");
        Path dst = dir.resolve("b.txt");
        // Было Main.copy, стало FileCopyUtil.copy
        FileCopyUtil.copy(src, dst);
        assertTrue(Files.exists(dst));

        Files.writeString(dir.resolve("c.md"), "skip");
        // Было Main.listTxtNonRecursive, стало DirLister.listTxtNonRecursive
        List<Path> txt = DirLister.listTxtNonRecursive(dir);
        assertTrue(txt.stream().anyMatch(p -> p.getFileName().toString().equals("a.txt")));
        assertTrue(txt.stream().noneMatch(p -> p.getFileName().toString().endsWith(".md")));
    }
}