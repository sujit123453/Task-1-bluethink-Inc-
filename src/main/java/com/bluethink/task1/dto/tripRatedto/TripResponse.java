package com.bluethink.task1.dto.tripRatedto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TripResponse {
    private String car_name;
    private double amount;
    private double multiplier;
    private double totalAmount;
    private LocalDate appliedEffective_data;
}
