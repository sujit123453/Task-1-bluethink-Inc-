package com.bluethink.task1.dto.cardto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarRequest {
    private String car;
    private double multiplier;
    @JsonFormat(pattern = "dd MMM yyyy")
    private LocalDate effectiveDate;
}
