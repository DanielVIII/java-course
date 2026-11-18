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
        assertTrue(Main.isPalindrome("level"));
        assertTrue(Main.isPalindrome("Level"));
        assertTrue(Main.isPalindrome("radar"));
        assertFalse(Main.isPalindrome("java"));
        assertFalse(Main.isPalindrome("two words"));
        assertFalse(Main.isPalindrome(""));
        assertFalse(Main.isPalindrome(null));
    }

    @Test
    void filterKeepsOnlyPalindromes() {
        List<String> in = List.of("level", "java", "radar", "hello");
        assertEquals(List.of("level", "radar"), Main.filterPalindromes(in));
    }

    @Test
    void statsCountsLinesWordsChars() {
        Main.Stats s = Main.stats(List.of("one two", "three"));
        assertEquals(2, s.lines());
        assertEquals(3, s.words());
        assertEquals("one two".length() + "three".length(), s.chars());
    }

    @Test
    void copyThrowsWhenSourceMissing(@TempDir Path dir) {
        Path missing = dir.resolve("nope.txt");
        Path dst = dir.resolve("out.txt");
        assertThrows(IOException.class, () -> Main.copy(missing, dst));
    }

    @Test
    void copyWorksAndListsTxt(@TempDir Path dir) throws IOException {
        Path src = dir.resolve("a.txt");
        Files.writeString(src, "level");
        Path dst = dir.resolve("b.txt");
        Main.copy(src, dst);
        assertTrue(Files.exists(dst));

        Files.writeString(dir.resolve("c.md"), "skip");
        List<Path> txt = Main.listTxtNonRecursive(dir);
        assertTrue(txt.stream().anyMatch(p -> p.getFileName().toString().equals("a.txt")));
        assertTrue(txt.stream().noneMatch(p -> p.getFileName().toString().endsWith(".md")));
    }
}