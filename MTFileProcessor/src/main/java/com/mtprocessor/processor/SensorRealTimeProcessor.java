package com.mtprocessor.processor;

import com.mtprocessor.util.DateTimeUtils;
import java.util.List;

public class SensorRealTimeProcessor extends FileProcessor {
    @Override
    protected List<String> processContent(List<String> lines, String mineCode) {
        String currentTime = DateTimeUtils.getCurrentDateTime();
        return processCDSSContent(lines, mineCode, currentTime);
    }
}