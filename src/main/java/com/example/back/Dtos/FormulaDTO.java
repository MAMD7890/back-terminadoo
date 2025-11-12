package com.example.back.Dtos;

import lombok.Data;

@Data
public class FormulaDTO {
    private Integer productId;
    private Integer componentId;
    private String UnitOfMeasurement;
    private Double amount;

}
