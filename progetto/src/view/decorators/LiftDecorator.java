package view.decorators;

import java.awt.Image;
import model.collisions.BoundingBox;
import model.entities.Direction;
import model.scenario.Lift;
import view.supplementaries.Drawable;
import model.scenario.AbstractLift;

/**
 * Decorator of the lift
 * Decorator pattern!
 */
public class LiftDecorator extends AbstractLift implements Drawable{

	/**
	 * the lift that has to be decorated
	 */
	private Lift l;

	/**
	 * the sprite of the lift
	 */
	private Image sprite;

	/**
	 * Constructor method
	 * @param l the lift to decorate
	 * @param sprite the image of the lift
	 */
	public LiftDecorator(Lift l, Image sprite) {
		super(l.getX(), l.getY(), l.getWidth(), l.getHeight());
		this.sprite = sprite;
		this.l = l;
	}

	/**
	 * image getter
	 */
	@Override
	public Image getImage() {
		return sprite;
	}

	/**
	 * @see Lift
	 */
	@Override
	public void lift(Direction d) {
		l.lift(d);
		super.setPosition(l.getX(), l.getY());
	}

	/**
	 * @see Lift
	 */
	@Override
	public void lift() {
		l.lift();
		super.setPosition(l.getX(), l.getY());
	}

	/**
	 * @see Lift
	 */
	@Override
	public void setPosition(int x, int y) {
		super.setPosition(x, y);
		l.setPosition(x, y);
	}

	/**
	 * @see Lift
	 */
	@Override
	public BoundingBox getBounds() {
		return l.getBounds();
	}

	/**
	 * @see Lift
	 */
	@Override
	public boolean isLifting() {
		return l.isLifting();
	}

	/**
	 * @see Lift
	 */
	@Override
	public Direction getDirection() {
		return l.getDirection();
	}

	/**
	 * @see Lift
	 */
	@Override
	public int hashCode() {
		return l.hashCode();
	}

	/**
	 * @see Lift
	 */
	@Override
	public boolean equals(Object obj) {
		return l.equals(obj);
	}

	/**
	 * checks if two decorators decorate the same lift
	 * @param other the other lift decorator
	 * @return true if the decorated lifts are equal
	 */
	public boolean equals(LiftDecorator other){
		return l.equals(other.l);
	}

	/**
	 * @see Lift
	 */
	@Override
	public void backToDefault() {
		l.backToDefault();
		super.setPosition(l.getX(), l.getY());
	}

	/**
	 * @see Lift
	 */
	@Override
	public void resettingLift() {
		l.resettingLift();
		super.setPosition(l.getX(), l.getY());
	}

	/**
	 * @see Lift
	 */
	@Override
	public boolean wasLifting() {
		return l.wasLifting();
	}

	/**
	 * @see Lift
	 */
	@Override
	public boolean isStillValid() {
		return l.isStillValid();
	}


}
