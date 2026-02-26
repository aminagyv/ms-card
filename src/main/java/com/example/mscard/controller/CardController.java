package com.example.mscard.controller;

import com.example.mscard.dto.RequestCardDto;
import com.example.mscard.dto.ResponseCardDto;
import com.example.mscard.entity.CardEntity;
import com.example.mscard.repository.CardRepository;
import com.example.mscard.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/card")
@RequiredArgsConstructor
public class CardController {
    private final CardService cardService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CardEntity  addCard(@RequestBody RequestCardDto dto) {
       return cardService.addCard(dto);
    }
    @GetMapping("/{id}")
    public ResponseCardDto getCardById(@PathVariable Long id) {
        return cardService.getCardById(id);
    }
    @GetMapping("/checkCardBalance/{cardId}/{balance}")
    public Boolean checkCardBalance(@PathVariable Long cardId,@PathVariable Double balance) {
        return cardService.checkCardBalance(cardId,balance);
    }
}
