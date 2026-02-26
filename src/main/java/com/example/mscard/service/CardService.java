package com.example.mscard.service;

import com.example.mscard.dto.RequestCardDto;
import com.example.mscard.dto.ResponseCardDto;
import com.example.mscard.entity.CardEntity;
import com.example.mscard.exception.CardNotFoundException;
import com.example.mscard.mapper.CardMapper;
import com.example.mscard.repository.CardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CardService {
    private final CardRepository cardRepository;

    public CardEntity addCard(RequestCardDto  dto) {
        var cardEntity= CardMapper.mapCardDtoCarEntity(dto);
        return cardRepository.save(cardEntity);
    }
    public ResponseCardDto getCardById(Long id) {
        CardEntity cardEntity = cardRepository.findById(id).orElseThrow(()->new CardNotFoundException("Card not found"));
        var responseDto=CardMapper.mapResponseCardDtoCardEntity(cardEntity);
        return responseDto;
    }

    public Boolean checkCardBalance(Long cardId, Double balance) {
        CardEntity cardEntity= cardRepository.findById(cardId).orElseThrow(()->new CardNotFoundException("Card not found"));
        return cardEntity.getBalance()>=balance;
    }
}
