package view.decorators;

import java.awt.Image;
import java.nio.file.Path;

import model.entities.AbstractRay;
import model.entities.Ray;
import view.View;
import view.supplementaries.AudioManager;
import view.supplementaries.Drawable;
import view.supplementaries.Utility;

/**
 * the Ray decorator
 * decorator pattern!
 */
public class RayDecorator extends AbstractRay implements Drawable {

	/**
	 * the ray instance
	 */
	private Ray r;

	/**
	 * paths of the ray image and of the firing sound
	 */
	private static final Path RAY_PATH = Path.of("resources", "images", "enemies", "robot", "ray.png"),
			FIRING_PATH = Path.of("resources", "audio", "game", "robotfire.wav");

	/**
	 * the image sprite, shared by all the rays
	 */
	private static final Image SPRITE = Utility.loadImage(RAY_PATH);

	/**
	 * constructor method
	 * @param r the ray to decorate
	 */
	public RayDecorator(Ray r) {
		super(r.getX(), r.getY(), Ray.RAY_WIDTH, Ray.RAY_HEIGHT);
		this.r = r;
		if(View.DEBUG) System.out.println("Playing fire robot sound");
		AudioManager.getInstance().playFromPath(FIRING_PATH);
	}

	/**
	 * sprite image getter
	 */
	@Override
	public Image getImage() {
		return SPRITE;
	}

	/**
	 * checks if this decorator is decorating a certain ray
	 * @param other the ray
	 * @return true if the decorated ray is the other ray
	 */
	public boolean decorates(AbstractRay other) {
		return r == other;
	}


	/**
	 * @see Ray
	 */
	@Override
	public boolean valid() {
		return r.valid();
	}

	/**
	 * @see Ray
	 */
	@Override
	public boolean invalid() {
		return r.invalid();
	}

}
