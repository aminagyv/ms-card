package com.example.mscard.mapper;

import com.example.mscard.dto.RequestCardDto;
import com.example.mscard.dto.ResponseCardDto;
import com.example.mscard.entity.CardEntity;

public class CardMapper {
public static CardEntity mapCardDtoCarEntity(RequestCardDto dto){
    CardEntity cardEntity = new CardEntity();
    cardEntity.setCardNumber(dto.getCardNumber());
    cardEntity.setHolderName(dto.getHolderName());
    cardEntity.setBalance(dto.getBalance());
    cardEntity.setExpiryDate(dto.getExpiryDate());
    cardEntity.setCvv(dto.getCvv());
    return cardEntity;
}
public static ResponseCardDto mapResponseCardDtoCardEntity(CardEntity cardEntity){
    ResponseCardDto responseCardDto = new ResponseCardDto();
    responseCardDto.setCardNumber(cardEntity.getCardNumber());
    responseCardDto.setHolderName(cardEntity.getHolderName());
    responseCardDto.setBalance(cardEntity.getBalance());
    return  responseCardDto;
}

}
