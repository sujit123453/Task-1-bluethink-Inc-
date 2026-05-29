package com.bluethink.task1.service;

import com.bluethink.task1.dto.cardto.CarRequest;
import com.bluethink.task1.dto.cardto.CarResponse;
import com.bluethink.task1.dto.tripRatedto.TripRequest;
import com.bluethink.task1.dto.tripRatedto.TripResponse;

public interface CarService {
    CarResponse saveCarService(CarRequest carRequest);

    TripResponse getTotalAmountService(TripRequest tripRequest);
}
