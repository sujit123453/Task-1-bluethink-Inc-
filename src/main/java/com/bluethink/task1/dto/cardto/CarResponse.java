package com.bluethink.task1.dto.cardto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CarResponse {
    private Integer carId;
    private String carName;
    private double multiplier;
    private String message;
}
