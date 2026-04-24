package com.vehicle.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class LocationReportDTO {
    private Long vehicleId;
    private BigDecimal longitude;
    private BigDecimal latitude;
    private BigDecimal speed;
    private Integer direction;

    // 可以添加额外的上报信息
    private String deviceId;       // 设备ID
    private Integer signal;        // 信号强度
    private BigDecimal battery;    // 电量
}
