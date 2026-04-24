package com.vehicle.service;

import com.vehicle.entity.Vehicle;

import java.util.List;

public interface VehicleService {
    /**
     * 添加车辆
     * @param vehicle 车辆信息
     * @return 是否添加成功
     */
    boolean addVehicle(Vehicle vehicle);

    /**
     * 更新车辆信息
     * @param vehicle 车辆信息
     * @return 是否更新成功
     */
    boolean updateVehicle(Vehicle vehicle);

    /**
     * 删除车辆
     * @param id 车辆ID
     * @return 是否删除成功
     */
    boolean deleteVehicle(Long id);

    /**
     * 根据ID获取车辆信息
     * @param id 车辆ID
     * @return 车辆信息
     */
    Vehicle getVehicleById(Long id);

    /**
     * 分页查询车辆列表
     * @param plateNumber 车牌号（模糊查询）
     * @param status 车辆状态
     * @return 车辆列表
     */
    List<Vehicle> listVehicles(String plateNumber, Integer status);

    /**
     * 获取所有车辆列表
     * @return 车辆列表
     */
    List<Vehicle> getAllVehicles();

    /**
     * 更新车辆状态
     * @param id 车辆ID
     * @param status 新状态
     * @return 是否更新成功
     */
    boolean updateStatus(Long id, Integer status);
}
