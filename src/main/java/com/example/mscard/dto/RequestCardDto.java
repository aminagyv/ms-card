package com.example.mscard.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class RequestCardDto {
    private String cardNumber;
    private String holderName;
    private String expiryDate;
    private String cvv;
    private Double balance;
}
