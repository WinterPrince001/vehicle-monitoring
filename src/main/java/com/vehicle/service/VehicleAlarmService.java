package com.vehicle.service;

import com.vehicle.entity.VehicleAlarm;

import java.util.List;

public interface VehicleAlarmService {

    /**
     * 添加车辆报警记录
     *
     * @param alarm 报警信息
     * @return 是否添加成功
     */
    boolean addAlarm(VehicleAlarm alarm);

    /**
     * 处理指定ID的报警记录
     *
     * @param id 报警记录ID
     * @return 是否处理成功
     */
    boolean handleAlarm(Long id);

    /**
     * 查询车辆报警列表
     *
     * @param vehicleId 车辆ID
     * @param alarmType 报警类型
     * @param status    状态
     * @return 报警记录列表
     */
    List<VehicleAlarm> listAlarms(Long vehicleId, String alarmType, Integer status);

    /**
     * 获取所有未处理的报警记录
     *
     * @return 未处理报警记录列表
     */
    List<VehicleAlarm> getUnhandledAlarms();
}
