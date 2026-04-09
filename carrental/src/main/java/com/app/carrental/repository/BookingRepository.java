package com.app.carrental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.app.carrental.entity.BookingEntity;

import java.util.List;

public interface BookingRepository extends JpaRepository<BookingEntity, Long> {

    List<BookingEntity> findByUserId(Long userId);
}