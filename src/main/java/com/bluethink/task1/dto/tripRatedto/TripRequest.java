package com.bluethink.task1.dto.tripRatedto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TripRequest {
    private String car_name;
    private double amount;
    @JsonFormat(pattern = "dd MMM yyyy")
    private LocalDate effective_date;
}
