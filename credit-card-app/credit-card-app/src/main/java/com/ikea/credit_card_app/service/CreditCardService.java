package com.ikea.credit_card_app.service;

import com.ikea.credit_card_app.model.CreditCard;
import com.ikea.credit_card_app.repository.CreditCardRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CreditCardService {

    private final CreditCardRepository creditCardRepository;

    public CreditCardService(CreditCardRepository creditCardRepository) {
        this.creditCardRepository = creditCardRepository;
    }

    // ✅ Create a new credit card
    public CreditCard createCreditCard(CreditCard card) {
        return creditCardRepository.save(card);
    }

    // ✅ Get all cards
    public List<CreditCard> getAllCards() {
        return creditCardRepository.findAll();
    }

    // ✅ Get card by ID
    public Optional<CreditCard> getCardById(Long id) {
        return creditCardRepository.findById(id);
    }

    // ✅ Update existing card
    public Optional<CreditCard> updateCard(Long id, CreditCard cardDetails) {
        return creditCardRepository.findById(id)
                .map(card -> {
                    card.setCardHolderName(cardDetails.getCardHolderName());
                    card.setCardNumber(cardDetails.getCardNumber());
                    card.setExpiryDate(cardDetails.getExpiryDate());
                    card.setCvv(cardDetails.getCvv());
                    card.setCreditLimit(cardDetails.getCreditLimit());
                    return creditCardRepository.save(card);
                });
    }

    // ✅ Delete card by ID
    public boolean deleteCard(Long id) {
        if (creditCardRepository.existsById(id)) {
            creditCardRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // ✅ Find card by card number
    public Optional<CreditCard> getByCardNumber(String cardNumber) {
        return creditCardRepository.findAll()
                .stream()
                .filter(c -> c.getCardNumber().equals(cardNumber))
                .findFirst();
    }
}
