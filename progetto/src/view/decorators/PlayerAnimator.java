package view.decorators;

import java.awt.Image;
import java.nio.file.Path;
import java.util.Observable;
import java.util.Observer;
import controller.Avatar;
import controller.JImpossibleMission;
import model.entities.Direction;
import model.entities.Player;
import view.AnimatedAvatar;
import view.AnimatedAvatar.AvatarAnimation;
import view.View;
import view.supplementaries.AudioManager;
import view.supplementaries.Drawable;

/**
 * Animates the player
 * The decorator pattern here is NOT applied!
 * Singleton pattern!
 */
@SuppressWarnings("deprecation")
public class PlayerAnimator implements Drawable, Observer{

	/**
	 * the only instance of the player animator
	 */
	private static PlayerAnimator instance;

	/**
	 * the player instance
	 */
	private static Player p = Player.getInstance();

	/**
	 * position coordinate
	 */
	private int x, y;

	/**
	 * which animation sprite is being displayed
	 */
	private int showing;

	/**
	 * the avatar of the user
	 */
	private AnimatedAvatar avatar;
	/**
	 * the animation image array
	 */
	private Image[] animation;
	/**
	 * the current animation that is being played
	 */
	private AvatarAnimation currentAnimation = AvatarAnimation.IDLE;
	/**
	 * the sprite that is being displayed
	 */
	private Image sprite;

	/**
	 * the folder of the player sounds
	 */
	private static final Path SOUNDS_PATH = Path.of("resources", "audio", "player");

	/**
	 * plays a sound by his filename
	 * @param soundName the path of the sound inside the player sounds folder
	 */
	private void playSound(String soundName) {
		AudioManager.getInstance().playFromPath(SOUNDS_PATH.resolve(soundName));
	}

	/**
	 * constructor method
	 */
	private PlayerAnimator() {
		if(View.DEBUG) System.out.println("Creating the player animator...");
		this.avatar = AnimatedAvatar.getAnimatedVersion(JImpossibleMission.getUser().get().getAvatar());
		animation = avatar.getAnimation(currentAnimation);
		p.addObserver(this);
		if(View.DEBUG) System.out.println("Finished!");
	}

	/**
	 * instance getter
	 * @return the instance of the player animator
	 */
	public static synchronized PlayerAnimator getInstance() {
		if(instance == null) {
			instance = new PlayerAnimator();
		}
		return instance;
	}

	/**
	 * avatar setter
	 * @param avatar the avatar to set
	 */
	public void setAvatar(Avatar avatar) {
		this.avatar = AnimatedAvatar.getAnimatedVersion(avatar);
		this.currentAnimation = AvatarAnimation.IDLE;
		this.animation = this.avatar.getAnimation(currentAnimation);
		this.sprite = animation[0];
	}

	/**
	 * sets the animation to display
	 * @param newAnimation the new animation
	 */
	public void setAnimation(AvatarAnimation newAnimation) {
		if(newAnimation == currentAnimation) return;
		this.currentAnimation = newAnimation;
		this.animation = avatar.getAnimation(currentAnimation);
		showing = 0;
		sprite = this.animation[showing];
	}

	/**
	 * image getter
	 */
	@Override
	public Image getImage() {
		return sprite;
	}

	/**
	 * sets the moving left animation
	 */
	public void moveLeft() {
		setAnimation(AvatarAnimation.MOVE_LEFT);
	}

	/**
	 * sets the moving right animation
	 */
	public void moveRight() {
		setAnimation(AvatarAnimation.MOVE_RIGHT);
	}

	/**
	 * sets the jump animation
	 */
	public void jump() {
		if(p.getFacing() == Direction.EAST) setAnimation(AvatarAnimation.JUMP_RIGHT);
		else setAnimation(AvatarAnimation.JUMP_LEFT);
		playSound("jump.wav");
	}

	/**
	 * sets the dying animation
	 */
	public void reset() {
		if(currentAnimation == AvatarAnimation.IDLE || currentAnimation == AvatarAnimation.DIE) {
			setAnimation(AvatarAnimation.DIE);
			return;
		}
		if(p.getFacing() == Direction.EAST) setAnimation(AvatarAnimation.DIE_RIGHT);
		else setAnimation(AvatarAnimation.DIE_LEFT);
		playSound(avatar.avatar.name + "/death.wav");
	}

	/**
	 * sets the falling animation
	 */
	public void falling() {
		if(p.getFacing() == Direction.EAST) setAnimation(AvatarAnimation.FAJR);
		else setAnimation(AvatarAnimation.FAJL);
	}

	/**
	 * sets the touch ground animation
	 */
	public void touchGround() {
		if(p.getFacing() == Direction.EAST) setAnimation(AvatarAnimation.TGR);
		else setAnimation(AvatarAnimation.TGL);
	}

	/**
	 * updates the player animator by receiving a message from the player, setting the animation
	 */
	@Override
	public void update(Observable o, Object arg) {
		setPosition(p.getX(), p.getY());
		if(arg instanceof String command) {
			if(View.DEBUG) System.out.println("RECEIVED COMMAND " + command);
			switch(command) {
			case "IDLE", "STOP MOVING" -> stopMoving();
			case "MOVE LEFT" -> moveLeft();
			case "MOVE RIGHT" -> moveRight();
			case "JUMPING" -> jump();
			case "FALLING", "FALL" -> falling();
			case "STOP FALLING" -> touchGround();
			case "RESET" -> reset();
			default -> {}
			}
		}
	}

	/**
	 * updates the animation's sprites
	 */
	public void updateSprite() {
		if(isDying() && showing == animation.length - 1) setAnimation(AvatarAnimation.IDLE);
		showing = showing == animation.length - 1 ? 0 : showing + 1;
		sprite = animation[showing];
	}

	/**
	 * private helper that checks if a dying animation is being played
	 * @return true if the player is dying
	 */
	private boolean isDying() {
		return currentAnimation == AvatarAnimation.DIE || currentAnimation == AvatarAnimation.DIE_LEFT
				|| currentAnimation == AvatarAnimation.DIE_RIGHT;
	}

	/**
	 * sets the idle animation
	 */
	public void stopMoving() {
		setAnimation(AvatarAnimation.IDLE);
	}

	/**
	 * position setter
	 * @param x the x position
	 * @param y the y position
	 */
	public void setPosition(int x, int y) {
		this.x = x;
		this.y = y;
	}

	/**
	 * x position getter
	 * @return x position
	 */
	public int getX() {
		return x;
	}

	/**
	 * y position getter
	 * @return the y position
	 */
	public int getY() {
		return y;
	}


}
