package view.decorators;

import java.awt.Image;
import java.nio.file.Path;
import java.util.Objects;
import model.scenario.AbstractCard;
import model.scenario.Card;
import view.panels.MainPanel;
import view.supplementaries.Drawable;
import view.supplementaries.Utility;

/**
 * card decorator class
 */
public class DecoratedCard extends AbstractCard implements Drawable{

	/**
	 * the texture of the card
	 */
	private Image texture;

	/**
	 * constructor method
	 * @param c the card to decorate
	 */
	public DecoratedCard(Card c) {
		texture = Cards.values()[c.getNumber()].texture;
		number = c.getNumber();
	}

	/**
	 * makes the card drawable
	 */
	public void setDrawable() {
		MainPanel.getInstance().getGamingPanel().startDrawingCard(this);
	}

	/**
	 * image getter of the texture
	 */
	@Override
	public Image getImage() {
		return texture;
	}

	/**
	 * hashcode
	 */
	@Override
	public int hashCode() {
		return Objects.hash(texture);
	}

	/**
	 * equals
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		DecoratedCard other = (DecoratedCard) obj;
		return texture.equals(other.texture);
	}

	/**
	 * all the 8 types of card
	 */
	private enum Cards{
		CROWNPIECE1, CROWNPIECE2,
		CROWNPIECE3, FROGCARD,
		MOUSECARD, SKELECARD,
		SPACECARD, CROWN_CARD;

		/**
		 * their texture
		 */
		private Image texture;

		/**
		 * Constructor method
		 */
		private Cards() {
			texture = Utility.loadImage(Path.of("resources","images","cards").resolve(name().toLowerCase() + ".png"));
		}
	}

}
