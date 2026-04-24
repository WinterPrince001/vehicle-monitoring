package com.vehicle.mapper;

import com.vehicle.entity.VehicleAlarm;
import io.lettuce.core.dynamic.annotation.Param;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface VehicleAlarmMapper {
    /**
     * 插入车辆报警记录
     *
     * @param alarm 车辆报警对象
     * @return 影响行数
     */
    int insert(VehicleAlarm alarm);

    /**
     * 更新报警状态
     *
     * @param id     报警ID
     * @param status 新状态
     * @return 影响行数
     */
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);

    /**
     * 根据条件查询车辆报警列表
     *
     * @param vehicleId 车辆ID
     * @param alarmType 报警类型
     * @param status    状态
     * @return 车辆报警列表
     */
    List<VehicleAlarm> selectList(@Param("vehicleId") Long vehicleId,
                                  @Param("alarmType") String alarmType,
                                  @Param("status") Integer status);

    /**
     * 查询未处理的报警记录
     *
     * @return 未处理的车辆报警列表
     */
    List<VehicleAlarm> selectUnhandled();
}
