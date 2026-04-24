package com.vehicle.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class VehicleLocationDTO {
    private Long vehicleId;
    private String plateNumber;
    private String driverName;
    private String vehicleType;

    // 位置信息
    private BigDecimal longitude;
    private BigDecimal latitude;
    private BigDecimal speed;
    private Integer direction;
    private LocalDateTime locationTime;

    // 状态信息
    private Integer status;              // 车辆在线状态
    private Integer alarmCount;          // 未处理告警数量
}
