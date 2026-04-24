package com.vehicle.service;

import com.vehicle.entity.VehicleLocation;

import java.util.List;

public interface VehicleLocationService {
    /**
     * 添加车辆位置信息
     *
     * @param location 车辆位置对象
     * @return 是否添加成功
     */
    boolean addLocation(VehicleLocation location);

    /**
     * 获取指定车辆的最新位置信息
     *
     * @param vehicleId 车辆ID
     * @return 最新的位置信息，若不存在则返回null
     */
    VehicleLocation getLatestLocation(Long vehicleId);

    /**
     * 获取指定车辆在时间范围内的历史位置信息
     *
     * @param vehicleId 车辆ID
     * @param startTime 开始时间 (格式建议: yyyy-MM-dd HH:mm:ss)
     * @param endTime   结束时间 (格式建议: yyyy-MM-dd HH:mm:ss)
     * @return 历史位置列表
     */
    List<VehicleLocation> getHistoryLocations(Long vehicleId, String startTime, String endTime);

    /**
     * 获取所有车辆的最新位置信息
     *
     * @return 所有车辆最新位置列表
     */
    List<VehicleLocation> getLatestAllLocations();
}
