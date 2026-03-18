package card.order.controller;

import card.order.entity.Card;
import card.order.repository.CardRepository;
import card.order.service.CardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CardController {
    @Autowired
    CardService cardService;

    @PostMapping("/cardOrder")
    public Card cardOrder(String name, String type){
         return cardService.orderCard(name, type);
    }
    @PostMapping("/activate")
    public String activateCard(Long id){
        return cardService.activateCard(id);
    }
    @GetMapping("/allcards")
    public List<Card>getAllCards(){
        return cardService.getAllCards();
    }

}
