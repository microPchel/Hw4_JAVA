package taskTwo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTaskTwoTest {

    @TempDir
    Path tempDir;

    @Test
    void testTextFileCopy() throws IOException {
        Path source = tempDir.resolve("a.txt");
        Path target = tempDir.resolve("b.txt");

        Files.writeString(source, "Первая строка\nВторая строка", StandardCharsets.UTF_8);

        MainTaskTwo.copyFile(source, target);

        assertTrue(Files.exists(target));
        assertEquals(Files.size(source), Files.size(target));
        assertEquals(
                Files.readString(source, StandardCharsets.UTF_8),
                Files.readString(target, StandardCharsets.UTF_8)
        );
    }

    @Test
    void testBinaryFileCopy() throws IOException {
        Path source = tempDir.resolve("a.bin");
        Path target = tempDir.resolve("b.bin");

        byte[] data = new byte[5000];
        for (int i = 0; i < data.length; i++) {
            data[i] = (byte) (i % 128);
        }

        Files.write(source, data);

        MainTaskTwo.copyFile(source, target);

        assertTrue(Files.exists(target));
        assertEquals(Files.size(source), Files.size(target));
        assertArrayEquals(Files.readAllBytes(source), Files.readAllBytes(target));
    }

    @Test
    void testEmptyFileCopy() throws IOException {
        Path source = tempDir.resolve("empty.bin");
        Path target = tempDir.resolve("empty_copy.bin");

        Files.write(source, new byte[0]);

        MainTaskTwo.copyFile(source, target);

        assertTrue(Files.exists(target));
        assertEquals(0, Files.size(target));
    }

    @Test
    void testHashEquals() throws IOException, NoSuchAlgorithmException {
        Path source = tempDir.resolve("hash1.bin");
        Path target = tempDir.resolve("hash2.bin");

        byte[] data = new byte[7000];
        for (int i = 0; i < data.length; i++) {
            data[i] = (byte) ((i * 17) % 256);
        }

        Files.write(source, data);

        MainTaskTwo.copyFile(source, target);

        byte[] hash1 = sha256(Files.readAllBytes(source));
        byte[] hash2 = sha256(Files.readAllBytes(target));

        assertArrayEquals(hash1, hash2);
    }

    private byte[] sha256(byte[] data) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        return md.digest(data);
    }
}