package com.vehicle.mapper;

import com.vehicle.entity.Vehicle;
import io.lettuce.core.dynamic.annotation.Param;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface VehicleMapper {

    /**
     * 插入车辆信息
     *
     * @param vehicle 车辆实体对象
     * @return 影响行数
     */
    int insert(Vehicle vehicle);

    /**
     * 更新车辆信息
     *
     * @param vehicle 车辆实体对象
     * @return 影响行数
     */
    int update(Vehicle vehicle);

    /**
     * 根据ID删除车辆信息
     *
     * @param id 车辆ID
     * @return 影响行数
     */
    int deleteById(@Param("id") Long id);

    /**
     * 根据ID查询车辆信息
     *
     * @param id 车辆ID
     * @return 车辆实体对象
     */
    Vehicle selectById(@Param("id") Long id);

    /**
     * 条件查询车辆列表
     *
     * @param plateNumber 车牌号（可选）
     * @param status      状态（可选）
     * @return 车辆列表
     */
    List<Vehicle> selectList(@Param("plateNumber") String plateNumber,
                             @Param("status") Integer status);

    /**
     * 查询所有车辆信息
     *
     * @return 车辆列表
     */
    List<Vehicle> selectAll();

    /**
     * 更新车辆状态
     *
     * @param id     车辆ID
     * @param status 新状态
     * @return 影响行数
     */
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
}
