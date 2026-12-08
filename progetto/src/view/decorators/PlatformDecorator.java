package view.decorators;

import java.awt.Image;

import model.collisions.BoundingBox;
import model.scenario.AbstractPlatform;
import model.scenario.Platform;
import view.supplementaries.Drawable;

/**
 * Walkable platform decorator
 * decorator pattern!
 */
public class PlatformDecorator extends AbstractPlatform implements Drawable{

	/**
	 * the platform to decorate
	 */
	private Platform p;
	/**
	 * the sprite to display
	 */
	private Image sprite;

	/**
	 * constructor method
	 * @param p the platform to decorate
	 * @param sprite the sprite of the platform
	 */
	public PlatformDecorator(Platform p, Image sprite) {
		super(p.getX(), p.getY(), p.getWidth(), p.getHeight());
		this.p = p;
		this.sprite = sprite;
	}

	/**
	 * sprite image getter
	 */
	@Override
	public Image getImage() {
		return sprite;
	}

	/**
	 * @see Platform
	 */
	@Override
	public BoundingBox getBounds() {
		return p.getBounds();
	}



}
