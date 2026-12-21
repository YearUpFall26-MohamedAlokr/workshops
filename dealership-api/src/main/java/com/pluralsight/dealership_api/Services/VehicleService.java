package com.pluralsight.dealership_api.Services;
import com.pluralsight.dealership_api.Models.Vehicle;
import com.pluralsight.dealership_api.Repositories.VehicleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.jpa.domain.Specification;
import java.math.BigDecimal;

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

    public List<Vehicle> searchVehicles(
            BigDecimal minPrice,
            BigDecimal maxPrice,
            String make,
            String model,
            Integer minYear,
            Integer maxYear,
            String color,
            Integer minMiles,
            Integer maxMiles) {

        Specification<Vehicle> spec = (root, query, cb) ->
                cb.conjunction();

        if (minPrice != null) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("price"), minPrice));
        }

        if (maxPrice != null) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(root.get("price"), maxPrice));
        }

        if (make != null && !make.isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(cb.lower(root.get("make")), make.toLowerCase()));
        }

        if (model != null && !model.isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(cb.lower(root.get("model")), model.toLowerCase()));
        }

        if (minYear != null) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("year"), minYear));
        }

        if (maxYear != null) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(root.get("year"), maxYear));
        }

        if (color != null && !color.isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(cb.lower(root.get("color")), color.toLowerCase()));
        }

        if (minMiles != null) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("odometer"), minMiles));
        }

        if (maxMiles != null) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(root.get("odometer"), maxMiles));
        }

        return vehicleRepository.findAll(spec);
    }

}