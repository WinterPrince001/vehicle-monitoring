package com.vehicle.controller;

import com.vehicle.common.Result;
import com.vehicle.entity.VehicleAlarm;
import com.vehicle.service.VehicleAlarmService;
import com.vehicle.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/alarm")
public class VehicleAlarmController {

    @Autowired
    private VehicleAlarmService alarmService;

    @Autowired
    private VehicleService vehicleService;

    // 查询告警列表
    @GetMapping("/list")
    public Result<List<VehicleAlarm>> listAlarms(
            @RequestParam(required = false) Long vehicleId,
            @RequestParam(required = false) String alarmType,
            @RequestParam(required = false) Integer status) {
        List<VehicleAlarm> list = alarmService.listAlarms(vehicleId, alarmType, status);
        return Result.success(list);
    }

    // 获取未处理告警
    @GetMapping("/unhandled")
    public Result<List<VehicleAlarm>> getUnhandledAlarms() {
        List<VehicleAlarm> list = alarmService.getUnhandledAlarms();
        return Result.success(list);
    }

    // 处理告警
    @PutMapping("/handle/{id}")
    public Result<String> handleAlarm(@PathVariable Long id) {
        boolean success = alarmService.handleAlarm(id);
        if (success) {
            return Result.success("处理成功");
        }
        return Result.error("处理失败");
    }
}
