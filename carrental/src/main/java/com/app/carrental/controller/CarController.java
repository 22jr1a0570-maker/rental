package com.app.carrental.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.app.carrental.entity.CarEntity;
import com.app.carrental.service.CarService;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
@CrossOrigin("*")
public class CarController {

    private final CarService carService;
    @GetMapping("/available")
    public List<CarEntity> getAvailableCars() {
        return carService.getAvailableCars();
    }

    @GetMapping
    public List<CarEntity> getAllCars() {
        return carService.getAllCars();
    }

    @PostMapping
    public CarEntity addCar(@RequestBody CarEntity car) {
        return carService.addCar(car);
    }

    @DeleteMapping("/{id}")
    public void deleteCar(@PathVariable Long id) {
        carService.deleteCar(id);
    }
}