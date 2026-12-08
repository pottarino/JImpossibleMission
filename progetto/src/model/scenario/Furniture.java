package model.scenario;

import java.util.Optional;

/**
 * concrete furniture
 */
public class Furniture extends AbstractFurniture{

	/**
	 * the furniture's card (can be null)
	 */
	private Card card;
	
	/**
	 * constructor
	 * @param x the x position
	 * @param y the y position
	 * @param t the type of the furniture
	 */
	public Furniture(int x, int y, Type t) {
		super(x, y - t.getHeight(), t);
	}

	/**
	 * no purpose here
	 */
	@Override
	public void interact() {}
	
	/**
	 * gets the optional of the card
	 * @return the optional of the card
	 */
	public Optional<AbstractCard> getCard() {
		return Optional.ofNullable(card);
	}
	
	/**
	 * checks if the furniture has a card
	 * @return if she has
	 */
	public boolean hasCard() {
		return card != null;
	}
	
	/**
	 * adds (sets) a card to the furniture
	 * @param c the card
	 */
	public void addCard(Card c) {
		card = c;
	}

	/**
	 * returns the optional card if successfully interacted with
	 */
	@Override
	public Optional<AbstractCard> successfullyInteracted() {
		return getCard();
	}

}
