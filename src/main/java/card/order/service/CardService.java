package card.order.service;

import card.order.entity.Card;
import card.order.repository.CardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CardService {
    @Autowired
    CardRepository cardRepository;

    public Card orderCard(String name, String type){
        Card card = new Card();
        card.setCustName(name);
        card.setCardType(type);
        card.setActive(false);
        return cardRepository.save(card);
    }
    public List<Card>getAllCards(){
        return cardRepository.findAll();
    }

    public String activateCard(Long id){
        Card card= cardRepository.findById(id).orElse(null);
        if(card==null){
            return "card not found";
        }
        card.setActive(true);
        cardRepository.save(card);
        return "card activated";
    }
}
