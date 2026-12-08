package view.decorators;

import java.awt.Image;
import java.nio.file.Path;
import java.util.stream.Stream;

import model.entities.AbstractBouncingBall;
import model.entities.BouncingBall;
import model.entities.Direction;
import model.scenario.AbstractPlatform;
import view.supplementaries.AudioManager;
import view.supplementaries.Drawable;
import view.supplementaries.Utility;


/**
 * The BouncingBallDecorator is a decorator-pattern using class, designed to decorate the BouncingBall
 * @see BouncingBall
 * @author Francesco Signori
 */
public class BouncingBallDecorator extends AbstractBouncingBall implements Drawable{

	/**
	 * The image that the BouncingBallDecorator has to draw
	 */
	private Image sprite;

	/**
	 * the animation that is being played
	 */
	private Animation current;

	/**
	 * the animation frames
	 */
	private Image[] animation;

	/**
	 * sound path
	 */
	private static final Path SOUND_PATH = Path.of("resources", "audio", "game", "ballBounce.wav");

	/**
	 * number of which sprite is showing
	 */
	private int showing;

	/**
	 * The BouncingBall instance to decorate
	 */
	private BouncingBall b;

	/**
	 * The Constructor method. Returns a decorated BouncingBall
	 * @param b the BouncingBall to decorate
	 */
	public BouncingBallDecorator(BouncingBall b) {
		super(b.getX(), b.getY(), BouncingBall.BOUNCING_BALL_WIDTH, BouncingBall.BOUNCING_BALL_HEIGHT);
		this.b = b;
		current = Animation.BOUNCE_LEFT;
		showing = 0;
		animation = current.frames;
	}

	/**
	 * Returns the image of the BouncingBallDecorator
	 * @see Drawable
	 */
	@Override
	public Image getImage() {
		return sprite;
	}

	/**
	 * @see BouncingBall
	 */
	@Override
	public void seekPlayer() {
		b.seekPlayer();
	}

	/**
	 * @see BouncingBall
	 */
	@Override
	public void move(Stream<AbstractPlatform> s) {
		b.move(s);
		setPosition(b.getX(), b.getY());
	}

	/**
	 * updates the animation of the bouncing ball
	 */
	public void updateAnimation() {
		if(facing == Direction.EAST) setAnimation(Animation.BOUNCE_RIGHT);
		else setAnimation(Animation.BOUNCE_LEFT);
		showing = showing == animation.length - 1 ? 0 : showing + 1;
		sprite = animation[showing];
	}

	/**
	 * sets the animation of the bouncing ball
	 * @param newAnimation the animation to play
	 */
	private void setAnimation(Animation newAnimation) {
		if(current != newAnimation) {
			current = newAnimation;
			animation = newAnimation.frames;
			showing = 0;
			sprite = animation[showing];
		}
	}

	/**
	 * @see BouncingBall
	 */
	@Override
	public void jump() {
		b.jump();
		AudioManager.getInstance().playFromPath(SOUND_PATH);
	}

	/**
	 * @see BouncingBall
	 */
	@Override
	public void update(Stream<AbstractPlatform> s) {
		b.update(s);
		facing = b.getFacing();
		setPosition(b.getX(), b.getY());
	}

	/**
	 * the various animation types of the ball
	 */
	private enum Animation{
		/** the ball bouncing towards west */
		BOUNCE_LEFT("bounce_left"),
		/** the ball bouncing towards east */
		BOUNCE_RIGHT("bounce_right");

		/**
		 * their frames
		 */
		private Image[] frames;

		/**
		 * private constructor
		 * @param folder the folder of the frames
		 */
		private Animation(String folder) {
			frames = Utility.loadAnimation(Path.of("resources", "images", "enemies", "bouncingball", folder));
		}
	}

}
