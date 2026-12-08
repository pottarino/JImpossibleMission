package model.scenario;

import java.util.Optional;

import model.collisions.BoundingBox;
import model.collisions.Interactable;

/**
 * Furniture contract.
 * @author Francesco Signori
 */
public abstract class AbstractFurniture extends Scenario implements Interactable{

	
	/**
	 * The type of the Furniture
	 */
	private Type t;
	
	/**
	 * The constructor method. Returns a t type instance of a Furniture, in x, y position
	 * @param x the x position
	 * @param y the y position
	 * @param t the type of the furniture
	 */
	public AbstractFurniture(int x, int y, Type t) {
		super(x, y, t.width, t.height);
		this.t = t;
	}

	/**
	 * Every furniture has a type, that is chosen between these
	 */
	public static enum Type{
		CABINET(57, 64, 5),
		SHORT_CABINET(56, 45, 2),
		TABLE(56, 39, 4),
		SHORT_TABLE(56, 27, 2),
		VERY_SHORT_TABLE(22, 27, 1),
		BOOKSHELF(57, 64, 6),
		THRONE1(96, 152, 15),
		THRONE2(96, 152, 15),
		THRONE3(96, 152, 15),
		THRONE4(96, 152, 15);
		
		
		/**
		 * the inspecting time of the furniture type
		 */
		private int inspectingTime;
		
		
		/**
		 * general size of a type
		 */
		private int width, height;
		
		/**
		 * Constructor
		 * @param width the width of the type
		 * @param height the height of the type
		 * @param inspectingTime the seconds needed to inspect the type
		 */
		private Type(int width, int height, int inspectingTime) {
			this.width = width;
			this.height = height;
			this.setInspectingTime(inspectingTime);
		}

		/**
		 * returns the inspecting time
		 * @return the inspecting time
		 */
		public int getInspectingTime() {
			return inspectingTime;
		}
		
		/**
		 * inspecting time setter
		 * @param inspectingTime the new inspecting time
		 */
		public void setInspectingTime(int inspectingTime) {
			this.inspectingTime = inspectingTime;
		}
		/**
		 * height getter
		 * @return the height
		 */
		public int getHeight() {
			return height;
		}
		
		/**
		 * width getter
		 * @return the width
		 */
		public int getWidth() {
			return width;
		}
		
		/**
		 * checks if this type is a throne type
		 * @return true if the type is a throne
		 */
		public boolean isThrone() {
			return this == THRONE1 || this == THRONE2 || this == THRONE3 || this == THRONE4;
		}

	}
	
	/**
	 * must return an optional of the card when the furniture is interacted successfully
	 */
	public abstract Optional<AbstractCard> successfullyInteracted();


	/**
	 * Since the Furniture is interactable, this is the override of the getBounds method
	 */
	@Override
	public BoundingBox getBounds() {
		return new BoundingBox(x, y, width, height);
	}
	
	/**
	 * Getter for the Type t
	 * @return the type of the abstract furniture
	 */
	public Type getType() {
		return t;
	}

}
