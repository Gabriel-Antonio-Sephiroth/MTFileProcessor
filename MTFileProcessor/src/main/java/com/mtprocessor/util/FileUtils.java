package com.mtprocessor.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileUtils {
    public static List<String> readAllLines(Path filePath) throws IOException {
        return Files.readAllLines(filePath, java.nio.charset.StandardCharsets.UTF_8);
    }

    public static void writeAllLines(Path filePath, List<String> lines) throws IOException {
        Files.write(filePath, lines, java.nio.charset.StandardCharsets.UTF_8);
    }

    public static String extractMineCodeFromPath(String directoryPath) {
        String[] pathParts = directoryPath.split("/");
        if (pathParts.length >= 2) {
            return pathParts[pathParts.length - 2];
        }
        return "UNKNOWN";
    }

    public static String generateNewFileName(String originalFileName) {
        return "processed_" + originalFileName;
    }
}