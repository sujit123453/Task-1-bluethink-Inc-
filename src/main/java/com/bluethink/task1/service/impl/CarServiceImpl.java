package com.bluethink.task1.service.impl;

import com.bluethink.task1.dto.cardto.CarRequest;
import com.bluethink.task1.dto.cardto.CarResponse;
import com.bluethink.task1.dto.tripRatedto.TripRequest;
import com.bluethink.task1.dto.tripRatedto.TripResponse;
import com.bluethink.task1.model.Car;
import com.bluethink.task1.repository.CarRepo;
import com.bluethink.task1.service.CarService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class CarServiceImpl implements CarService {
    private final CarRepo carRepo;
    public CarServiceImpl(CarRepo carRepo){
        this.carRepo = carRepo;
    }
    @Override
    public CarResponse saveCarService(CarRequest carRequest) {
        Car car = new Car();
        car.setCar(carRequest.getCar());
        car.setMultiplier(carRequest.getMultiplier());
        car.setEffectiveDate(carRequest.getEffectiveDate());
        Car saveCar = carRepo.save(car);
        return CarResponse.builder()
                .carId(saveCar.getId())
                .carName(saveCar.getCar())
                .multiplier(saveCar.getMultiplier())
                .message("Car saved!!!")
                .build();
    }

    @Override
    public TripResponse getTotalAmountService(TripRequest tripRequest) {
        LocalDate date = tripRequest.getEffective_date();
        if (date == null) {
            date = LocalDate.now();
        }
        Car car = carRepo
                .findTopByCarAndEffectiveDateLessThanEqualOrderByEffectiveDateDesc(
                        tripRequest.getCar_name(),
                        date
                );
        if (car == null) {
            throw new RuntimeException("Car not found!!!");
        }
        double totalAmount = tripRequest.getAmount() * ( car.getMultiplier());
        TripResponse tripResponse = new TripResponse();
        tripResponse.setCar_name(tripRequest.getCar_name());
        tripResponse.setAmount(tripRequest.getAmount());
        tripResponse.setMultiplier(car.getMultiplier());
        tripResponse.setTotalAmount(totalAmount);
        tripResponse.setAppliedEffective_data(car.getEffectiveDate());
        return tripResponse;

    }
}
