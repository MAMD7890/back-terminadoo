package com.example.back.Dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EncryptedComponentDTO {
    private String encryptedName;
    private Integer quantity;
    private String unitOfMeasurement;
}
