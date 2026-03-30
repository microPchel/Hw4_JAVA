package taskTwo;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;

public class MainTaskTwo {

    public static void copyFile(Path sourcePath, Path targetPath) throws IOException {
        try (
                FileInputStream fis = new FileInputStream(sourcePath.toFile());
                FileOutputStream fos = new FileOutputStream(targetPath.toFile());
                FileChannel sourceChannel = fis.getChannel();
                FileChannel targetChannel = fos.getChannel()
        ) {
            ByteBuffer buffer = ByteBuffer.allocate(1024);

            while (sourceChannel.read(buffer) != -1) {
                buffer.flip();

                while (buffer.hasRemaining()) {
                    targetChannel.write(buffer);
                }

                buffer.clear();
            }
        }
    }

    public static void main(String[] args) {
        Path source = Path.of("text.txt");
        Path target = Path.of("copy.txt");

        try {
            copyFile(source, target);
            System.out.println("Копирование завершено.");
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}