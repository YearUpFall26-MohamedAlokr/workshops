package com.pluralsight.dealership_api.Controllers;

import com.pluralsight.dealership_api.Models.Vehicle;
import com.pluralsight.dealership_api.Services.VehicleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {this.vehicleService = vehicleService;}

    @GetMapping("/{vin}")
    public ResponseEntity<Vehicle> getVehicleByVin(@PathVariable String vin) {
        Vehicle vehicle = vehicleService.getVehicleByVin(vin);
        return ResponseEntity.ok(vehicle);
    }

    @PostMapping
    public ResponseEntity<Vehicle> createVehicle(@RequestBody Vehicle vehicle) {
        // Same flaw: returns 200 instead of 201
        Vehicle created = vehicleService.createVehicle(vehicle);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{vin}")
    public ResponseEntity<Vehicle> updateVehicle(
            @PathVariable String vin,
            @RequestBody Vehicle vehicle) {
        Vehicle updated = vehicleService.updateVehicle(vin, vehicle);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{vin}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable String vin) {
        vehicleService.deleteVehicle(vin);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<Vehicle> getAllVehicles(
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) String make,
            @RequestParam(required = false) String model,
            @RequestParam(required = false) Integer minYear,
            @RequestParam(required = false) Integer maxYear,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) Integer minMiles,
            @RequestParam(required = false) Integer maxMiles) {

        return vehicleService.searchVehicles(
                minPrice, maxPrice, make, model,
                minYear, maxYear, color, minMiles, maxMiles
        );
    }

}