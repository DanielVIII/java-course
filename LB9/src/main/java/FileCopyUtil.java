import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class FileCopyUtil {
    public static void copy(Path src, Path dst) throws IOException {
        if (!Files.exists(src)) {
            throw new IOException("file not found: " + src);
        }
        Files.copy(src, dst, StandardCopyOption.REPLACE_EXISTING);
    }
}