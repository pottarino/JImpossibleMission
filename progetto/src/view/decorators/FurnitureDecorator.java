package view.decorators;

import java.awt.Image;
import java.nio.file.Path;
import java.util.Optional;

import model.scenario.AbstractCard;
import model.scenario.AbstractFurniture;
import model.scenario.Card;
import model.scenario.Furniture;
import view.supplementaries.Drawable;
import view.supplementaries.Utility;

/**
 * furniture Decorator class
 * Decorator pattern!
 */
public class FurnitureDecorator extends AbstractFurniture implements Drawable{

	/**
	 * the texture of the furniture
	 */
	private Texture t;
	/**
	 * the furniture to decorate
	 */
	private Furniture f;

	/**
	 * constructor method
	 * @param f the furniture to decorate
	 */
	public FurnitureDecorator(Furniture f) {

		super(f.getX(), f.getY(), f.getType());

		this.f = f;
		this.t = new Texture(f.getType());
	}

	/**
	 * empty method, the inspection is managed by the player
	 */
	@Override
	public void interact() {
	}

	/**
	 * getter for the optional of the decorated card.
	 * @return the optional of the decorated card
	 */
	public Optional<AbstractCard> getCard(){
		return f.getCard().map(c -> new DecoratedCard((Card) c));
	}

	/**
	 * texture getter
	 */
	@Override
	public Image getImage() {
		return t.getImage();
	}

	/**
	 * checks if the furniture has been successfully interacted
	 */
	@Override
	public Optional<AbstractCard> successfullyInteracted() {
		Optional<AbstractCard> card = getCard();
		card.ifPresent(c -> ((DecoratedCard) c).setDrawable());
		return card;
	}

	/**
	 * private texture class
	 */
	private class Texture{

		/**
		 * path of the texture images
		 */
		public static final Path TEXTURES_PATH = Path.of("resources", "images", "furnitures");
		/**
		 * the type of the textures
		 */
		private Type type;
		/**
		 * the image of the texture
		 */
		private Image image;

		/**
		 * constructor method
		 * @param t the type of the furniture
		 */
		private Texture(Type t) {
			this.type = t;
			Path path = TEXTURES_PATH.resolve(type.name().toLowerCase() + ".png");
			if(t.isThrone()) image = Utility.loadImageResized(path, type.getWidth(), type.getHeight());
			else image = Utility.loadImage(path);
		}

		/**
		 * image getter
		 * @return the image of the texture
		 */
		public Image getImage() {
			return image;
		}

	}

}
