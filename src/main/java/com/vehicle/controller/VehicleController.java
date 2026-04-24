package com.vehicle.controller;

import com.vehicle.common.RedisUtil;
import com.vehicle.common.Result;
import com.vehicle.dto.VehicleDTO;
import com.vehicle.entity.Vehicle;
import com.vehicle.entity.VehicleLocation;
import com.vehicle.service.VehicleLocationService;
import com.vehicle.service.VehicleService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/vehicle")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @Autowired
    private VehicleLocationService locationService;

    @Autowired
    private RedisUtil redisUtil;

    private static final String VEHICLE_DETAIL_PREFIX = "vehicle:detail:";
    private static final String VEHICLE_LIST_KEY = "vehicle:list:all";
    private static final long CACHE_TIMEOUT = 300; // 5分钟


    // 新增车辆
    @PostMapping("/add")
    public Result<String> addVehicle(@RequestBody Vehicle vehicle) {
        if (vehicle.getPlateNumber() == null || vehicle.getPlateNumber().isEmpty()) {
            return Result.error("车牌号不能为空");
        }
        boolean success = vehicleService.addVehicle(vehicle);
        if (success) {
            // 清除列表缓存
            redisUtil.delete(VEHICLE_LIST_KEY);
            return Result.success("添加成功");
        }
        return Result.error("添加失败");
    }

    // 修改车辆信息
    @PutMapping("/update")
    public Result<String> updateVehicle(@RequestBody Vehicle vehicle) {
        if (vehicle.getId() == null) {
            return Result.error("车辆ID不能为空");
        }
        boolean success = vehicleService.updateVehicle(vehicle);
        if (success) {
            // 清除详情和列表缓存
            redisUtil.delete(VEHICLE_DETAIL_PREFIX + vehicle.getId());
            redisUtil.delete(VEHICLE_LIST_KEY);
            return Result.success("修改成功");
        }
        return Result.error("修改失败");
    }

    // 删除车辆
    @DeleteMapping("/delete/{id}")
    public Result<String> deleteVehicle(@PathVariable Long id) {
        boolean success = vehicleService.deleteVehicle(id);
        if (success) {
            redisUtil.delete(VEHICLE_DETAIL_PREFIX + id);
            redisUtil.delete(VEHICLE_LIST_KEY);
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    // 查询车辆详情
    @GetMapping("/detail/{id}")
    public Result<Vehicle> getVehicleDetail(@PathVariable Long id) {
        // 先从Redis获取
        String key = VEHICLE_DETAIL_PREFIX + id;
        if (redisUtil.hasKey(key)) {
            Vehicle vehicle = (Vehicle) redisUtil.get(key);
            return Result.success(vehicle);
        }

        Vehicle vehicle = vehicleService.getVehicleById(id);
        if (vehicle != null) {
            redisUtil.set(key, vehicle, CACHE_TIMEOUT);
            return Result.success(vehicle);
        }
        return Result.error("车辆不存在");
    }

    // 查询车辆列表
    @GetMapping("/list")
    public Result<List<Vehicle>> listVehicles(
            @RequestParam(required = false) String plateNumber,
            @RequestParam(required = false) Integer status) {
        // 只有无条件查询时才用缓存
        if (plateNumber == null && status == null) {
            if (redisUtil.hasKey(VEHICLE_LIST_KEY)) {
                List<Vehicle> list = (List<Vehicle>) redisUtil.get(VEHICLE_LIST_KEY);
                return Result.success(list);
            }
        }

        List<Vehicle> list = vehicleService.listVehicles(plateNumber, status);

        // 缓存全量查询结果
        if (plateNumber == null && status == null) {
            redisUtil.set(VEHICLE_LIST_KEY, list, CACHE_TIMEOUT);
        }
        return Result.success(list);
    }

    // 获取所有在线车辆
    @GetMapping("/online")
    public Result<List<Vehicle>> getOnlineVehicles() {
        List<Vehicle> list = vehicleService.listVehicles(null, 1);
        return Result.success(list);
    }

    // 获取所有车辆及其最新位置（聚合数据）
    @GetMapping("/all-with-location")
    public Result<List<VehicleDTO>> getAllVehiclesWithLocation() {
        List<Vehicle> vehicles = vehicleService.getAllVehicles();

        List<VehicleDTO> dtos = vehicles.stream().map(vehicle -> {
            VehicleDTO dto = new VehicleDTO();
            BeanUtils.copyProperties(vehicle, dto);

            // 获取最新位置
            VehicleLocation location = locationService.getLatestLocation(vehicle.getId());
            if (location != null) {
                dto.setLongitude(location.getLongitude());
                dto.setLatitude(location.getLatitude());
                dto.setSpeed(location.getSpeed());
                dto.setDirection(location.getDirection());
                dto.setLocationTime(location.getLocationTime());

                // 格式化位置时间
                if (location.getLocationTime() != null) {
                    long minutes = ChronoUnit.MINUTES.between(
                            location.getLocationTime(), LocalDateTime.now());
                    if (minutes < 1) {
                        dto.setLocationTimeText("刚刚");
                    } else if (minutes < 60) {
                        dto.setLocationTimeText(minutes + "分钟前");
                    } else {
                        long hours = minutes / 60;
                        dto.setLocationTimeText(hours + "小时前");
                    }
                }
            }
            return dto;
        }).collect(Collectors.toList());

        return Result.success(dtos);
    }
}
