package com.vehicle.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 车辆报警实体类
 */
@Data
public class VehicleAlarm {
    /**
     * 报警ID
     */
    private Long id;

    /**
     * 车辆ID
     */
    private Long vehicleId;

    /**
     * 报警类型
     */
    private String alarmType;

    /**
     * 报警内容
     */
    private String alarmContent;

    /**
     * 报警时间
     */
    private LocalDateTime alarmTime;

    /**
     * 处理状态
     */
    private Integer status;

    /**
     * 处理时间
     */
    private LocalDateTime handleTime;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
