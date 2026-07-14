package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookUpdateStockDTO {

    @Min(value = 0, message = "Stock phải lớn hơn hoặc bằng 0")
    private Integer stock;
}