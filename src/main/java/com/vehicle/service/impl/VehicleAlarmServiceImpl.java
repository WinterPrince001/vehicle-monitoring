package com.vehicle.service.impl;

import com.vehicle.entity.VehicleAlarm;
import com.vehicle.mapper.VehicleAlarmMapper;
import com.vehicle.service.VehicleAlarmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleAlarmServiceImpl implements VehicleAlarmService {
    @Autowired
    private VehicleAlarmMapper alarmMapper;

    @Override
    public boolean addAlarm(VehicleAlarm alarm) {
        return alarmMapper.insert(alarm) > 0;
    }

    @Override
    public boolean handleAlarm(Long id) {
        return alarmMapper.updateStatus(id, 1) > 0;
    }

    @Override
    public List<VehicleAlarm> listAlarms(Long vehicleId, String alarmType, Integer status) {
        return alarmMapper.selectList(vehicleId, alarmType, status);
    }

    @Override
    public List<VehicleAlarm> getUnhandledAlarms() {
        return alarmMapper.selectUnhandled();
    }
}
