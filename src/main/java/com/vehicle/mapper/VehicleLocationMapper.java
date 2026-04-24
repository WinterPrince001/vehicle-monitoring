package com.vehicle.mapper;

import com.vehicle.entity.VehicleLocation;
import io.lettuce.core.dynamic.annotation.Param;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface VehicleLocationMapper {
    /**
     * 插入车辆位置信息
     *
     * @param location 车辆位置实体
     * @return 影响行数
     */
    int insert(VehicleLocation location);

    /**
     * 根据车辆ID查询最新的位置信息
     *
     * @param vehicleId 车辆ID
     * @return 车辆位置实体
     */
    VehicleLocation selectLatestByVehicleId(@Param("vehicleId") Long vehicleId);

    /**
     * 查询车辆历史位置信息
     *
     * @param vehicleId 车辆ID
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return 车辆位置列表
     */
    List<VehicleLocation> selectHistory(@Param("vehicleId") Long vehicleId,
                                        @Param("startTime") String startTime,
                                        @Param("endTime") String endTime);

    /**
     * 查询所有车辆的最新位置信息
     *
     * @return 车辆位置列表
     */
    List<VehicleLocation> selectLatestAll();
}
