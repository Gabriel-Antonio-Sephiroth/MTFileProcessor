package com.mtprocessor.processor;

import com.mtprocessor.util.Constants;
import com.mtprocessor.util.DateTimeUtils;
import com.mtprocessor.util.FileUtils;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public abstract class FileProcessor {

    public void processFile(Path filePath, String mineCode) throws IOException {
        List<String> lines = FileUtils.readAllLines(filePath);
        List<String> processedLines = processContent(lines, mineCode);

        String newFileName = FileUtils.generateNewFileName(filePath.getFileName().toString());
        Path newFilePath = filePath.resolveSibling(newFileName);

        FileUtils.writeAllLines(newFilePath, processedLines);
    }

    protected abstract List<String> processContent(List<String> lines, String mineCode);

    // 添加 processDataLines 方法到父类
    protected List<String> processDataLines(List<String> lines, String mineCode, String currentTime) {
        List<String> processedLines = new ArrayList<>();

        if (lines.isEmpty()) {
            return processedLines;
        }

        // 通用处理逻辑：第一行是文件头，后面是数据行
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).trim();

            // 跳过空行和文件结束标记
            if (line.isEmpty() || line.equals(Constants.FILE_END_MARKER)) {
                continue;
            }

            // 处理数据行（移除行尾的~，添加前缀，再加回~）
            if (line.endsWith(Constants.LINE_END_MARKER)) {
                String dataLine = line.substring(0, line.length() - 1);
                String processedLine = mineCode + Constants.FIELD_SEPARATOR +
                        currentTime + Constants.FIELD_SEPARATOR +
                        dataLine + Constants.LINE_END_MARKER;
                processedLines.add(processedLine);
            } else {
                // 对于没有~结尾的行，直接添加
                String processedLine = mineCode + Constants.FIELD_SEPARATOR +
                        currentTime + Constants.FIELD_SEPARATOR +
                        line;
                processedLines.add(processedLine);
            }
        }

        return processedLines;
    }

    // 添加专门处理CDSS格式的方法
    protected List<String> processCDSSContent(List<String> lines, String mineCode, String currentTime) {
        List<String> processedLines = new ArrayList<>();

        if (lines.isEmpty()) {
            return processedLines;
        }

        // CDSS文件格式：整个文件内容在一行中，用~分隔不同部分
        String fullContent = lines.get(0);
        String[] sections = fullContent.split(Constants.LINE_END_MARKER);

        // 第一个section是文件头，跳过
        for (int i = 1; i < sections.length; i++) {
            String section = sections[i].trim();

            if (section.equals(Constants.FILE_END_MARKER)) {
                break;
            }

            if (!section.isEmpty()) {
                String processedLine = mineCode + Constants.FIELD_SEPARATOR +
                        currentTime + Constants.FIELD_SEPARATOR +
                        section + Constants.LINE_END_MARKER;
                processedLines.add(processedLine);
            }
        }

        return processedLines;
    }
}