package model.scenario;

import java.util.Optional;
	
/**
 * concrete card
 */
public class Card extends AbstractCard{
	
	/**
	 * private constructor
	 */
	private Card() {
		number = existingCard++;
	}

	/**
	 * gives a card if existing cards are less than the maximum number
	 * @return an optional of the card
	 */
	public static Optional<Card> getCard() {
		if(existingCard < TOTAL_CARD) return Optional.of(new Card());
		else return Optional.empty();
	}
	
}
