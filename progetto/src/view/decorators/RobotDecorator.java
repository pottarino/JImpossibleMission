package view.decorators;

import java.awt.Image;
import java.nio.file.Path;
import java.util.Optional;
import model.entities.AbstractRay;
import model.entities.AbstractRobot;
import model.entities.Direction;
import model.entities.Ray;
import model.entities.Robot;
import view.supplementaries.Drawable;
import view.supplementaries.Utility;

/**
 * The robot decorator
 * decorator pattern!
 */
public class RobotDecorator extends AbstractRobot implements Drawable {

	/**
	 * the displayed sprite
	 */
	private Image sprite;
	/**
	 * the robot to display
	 */
	private Robot r;
	/**
	 * the current animation
	 */
	private RobotAnimation current;
	/**
	 * the displayed animation sprites
	 */
	private Image[] animation;
	/**
	 * the idx of the animation displayed sprite
	 */
	private int showing;

	/**
	 * the decorated version of the ray that the robot is firing (can be null)
	 */
	private RayDecorator ray;

	/**
	 * constructor method
	 * @param r the robot to decorate
	 */
	public RobotDecorator(Robot r) {
		super(r.getX(), r.getY(), Robot.ROBOT_WIDTH, Robot.ROBOT_HEIGHT, r.getLeftX(),
				r.getRightX(),r.getAttackingTime(), r.getRestingTime(), r.getFacing());
		this.r = r;
		animation = new Image[0];
		setAnimation(RobotAnimation.WALK_RIGHT);
	}

	/**
	 * sprite image getter
	 */
	@Override
	public Image getImage() {
		return sprite;
	}

	/**
	 * sets the animation of the robot
	 * @param newAnimation the animation to play
	 */
	public void setAnimation(RobotAnimation newAnimation) {
		if(current != newAnimation) {
			showing = 0;
			animation = newAnimation.animationFrame;
			current = newAnimation;
			sprite = animation[showing];
		}
	}

	/**
	 * updates the animation sprites
	 */
	public void updateAnimation() {
		showing = showing == animation.length - 1 ? 0 : showing + 1;
		sprite = animation[showing];
	}

	/**
	 * sets the walking animation
	 */
	private void setWalking() {
		RobotAnimation toSet = facing == Direction.EAST ? RobotAnimation.WALK_RIGHT : RobotAnimation.WALK_LEFT;
		setAnimation(toSet);
	}

	/**
	 * sets the firing animation
	 */
	private void setFiring() {
		RobotAnimation toSet = facing == Direction.EAST ? RobotAnimation.FIRE_RIGHT : RobotAnimation.FIRE_LEFT;
		setAnimation(toSet);
	}

	/**
	 * @see Robot
	 */
	@Override
	public void move() {
		r.move();
		setWalking();
		setPosition(r.getX(), r.getY());
	}

	/**
	 * @see Robot
	 */
	@Override
	public void rest() {
		if(r.isResting() && r.canMove()) move();
		else {
			r.rest();
			facing = r.getFacing();
		}
	}

	/**
	 * @see Robot
	 */
	@Override
	public Optional<AbstractRay> getRay() {
		Optional<AbstractRay> fired = r.getRay();
		if(fired.isEmpty()) {
			ray = null;
			return Optional.empty();
		}
		setFiring();
		if(ray == null || !ray.decorates(fired.get())) ray = new RayDecorator((Ray) fired.get());
		return Optional.of(ray);
	}

	/**
	 * @see Robot
	 */
	@Override
	public void updateRobot() {
		r.updateRobot();
		facing = r.getFacing();
	}

	/**
	 * the Robot animations enumeration
	 */
	private enum RobotAnimation{
		/** the robot walking towards east */
		WALK_RIGHT("walk_right"),
		/** the robot firing towards east */
		FIRE_RIGHT("fire_right"),
		/** the robot walking towards west */
		WALK_LEFT("walk_left"),
		/** the robot firing towards west */
		FIRE_LEFT("fire_left");

		/**
		 * the animation frames
		 */
		private Image[] animationFrame;

		/**
		 * constructor method
		 * @param folder the folder of the frames
		 */
		private RobotAnimation(String folder) {
			animationFrame = Utility.loadAnimation(Path.of("resources", "images", "enemies", "robot", folder));
		}
	}

}
