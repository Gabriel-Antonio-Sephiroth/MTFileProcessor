package com.mtprocessor;

import com.mtprocessor.config.ConfigReader;
import com.mtprocessor.processor.*;
import com.mtprocessor.util.FileUtils;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ApplicationDemo {

    private static final Map<String, FileProcessor> processorMap = new HashMap<>();

    // 在static块中确保CDSS映射到SensorRealTimeProcessor
    static {
        // 安全系统处理器
        processorMap.put("CDDY", new SensorInfoProcessor());
        processorMap.put("FZDY", new StationInfoProcessor());
        processorMap.put("CDSS", new SensorRealTimeProcessor()); // 使用专门的处理器
        processorMap.put("FZSS", new StationRealTimeProcessor());
        processorMap.put("TJSJ", new SensorStatisticsProcessor());
        processorMap.put("YCBJ", new SensorAlarmProcessor());

        // 人员定位系统处理器
        processorMap.put("RYQY", new AreaInfoProcessor());
        processorMap.put("RYJZ", new PersonStationInfoProcessor());
        processorMap.put("RYXX", new PersonInfoProcessor());
        processorMap.put("RYJJB", new ShiftChangeProcessor());
        processorMap.put("RYSS", new UndergroundPersonRealTimeProcessor());
        processorMap.put("RYCS", new TimeoutAlarmProcessor());
        processorMap.put("RYCY", new OvercrowdingAlarmProcessor());
        processorMap.put("RYXZ", new RestrictedAreaAlarmProcessor());
        processorMap.put("RYQJ", new PersonHelpAlarmProcessor());
        processorMap.put("JZSS", new PersonStationStatusProcessor());
    }

    public static void main(String[] args) {
        try {
            ConfigReader configReader = new ConfigReader();
            List<String> directories = configReader.readConfigFile();

            for (String directoryPath : directories) {
                processDirectory(directoryPath);
            }

            System.out.println("所有文件处理完成！");

        } catch (IOException e) {
            System.err.println("处理过程中发生错误: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void processDirectory(String directoryPath) throws IOException {
        Path dirPath = Paths.get(directoryPath);

        if (!Files.exists(dirPath) || !Files.isDirectory(dirPath)) {
            System.err.println("目录不存在或不是有效目录: " + directoryPath);
            return;
        }

        String mineCode = FileUtils.extractMineCodeFromPath(directoryPath);

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dirPath, "*.txt")) {
            for (Path filePath : stream) {
                if (Files.isRegularFile(filePath)) {
                    processSingleFile(filePath, mineCode);
                }
            }
        }
    }

    private static void processSingleFile(Path filePath, String mineCode) throws IOException {
        String fileName = filePath.getFileName().toString();
        System.out.println("正在处理文件: " + fileName);

        // 根据文件名识别文件类型
        String fileType = identifyFileType(fileName);
        FileProcessor processor = processorMap.get(fileType);

        if (processor != null) {
            processor.processFile(filePath, mineCode);
            System.out.println("文件处理完成: " + fileName);
        } else {
            System.err.println("未知文件类型: " + fileName);
        }
    }

    private static String identifyFileType(String fileName) {
        String[] parts = fileName.split("_");
        if (parts.length >= 2) {
            return parts[1];
        }
        return "UNKNOWN";
    }
}