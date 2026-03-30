package taskOne;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTaskOneTest {

    @TempDir
    Path tempDir;

    @Test
    void testSeveralLines() throws IOException {
        Path input = tempDir.resolve("in.txt");
        Path output = tempDir.resolve("out.txt");

        Files.writeString(input,
                "Hello\n\nJava\nПривет",
                StandardCharsets.UTF_8);

        MainTaskOne.reverseFileLines(input, output);

        List<String> result = Files.readAllLines(output, StandardCharsets.UTF_8);

        assertEquals(List.of("olleH", "", "avaJ", "тевирП"), result);
    }

    @Test
    void testEmptyFile() throws IOException {
        Path input = tempDir.resolve("empty.txt");
        Path output = tempDir.resolve("empty_out.txt");

        Files.writeString(input, "", StandardCharsets.UTF_8);

        MainTaskOne.reverseFileLines(input, output);

        assertTrue(Files.exists(output));
        assertEquals("", Files.readString(output, StandardCharsets.UTF_8));
    }

    @Test
    void testOneLine() throws IOException {
        Path input = tempDir.resolve("one.txt");
        Path output = tempDir.resolve("one_out.txt");

        Files.writeString(input, "abcdef", StandardCharsets.UTF_8);

        MainTaskOne.reverseFileLines(input, output);

        List<String> result = Files.readAllLines(output, StandardCharsets.UTF_8);
        assertEquals(List.of("fedcba"), result);
    }
}