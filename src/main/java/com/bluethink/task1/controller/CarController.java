package com.bluethink.task1.controller;

import com.bluethink.task1.dto.cardto.CarRequest;
import com.bluethink.task1.dto.cardto.CarResponse;
import com.bluethink.task1.dto.tripRatedto.TripRequest;
import com.bluethink.task1.dto.tripRatedto.TripResponse;
import com.bluethink.task1.service.CarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/car")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService){
        this.carService = carService;
    }

    @PostMapping("/request")
    public ResponseEntity<CarResponse> putNewCarController(
            @RequestBody CarRequest carRequest){
        CarResponse response = carService.saveCarService(carRequest);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }

    @GetMapping("/get-amount")
    public ResponseEntity<TripResponse> getTotalAmountController(
            @RequestBody TripRequest tripRequest){
        TripResponse tripResponse = carService.getTotalAmountService(tripRequest);
        return new ResponseEntity<>(tripResponse,HttpStatus.OK);
    }
}