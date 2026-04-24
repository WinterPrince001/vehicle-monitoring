package com.vehicle.service.impl;

import com.vehicle.entity.Vehicle;
import com.vehicle.mapper.VehicleMapper;
import com.vehicle.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleMapper vehicleMapper;

    @Override
    public boolean addVehicle(Vehicle vehicle) {
        return vehicleMapper.insert(vehicle) > 0;
    }

    @Override
    public boolean updateVehicle(Vehicle vehicle) {
        return vehicleMapper.update(vehicle) > 0;
    }

    @Override
    public boolean deleteVehicle(Long id) {
        return vehicleMapper.deleteById(id) > 0;
    }

    @Override
    public Vehicle getVehicleById(Long id) {
        return vehicleMapper.selectById(id);
    }

    @Override
    public List<Vehicle> listVehicles(String plateNumber, Integer status) {
        return vehicleMapper.selectList(plateNumber, status);
    }

    @Override
    public List<Vehicle> getAllVehicles() {
        return vehicleMapper.selectAll();
    }

    @Override
    public boolean updateStatus(Long id, Integer status) {
        return vehicleMapper.updateStatus(id, status) > 0;
    }
}
