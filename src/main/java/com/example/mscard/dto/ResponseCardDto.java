package com.example.mscard.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ResponseCardDto {
    private String cardNumber;
    private String holderName;
    private Double balance;
}
