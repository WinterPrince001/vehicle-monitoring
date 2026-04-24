package com.vehicle.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AlarmDTO {
    private Long id;
    private Long vehicleId;
    private String plateNumber;         // 车牌号(从vehicle表聚合)
    private String driverName;          // 驾驶员(从vehicle表聚合)
    private String alarmType;
    private String alarmTypeText;       // 告警类型文本
    private String alarmContent;
    private LocalDateTime alarmTime;
    private String alarmTimeText;       // 格式化时间
    private Integer status;
    private String statusText;          // 状态文本
    private LocalDateTime handleTime;

    public String getAlarmTypeText() {
        if ("SPEED".equals(alarmType)) return "超速告警";
        if ("AREA".equals(alarmType)) return "区域异常";
        if ("OFFLINE".equals(alarmType)) return "离线告警";
        return "其他告警";
    }

    public String getStatusText() {
        return status != null && status == 1 ? "已处理" : "未处理";
    }
}
