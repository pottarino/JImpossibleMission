package model.scenario;

import model.collisions.BoundingBox;
import model.collisions.Interactable;

/**
 * exit door contract
 */
public abstract class AbstractExitDoor extends Scenario implements Interactable{
	
	/**
	 * general conditions
	 */
	protected boolean interacted, visible;

	/**
	 * bounding box as an interactable
	 */
	protected BoundingBox bounds;
	
	/**
	 * constructor method
	 * @param x the x position
	 * @param y the y position
	 * @param width the width
	 * @param height the height
	 */
	public AbstractExitDoor(int x, int y, int width, int height) {
		super(x, y, width, height);
		bounds = new BoundingBox(x, y, width, height);
	}
	
	/**
	 * checks if the door has been interacted
	 * @return if she has been interacted
	 */
	public boolean hasBeenInteracted() {
		return interacted;
	}
	
	/**
	 * sets if the door has been interacted
	 * @param interacted if she has been interacted
	 */
	public void setInteracted(boolean interacted) {
		this.interacted = interacted;
	}
	
	/**
	 * bounding box getter
	 */
	@Override
	public BoundingBox getBounds() {
		return bounds;
	}
	
	/**
	 * width getter
	 * @return the width of the door
	 */
	public int getWidth() {
		return width;
	}
	
	/**
	 * height getter
	 * @return the height of the door
	 */
	public int getHeight() {
		return height;
	}

	/**
	 * sets the door visible
	 * @param b if she has to be visible
	 */
	public void setVisible(boolean b) {
		visible = b;
	}

	/**
	 * checks if the door is visible
	 * @return if she is
	 */
	public boolean isVisible() {
		return visible;
	}

	
	
}
