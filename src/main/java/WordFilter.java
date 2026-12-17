import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class WordFilter {
    public static boolean isPalindrome(String line) {
        if (line == null) return false;
        String s = line.strip().toLowerCase(Locale.ROOT);
        if (s.isEmpty() || s.chars().anyMatch(Character::isWhitespace)) return false;
        int i = 0;
        int j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }

    public static List<String> filterPalindromes(List<String> lines) {
        return lines.stream().filter(WordFilter::isPalindrome).collect(Collectors.toList());
    }
}