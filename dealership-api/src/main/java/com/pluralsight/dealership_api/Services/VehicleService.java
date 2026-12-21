package com.pluralsight.dealership_api.Services;
import com.pluralsight.dealership_api.Models.Vehicle;
import com.pluralsight.dealership_api.Repositories.VehicleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {this.vehicleRepository = vehicleRepository;}

    public List<Vehicle> getAllVehicles() {return vehicleRepository.findAll();}

    public Vehicle createVehicle(Vehicle vehicle) {return vehicleRepository.save(vehicle);}

    public void deleteVehicle(String vin) {
        vehicleRepository.deleteById(vin);
    }

    public Vehicle getVehicleByVin(String vin) {
        return vehicleRepository.findById(vin).orElseThrow(()
                -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Vehicle not found with VIN: " + vin));
    }

    public Vehicle updateVehicle(String vin, Vehicle updatedVehicle) {
        Vehicle existing = getVehicleByVin(vin);
        existing.setYear(updatedVehicle.getYear());
        existing.setMake(updatedVehicle.getMake());
        existing.setModel(updatedVehicle.getModel());
        existing.setVehicleType(updatedVehicle.getVehicleType());
        existing.setColor(updatedVehicle.getColor());
        existing.setOdometer(updatedVehicle.getOdometer());
        existing.setPrice(updatedVehicle.getPrice());
        return vehicleRepository.save(existing);
    }



}