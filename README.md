## 平朔入湖项目——MT文件解析(人员定位、安全监控)

##### 设计思路

解析文件目标：

​	各个mt文件通过syncthing传输到项目部署服务器，所有mt文件存放路径为 "类型/矿单位/时间/信息表"，路径放在config.file中，通过inotify+sync自动化监控传输变化并修改config.file内的目录，程序读取各个路径下的所有mt文件，`剔除文件头，文件体中每条数据前添加两个字段 "单位编码和时间"，输出到新文件中`

```
model安全6张，人员10张
项目结构(只有安全)：
src/
└── main/
    ├── java/
    │   └── com/
    │       └── mtprocessor/
    │           ├── ApplicationDemo.java
    │           ├── config/
    │           │   └── ConfigReader.java
    │           ├── model/
    │           │   ├── BaseDataModel.java
    │           │   ├── SensorBasicInfo.java
    │           │   ├── StationBasicInfo.java
    │           │   ├── SensorRealTimeData.java
    │           │   ├── StationRealTimeData.java
    │           │   ├── SensorStatisticsData.java
    │           │   └── SensorExceptionData.java
    │           ├── processor/
    │           │   ├── FileProcessor.java
    │           │   ├── SensorInfoProcessor.java
    │           │   ├── StationInfoProcessor.java
    │           │   ├── SensorRealTimeProcessor.java
    │           │   ├── StationRealTimeProcessor.java
    │           │   ├── SensorStatisticsProcessor.java
    │           │   └── SensorAlarmProcessor.java
    │           └── util/
    │               ├── FileUtils.java
    │               ├── DateTimeUtils.java
    │               └── Constants.java
    └── resources/
        └── config.file
```

##### 待修改内容

1.修改文件读取路径方式

2.修改获取单位编码方式

3.修改文件输出位置
