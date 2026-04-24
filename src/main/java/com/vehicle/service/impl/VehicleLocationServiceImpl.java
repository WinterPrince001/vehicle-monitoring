package com.vehicle.service.impl;

import com.vehicle.entity.VehicleLocation;
import com.vehicle.mapper.VehicleLocationMapper;
import com.vehicle.service.VehicleLocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleLocationServiceImpl implements VehicleLocationService {

    @Autowired
    private VehicleLocationMapper locationMapper;

    @Override
    public boolean addLocation(VehicleLocation location) {
        return locationMapper.insert(location) > 0;
    }

    @Override
    public VehicleLocation getLatestLocation(Long vehicleId) {
        return locationMapper.selectLatestByVehicleId(vehicleId);
    }

    @Override
    public List<VehicleLocation> getHistoryLocations(Long vehicleId, String startTime, String endTime) {
        return locationMapper.selectHistory(vehicleId, startTime, endTime);
    }

    @Override
    public List<VehicleLocation> getLatestAllLocations() {
        return locationMapper.selectLatestAll();
    }
}
