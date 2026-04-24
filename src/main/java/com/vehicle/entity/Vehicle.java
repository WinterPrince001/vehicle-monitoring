package com.vehicle.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 车辆实体类
 */
@Data
public class Vehicle {
    /**
     * 车辆ID
     */
    private Long id;

    /**
     * 车牌号
     */
    private String plateNumber;

    /**
     * 车辆类型
     */
    private String vehicleType;

    /**
     * 品牌
     */
    private String brand;

    /**
     * 型号
     */
    private String model;

    /**
     * 颜色
     */
    private String color;

    /**
     * 驾驶员姓名
     */
    private String driverName;

    /**
     * 驾驶员电话
     */
    private String driverPhone;

    /**
     * 车辆状态
     */
    private Integer status;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 逻辑删除标识
     */
    private Integer deleted;
}
