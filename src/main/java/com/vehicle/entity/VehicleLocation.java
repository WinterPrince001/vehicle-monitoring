package com.vehicle.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 车辆位置实体类
 */
@Data
public class VehicleLocation {
    /**
     * 位置ID
     */
    private Long id;

    /**
     * 车辆ID
     */
    private Long vehicleId;

    /**
     * 经度
     */
    private BigDecimal longitude;

    /**
     * 纬度
     */
    private BigDecimal latitude;

    /**
     * 速度
     */
    private BigDecimal speed;

    /**
     * 方向角
     */
    private Integer direction;

    /**
     * 定位时间
     */
    private LocalDateTime locationTime;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
