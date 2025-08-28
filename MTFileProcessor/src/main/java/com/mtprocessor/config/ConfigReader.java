package com.mtprocessor.config;

import com.mtprocessor.util.Constants;
import com.mtprocessor.util.FileUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class ConfigReader {
    public List<String> readConfigFile() throws IOException {
        List<String> directories = new ArrayList<>();

        // 使用类加载器从resources目录读取配置文件
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(Constants.CONFIG_FILE);
        if (inputStream == null) {
            throw new IOException("配置文件 " + Constants.CONFIG_FILE + " 在resources目录中不存在");
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    directories.add(line.trim());
                }
            }
        }

        return directories;
    }
}