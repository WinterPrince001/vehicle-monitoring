package com.vehicle.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class VehicleDTO {
    private Long id;
    private String plateNumber;
    private String vehicleType;
    private String brand;
    private String model;
    private String color;
    private String driverName;
    private String driverPhone;
    private Integer status;
    private String statusText;          // 状态文字(在线/离线)

    // 最新位置信息(从vehicle_location表聚合)
    private BigDecimal longitude;
    private BigDecimal latitude;
    private BigDecimal speed;
    private Integer direction;
    private LocalDateTime locationTime;

    // 格式化后的位置信息
    private String speedText;           // 速度文本(如: 60km/h)
    private String directionText;       // 方向文本(如: 东/南/西/北)
    private String locationTimeText;    // 格式化时间(如: 3分钟前)

    public String getStatusText() {
        return status != null && status == 1 ? "在线" : "离线";
    }

    public String getSpeedText() {
        if (speed != null) {
            return speed + " km/h";
        }
        return "0 km/h";
    }

    public String getDirectionText() {
        if (direction == null) return "未知";
        if (direction >= 337.5 || direction < 22.5) return "北";
        if (direction >= 22.5 && direction < 67.5) return "东北";
        if (direction >= 67.5 && direction < 112.5) return "东";
        if (direction >= 112.5 && direction < 157.5) return "东南";
        if (direction >= 157.5 && direction < 202.5) return "南";
        if (direction >= 202.5 && direction < 247.5) return "西南";
        if (direction >= 247.5 && direction < 292.5) return "西";
        return "西北";
    }
}
