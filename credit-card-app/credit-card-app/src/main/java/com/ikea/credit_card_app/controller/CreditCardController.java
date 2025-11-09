package com.ikea.credit_card_app.controller;

import com.ikea.credit_card_app.model.CreditCard;
import com.ikea.credit_card_app.service.CreditCardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/creditcards")
public class CreditCardController {

    private final CreditCardService creditCardService;

    public CreditCardController(CreditCardService creditCardService) {
        this.creditCardService = creditCardService;
    }

    // ✅ Create new credit card
    @PostMapping
    public ResponseEntity<CreditCard> createCreditCard(@RequestBody CreditCard card) {
        CreditCard savedCard = creditCardService.createCreditCard(card);
        return ResponseEntity.ok(savedCard);
    }

    // ✅ Get all cards
    @GetMapping
    public ResponseEntity<List<CreditCard>> getAllCards() {
        return ResponseEntity.ok(creditCardService.getAllCards());
    }

    // ✅ Get card by ID
    @GetMapping("/{id}")
    public ResponseEntity<CreditCard> getCardById(@PathVariable Long id) {
        Optional<CreditCard> card = creditCardService.getCardById(id);
        return card.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Update existing card
    @PutMapping("/{id}")
    public ResponseEntity<CreditCard> updateCard(@PathVariable Long id, @RequestBody CreditCard cardDetails) {
        Optional<CreditCard> updated = creditCardService.updateCard(id, cardDetails);
        return updated.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Delete card by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCard(@PathVariable Long id) {
        boolean deleted = creditCardService.deleteCard(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    // ✅ Find card by card number (custom)
    @GetMapping("/by-number/{cardNumber}")
    public ResponseEntity<CreditCard> getByCardNumber(@PathVariable String cardNumber) {
        Optional<CreditCard> card = creditCardService.getByCardNumber(cardNumber);
        return card.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
