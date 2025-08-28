package com.mtprocessor.util;

import java.time.format.DateTimeFormatter;

public class Constants {
    public static final String CONFIG_FILE = "config.file";
    public static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public static final DateTimeFormatter FILE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    // 安全文件类型标识
    public static final String FILE_TYPE_CDDY = "CDDY";
    public static final String FILE_TYPE_FZDY = "FZDY";
    public static final String FILE_TYPE_CDSS = "CDSS";
    public static final String FILE_TYPE_FZSS = "FZSS";
    public static final String FILE_TYPE_TJSJ = "TJSJ";
    public static final String FILE_TYPE_YCBJ = "YCBJ";

    // 人员定位系统文件类型标识
    public static final String FILE_TYPE_RYQY = "RYQY"; // 区域基本信息
    public static final String FILE_TYPE_RYJZ = "RYJZ"; // 分站基本信息
    public static final String FILE_TYPE_RYXX = "RYXX"; // 人员基本信息
    public static final String FILE_TYPE_RYJJB = "RYJJB"; // 交接班基本信息
    public static final String FILE_TYPE_RYSS = "RYSS"; // 井下人员实时数据
    public static final String FILE_TYPE_RYCS = "RYCS"; // 超时报警
    public static final String FILE_TYPE_RYCY = "RYCY"; // 超员报警
    public static final String FILE_TYPE_RYXZ = "RYXZ"; // 限制区域报警
    public static final String FILE_TYPE_RYQJ = "RYQJ"; // 人员求救
    public static final String FILE_TYPE_JZSS = "JZSS"; // 分站运行状态

    // 分隔符
    public static final String FIELD_SEPARATOR = ";";
    public static final String LINE_END_MARKER = "~";
    public static final String FILE_END_MARKER = "||";

    private Constants() {}
}

/*
安全
CDDY - 测点基本信息
FZDY - 分站基本信息
CDSS - 测点实时信息
FZSS - 分站实时信息
TJSJ - 测点统计信息
YCBJ - 测点异常信息

人员
RYQY - 区域基本信息
RYJZ - 分站基本信息
RYXX - 人员基本信息
RYJJB - 交接班基本信息
RYSS - 井下人员实时信息
RYCS - 超时报警信息
RYCY - 超员报警信息
RYXZ - 限制区域报警信息
RYQJ - 人员求救信息
JZSS - 分站运行状态信息
 */