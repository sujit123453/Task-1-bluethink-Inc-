package com.bluethink.task1.repository;

import com.bluethink.task1.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;


@Repository
public interface CarRepo extends JpaRepository<Car,Integer> {
    Car findTopByCarAndEffectiveDateLessThanEqualOrderByEffectiveDateDesc(
            String car,
            LocalDate effectiveDate
    );
}
