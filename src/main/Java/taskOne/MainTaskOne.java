package taskOne;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

public class MainTaskOne {

    public static void reverseFileLines(Path inputPath, Path outputPath) throws IOException {
        try (
                BufferedReader br = new BufferedReader(
                        new InputStreamReader(new FileInputStream(inputPath.toFile()), StandardCharsets.UTF_8)
                );
                BufferedWriter bw = new BufferedWriter(
                        new OutputStreamWriter(new FileOutputStream(outputPath.toFile()), StandardCharsets.UTF_8)
                )
        ) {
            String line;

            while ((line = br.readLine()) != null) {
                String reversedLine = new StringBuilder(line).reverse().toString();
                bw.write(reversedLine);
                bw.newLine();
            }
        }
    }

    public static void main(String[] args) {
        Path input = Path.of("text.txt");
        Path output = Path.of("output.txt");

        try {
            reverseFileLines(input, output);
            System.out.println("Готово. Файл обработан.");
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}