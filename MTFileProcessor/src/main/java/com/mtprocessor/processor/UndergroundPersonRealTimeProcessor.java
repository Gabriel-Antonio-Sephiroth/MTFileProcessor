package com.mtprocessor.processor;

import com.mtprocessor.util.DateTimeUtils;
import java.util.List;

public class UndergroundPersonRealTimeProcessor extends FileProcessor {
    @Override
    protected List<String> processContent(List<String> lines, String mineCode) {
        String currentTime = DateTimeUtils.getCurrentDateTime();
        return processDataLines(lines, mineCode, currentTime);
    }
}