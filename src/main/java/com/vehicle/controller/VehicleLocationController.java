package com.vehicle.controller;

import com.vehicle.common.RedisUtil;
import com.vehicle.common.Result;
import com.vehicle.entity.VehicleLocation;
import com.vehicle.service.VehicleLocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/location")
public class VehicleLocationController {

    @Autowired
    private VehicleLocationService locationService;

    @Autowired
    private RedisUtil redisUtil;
    private static final String LOCATION_PREFIX = "vehicle:location:";
    private static final String ALL_LOCATION_KEY = "vehicle:location:all";
    private static final long CACHE_TIMEOUT = 30; // 30秒过期

    // 上报位置信息
    @PostMapping("/report")
    public Result<String> reportLocation(@RequestBody VehicleLocation location) {
        if (location.getVehicleId() == null) {
            return Result.error("车辆ID不能为空");
        }
        if (location.getLongitude() == null || location.getLatitude() == null) {
            return Result.error("经纬度不能为空");
        }
        boolean success = locationService.addLocation(location);
        if (success) {
            // 更新Redis缓存
            String key = LOCATION_PREFIX + location.getVehicleId();
            redisUtil.set(key, location, CACHE_TIMEOUT);
            // 清除所有位置缓存
            redisUtil.delete(ALL_LOCATION_KEY);
            return Result.success("上报成功");
        }
        return Result.error("上报失败");
    }

    // 获取车辆最新位置
    @GetMapping("/latest/{vehicleId}")
    public Result<VehicleLocation> getLatestLocation(@PathVariable Long vehicleId) {
        // 先从Redis获取
        String key = LOCATION_PREFIX + vehicleId;
        if (redisUtil.hasKey(key)) {
            VehicleLocation location = (VehicleLocation) redisUtil.get(key);
            return Result.success(location);
        }

        // Redis没有，从数据库获取
        VehicleLocation location = locationService.getLatestLocation(vehicleId);
        if (location != null) {
            // 存入Redis
            redisUtil.set(key, location, CACHE_TIMEOUT);
            return Result.success(location);
        }
        return Result.error("暂无位置信息");
    }

    // 获取所有车辆最新位置
    @GetMapping("/all-latest")
    public Result<List<VehicleLocation>> getAllLatestLocations() {
        // 先从Redis获取
        if (redisUtil.hasKey(ALL_LOCATION_KEY)) {
            List<VehicleLocation> list = (List<VehicleLocation>) redisUtil.get(ALL_LOCATION_KEY);
            return Result.success(list);
        }

        // Redis没有，从数据库获取
        List<VehicleLocation> list = locationService.getLatestAllLocations();
        if (list != null && !list.isEmpty()) {
            // 存入Redis，60秒过期
            redisUtil.set(ALL_LOCATION_KEY, list, 60);
        }
        return Result.success(list);
    }

    // 查询车辆历史轨迹
    @GetMapping("/history/{vehicleId}")
    public Result<List<VehicleLocation>> getHistoryLocations(
            @PathVariable Long vehicleId,
            @RequestParam(required = false) String startTime,
            @RequestParam(required = false) String endTime) {
        List<VehicleLocation> list = locationService.getHistoryLocations(
                vehicleId, startTime, endTime);
        return Result.success(list);
    }
}
