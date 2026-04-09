package com.app.carrental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.app.carrental.entity.CarEntity;

public interface CarRepository extends JpaRepository<CarEntity, Long> {

    List<CarEntity> findByAvailableTrue();

}
