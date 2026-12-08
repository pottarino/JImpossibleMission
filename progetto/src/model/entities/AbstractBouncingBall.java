package model.entities;

import java.util.stream.Stream;
import model.collisions.BoundingBox;
import model.scenario.AbstractPlatform;

/**
 * BouncingBall contract.
 * The BouncingBall is an evil character which tries to get the player
 * If the player is in the same floor of the BouncingBall, she will try to attack him
 */
public abstract class AbstractBouncingBall extends Enemy{

	/**
	 * boolean value to know if the AbstractBouncing ball is on the floor
	 */
	protected boolean onGround;

	/**
	 * Constructor method
	 * @param x starting x
	 * @param y starting y
	 * @param width
	 * @param height
	 */
	public AbstractBouncingBall(int x, int y, int width, int height) {
		super(x, y, width, height);
	}

	/**
	 * this method should make the Ball know if the player is on its floor
	 */
	public abstract void seekPlayer();
	/**
	 * this should make the AbstractBouncingBall move
	 * @param s the platforms of the level to understand if the ball is on the floor
	 */
	public abstract void move(Stream<AbstractPlatform> s);
	/**
	 * updates the AbstractBouncingBall status
	 * @param s
	 */
	public abstract void update(Stream<AbstractPlatform> s);

	/**
	 * this makes the ball jump
	 */
	public abstract void jump();
	
	/**
	 * Setter for the onGround field
	 * @param g the new value
	 */
	public void setOnGround(boolean g) {
		this.onGround = g;
	}

	/**
	 * The AbstractBouncingBall is a round entity, so it has to override the Living getBounds method
	 * @see Living, Collidable
	 * @return the BoundingBox
	 */
	@Override
	public BoundingBox getBounds(){
		return new BoundingBox(x, y, width, height, BoundingBox.Type.ROUND);
	}

	/**
	 * Checks if the ball is over a platform
	 * @param p the platform
	 * @return true if it is over the platform, false else
	 */
	public boolean checkOnTop(AbstractPlatform p) {
        return getBounds().onTop(p.getBounds());
	}



}
