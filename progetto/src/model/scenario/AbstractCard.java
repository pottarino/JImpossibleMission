package model.scenario;

import java.util.Objects;

import model.entities.Player;

/**
 * Card contract
 */
public abstract class AbstractCard{
	
	/**
	 * total number of the cards
	 */
	protected static final int TOTAL_CARD = 8;
	
	/**
	 * how many cards have been created
	 */
	protected static int existingCard;
	
	/**
	 * the number of this card
	 */
	protected int number;

	/**
	 * constructor method
	 */
	public AbstractCard() {}
	
	/**
	 * hashcode method
	 */
	@Override
	public int hashCode() {
		return Objects.hash(getNumber());
	}

	/**
	 * returns the number of the card
	 * @return the number of the card
	 */
	public int getNumber() {
		return number;
	}
	
	/**
	 * checks how many cards exist
	 * @return how many cards exist
	 */
	public static int howManyExisting() {
		return existingCard;
	}

	/**
	 * updates the existing card number to the player's cards 
	 */
	public static void alignCardsToPlayer() {
		existingCard = Player.getInstance().getCards();
	}
	
	
}
