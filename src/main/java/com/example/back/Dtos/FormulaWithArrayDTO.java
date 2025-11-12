package com.example.back.Dtos;

import lombok.Data;

import java.util.List;
@Data
public class FormulaWithArrayDTO {
    private Integer producto;
    private String nameProducto;
    List<IngredientDTO> ingredientes;
    private String urlImagen;
    private String encryptedName; // 🔒 nuevo campo

}
