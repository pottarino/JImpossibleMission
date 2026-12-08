package model.entities;

import java.util.List;
import java.util.stream.Stream;

import model.Timer;
import model.collisions.BoundingBox;
import model.scenario.AbstractPlatform;

/**
 * Concrete AbstractBouncingBall.
 * The ball follows the player and bounces towards him when he is on its floor
 * @author Francesco Signori
 */
public class BouncingBall extends AbstractBouncingBall {

	/**
	 * general dimension
	 */
    public static final int BOUNCING_BALL_WIDTH = 64, BOUNCING_BALL_HEIGHT = 64;
    /**
     * general stats
     */
    public static final int X_SPEED = 3, JUMP_STRENGTH = -20, GRAVITY = 2;

    /**
     * the rest time of the ball
     */
    private int restTime;
    /**
     * current y speed of the ball
     */
    private int ySpeed;
    /**
     * timer that counts how many time has elapsed since the last bounce
     */
    private Timer sinceLastBounce;

    /**
     * Constructor method
     * @param x the x position 
     * @param y the y position
     * @param restTime the rest time of the ball
     */
    public BouncingBall(int x, int y, int restTime) {
        super(x, y, BOUNCING_BALL_WIDTH, BOUNCING_BALL_HEIGHT);
        this.restTime = restTime;
        sinceLastBounce = new Timer();
        super.onGround = true;
    }

    /**
     * updates the logic of the ball movement
     * @param ps The platforms in the level
     */
    @Override
    public void update(Stream<AbstractPlatform> ps) {
        if (isTherePlayer()) {
            seekPlayer();
            if (sinceLastBounce.getTime() >= restTime) {
                jump();
            }
        }
        move(ps);
    }

    /**
     * checks if the player is nearby
     * @return true if the player is nearby
     */
    public boolean isTherePlayer() {
        int ballY = this.getY();
        int playerY = Player.getInstance().getY();
        int threshold = 80;
        return Math.abs(ballY - playerY) <= threshold;
    }

    /**
     * makes the ball move towards the player
     */
    @Override
    public void move(Stream<AbstractPlatform> abstractPlatforms) {
        List<AbstractPlatform> platformList = abstractPlatforms.toList();
        ySpeed += GRAVITY;

        BoundingBox nextBounds = new BoundingBox(x + X_SPEED * facing.VECTOR, y + ySpeed, width, height, BoundingBox.Type.ROUND);

        boolean collidedBelow = platformList.stream()
            .filter(platform -> nextBounds.intersects(platform.getBounds()) && ySpeed > 0)
            .findFirst()
            .map(platform -> {
                y = platform.getBounds().getY() - height;
                ySpeed = 0;
                setPosition(x, y);
                onGround = true;
                return true;
            })
            .orElse(false);

        boolean collidedAbove = platformList.stream()
            .filter(platform -> nextBounds.intersects(platform.getBounds()) && ySpeed < 0)
            .findFirst()
            .map(platform -> {
                y = platform.getBounds().getY() + platform.getBounds().getHeight();
                ySpeed = 0;
                setPosition(x, y);
                return true;
            })
            .orElse(false);

        if (!collidedBelow && !collidedAbove) {
            setPosition(x + X_SPEED * facing.VECTOR, y + ySpeed);
            onGround = false;
        }
    }

    /**
     * seeks the player
     */
    @Override
    public void seekPlayer() {
        facing = Player.getInstance().getX() >= x ? Direction.EAST : Direction.WEST;
    }

    /**
     * makes the ball jump
     */
    public void jump() {
        if (onGround) {
            ySpeed = JUMP_STRENGTH;
            sinceLastBounce.reset();
        }
    }
}
