package com.app.carrental.service;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.app.carrental.repository.CarRepository;
import com.app.carrental.entity.CarEntity;

@Service
@RequiredArgsConstructor
public class CarService {

    private final CarRepository carRepository;

    public List<CarEntity> getAvailableCars() {
    return carRepository.findByAvailableTrue();
}

    public List<CarEntity> getAllCars() {
        return carRepository.findAll();
    }

    public CarEntity addCar(CarEntity car) {
        return carRepository.save(car);
    }

    public void deleteCar(Long id) {
        carRepository.deleteById(id);
    }
}
