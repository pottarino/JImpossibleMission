package model.entities;

import java.util.Optional;

import model.Level;
import model.Model;
import model.Model.InstanceNotCreatedException;
import model.collisions.BoundingBox;
import model.collisions.Collidable;
import model.collisions.Interactable;
import model.scenario.AbstractComputer;
import model.scenario.AbstractExitDoor;
import model.scenario.AbstractFurniture;
import model.scenario.AbstractLift;
import model.scenario.AbstractPlatform;

/**
 * "The world is mine!"
 * Player class is created using a Singleton pattern, since this is a single-player game.
 * @author Francesco Signori
 */
public class Player extends AbstractPlayer implements Collidable{
	
	/**
	 * Player instance
	 */
	private static Player instance;
	
	/**
	 * Player starting position
	 */
	public static final int PLAYER_STARTING_X = 0, PLAYER_STARTING_Y = 0;
	
	/**
	 * Player height and width
	 */
	public static final int PLAYER_WIDTH = 64, PLAYER_HEIGHT = 64;
	
	/**
	 * Player statistics
	 */
	public static final int PLAYER_Y_JUMP_STRENGTH = -16, PLAYER_X_JUMP_STRENGTH = 5, SPEED = 5;
	
	/**
	 * the gravity of the player
	 */
	public static final int GRAVITY = 1;
	
	/**
	 * current instance speed, on y and x
	 */
	private int ySpeed, xSpeed;

	/**
	 * instance current status
	 */
	private boolean onGround, jumping, moving, resetting, dead, falling;
	
	private boolean canJump = true, canMoveRight = true, canMoveLeft = true, canMoveUp = true, canMoveDown = true;
	
	/**
	 * if the player is inspecting
	 */
	private boolean inspecting;
	
	/**
	 * when the player has started inspecting
	 */
	private Long inspectingStartTime = -1L;
	
	/**
	 * The lives of the player. Starts with 20.
	 */
	private int lives = 20;
	
	/**
	 * the nearest lift (can be null)
	 */
	private AbstractLift nearestLift;
	
	/**
	 * player's nearest furniture (can be null)
	 */
	private AbstractFurniture nearestFurniture; 
	
	/**
	 * The computer of the game (can be null)
	 */
	private AbstractComputer nearestComputer;
	
	/**
	 * the exitDoor of the level (can be null)
	 */
	private AbstractExitDoor door;
	
	private int cards;


	/**
	 * Player private constructor
	 */
	private Player() {
		super(PLAYER_STARTING_X, PLAYER_STARTING_Y);
	}
	
	/**
	 * gets the Player instance
	 * @return the unique Player instance
	 */
	public synchronized static Player getInstance() {
		if(instance == null) {
			instance = new Player();
		}
		return instance;
	}
	
	/**
	 * checks if the instance is colliding with another Collidable
	 * @param c the other Collidable
	 * @return if they are colliding
	 */
	public boolean checkCollisions(Collidable c) {
		return getBounds().intersects(c.getBounds());
	}

	/**
	 * Checks if the instance is over another AbstractPlatform
	 * @param p the platform
	 * @return if the player is on the platform
	 */
	public boolean checkOnTop(AbstractPlatform p) {
        return getBounds().onTop(p.getBounds(), 5);
	}

	/**
	 * Makes the instance jump if he is on the ground
	 */
	public void jump() {
		if(onGround && !jumping && canJump) {
			sendMessage("JUMPING");
			 setySpeed(PLAYER_Y_JUMP_STRENGTH);
			 setxSpeed(facing.VECTOR*(SPEED + PLAYER_X_JUMP_STRENGTH));
			 jumping = true;
			onGround = false;
		}
	}

	/**
	 * Makes the instance fall if he is not on the ground
	 * @param stream the stream of the platforms where the player could hover
	 */
	public void fall() {
		ySpeed += GRAVITY;
		if(ySpeed > 0 && falling) sendMessage("FALLING");
	}

	/**
	 * Makes the instance land: the jump and the fall end and the vertical speed is reset.
	 * The animation goes back to idle only if the player was in the air
	 */
	public void land() {
		if(falling || jumping) sendMessage("IDLE");
		falling = false;
		jumping = false;
		onGround = true;
		ySpeed = 0;
	}
	
	public void interactWithComputer() {
		if(nearestComputer != null)
			nearestComputer.interact();
	}
	
	/**
	 * makes the nearest lift raise
	 */
	public void raiseLift() {
		if(nearestLift != null) {
			nearestLift.lift(Direction.NORTH);
		}
	}
	
	/**
	 * makes the nearest lift lower
	 */
	public void lowerLift() {
		if(nearestLift != null && getBounds().completelyOnTop(nearestLift.getBounds(), 5)) {
			nearestLift.lift(Direction.SOUTH);
		}
	}
	
	/**
	 * checks if the nearest lift (if present) is being lifted
	 * @return
	 */
	public boolean isLifting() {
		return nearestLift != null && nearestLift.isLifting();
	}
	
	/**
	 * checks if the nearest lift (is present) was lifting last frame
	 * @return
	 */
	public boolean wasLifting() {
		return nearestLift != null && nearestLift.wasLifting();
	}
	
	/**
	 * Interacts with the door if it is near and visible
	 */
	public void openDoor() {
		interactWith(door);
	}
	/**
	 * makes the instance move leftwards
	 */
	public void moveLeft() {
		if(!jumping && canMoveLeft) {
			setPosition(getX() - SPEED, getY());
			facing = Direction.WEST;
			moving = true;
			if(!falling) sendMessage("MOVE LEFT");
		}
	}
	
	/**
	 * makes the instance move rightwards
	 */
	public void moveRight() {
		if(!jumping && canMoveRight) {
			setPosition(getX() + SPEED, getY());
			facing = Direction.EAST;
			moving = true;
			if(!falling) sendMessage("MOVE RIGHT");
		}
	}

	/**
	 * resets the instance and lowers by 1 the player's lives
	 */
	public void reset() {
		dead = false;
		ySpeed = 0;
		xSpeed = 0;
		resetting = false;
		jumping = false;
		setPosition(PLAYER_STARTING_X, PLAYER_STARTING_Y);
		stopInspecting();
		lives--;

	}
	
	/**
	 * I assure that the instance can't go outside the level bounds
	 */
	@Override
	@SuppressWarnings("deprecation")
	public void setPosition(int x, int y) {
		super.y = y;
		super.x = Math.max(0, Math.min(x, Level.BORDERS.getWidth() - PLAYER_WIDTH));
		setChanged(); // the GameObject has moved
		notifyObservers(); // notify observers to repaint
	}
	
	/**
	 * sets the instance on ground (or not)
	 * @param onGround the new onGround value
	 */
	public void setOnGround(boolean onGround) {
		this.onGround = onGround;
	}
	
	/**
	 * sets the nearest lift
	 * @param l the nearest lift
	 */
	public void setNearestLift(AbstractLift l) {
		nearestLift = l;
	}
	
	/**
	 * player instance bounds getter
	 * @return the BoundingBox if the instance
	 */
	public BoundingBox getBounds() {
		return new BoundingBox(x, y, PLAYER_WIDTH, PLAYER_HEIGHT);
	}

	/**
	 * Getter for the optional of the nearest lift
	 * @return the nearest lift
	 */
	public Optional<AbstractLift> getNearestLift() {
		return Optional.ofNullable(nearestLift);
	}
	
	/**
	 * @return true if the instance is on the ground, else false
	 */
	public boolean isOnGround() {
		return onGround;
	}
	
	/**
	 * checks if the Player is outside the borders of the level
	 * @return if the player is in game
	 */
	public boolean isInGame() {
		return getY() < Level.BORDERS.getHeight();
	}
	
	
	/**
	 * Lives getter
	 * @return the remaining Lives of the player
	 */
	public int getLives() {
		return lives;
	}
	
	/**
	 * resets the player position
	 */
	public void resetPosition() {
		setPosition(Player.PLAYER_STARTING_X, Player.PLAYER_STARTING_Y);
	}
	
	/**
	 * interacts with an interactable item
	 * @param i the interactable item
	 */
	public void interactWith(Interactable i) {
		if(i != null && i instanceof Collidable && getBounds().intersects(((Collidable) i).getBounds()))
			i.interact();
	}
	
	/**
	 * sets the nearest furniture
	 * @param t the nearest furniture
	 */
	public void setNearestFurniture(AbstractFurniture t) {
		if(!dead) nearestFurniture = t;
	}
	
	/**
	 * gets an optional of the nearest furniture
	 * @return the optional of the nearest furniture
	 */
	public Optional<AbstractFurniture> getNearestFurniture() {
		return Optional.ofNullable(nearestFurniture);
	}

	/**
	 * gets an optional of the door
	 * @return the optional of the door
	 */
	public Optional<AbstractExitDoor> getDoor() {
		return Optional.ofNullable(door);
	}

	/**
	 * sets the nearest door
	 * @param door the door
	 */
	public void setDoor(AbstractExitDoor door) {
		this.door = door;
	}

	/**
	 * checks if the player has successfully inspected a furniture
	 */
	public void successfullyInspected() {
		if(!inspecting) return;
		if(nearestFurniture != null &&
				System.currentTimeMillis() - inspectingStartTime >= nearestFurniture.getType().getInspectingTime() * 1000L) {
			try {
				Model.getInstance().removeItem(nearestFurniture);
			} catch (InstanceNotCreatedException e) {
				e.printStackTrace();
			}
			nearestFurniture.successfullyInteracted().ifPresent(c -> cards = cards + 1);
			nearestFurniture = null;
			stopInspecting();
		}
	}

	/**
	 * inspects a furniture
	 */
	@SuppressWarnings("deprecation")
	public void inspectFurniture() {
		if(getNearestFurniture().isPresent() && !dead) {
			inspectingStartTime = System.currentTimeMillis();
			inspecting = true;
			nearestFurniture.interact();
			setChanged();
			notifyObservers(nearestFurniture);
		}
	}
	
	/**
	 * gets when the player has started inspecting
	 * @return the start time of the inspecting
	 */
	public long getInspectingStartTime() {
		return inspectingStartTime;
	}
	
	/**
	 * checks if the player is inspecting
	 * @return true if he is inspecting
	 */
	public boolean isInspecting() {
		return inspecting;
	}
	
	/**
	 * stops the inspecting
	 */
	public void stopInspecting() {
		inspecting = false;
		inspectingStartTime = -1L;
		nearestFurniture = null;
		sendMessage("STOP INSPECTING");
	}
	
	/** 
	 * gets how many cards has the player
	 * @return the cards number
	 */
	public int getCards() {
		return cards;
	}

	/**
	 * checks if the lifting is still valid
	 * @return true if it is valid
	 */
	public boolean isLiftingValid() {
		return nearestLift != null && nearestLift.isStillValid();
	}


	/**
	 * makes the player stop moving
	 */
	@Override
	public void stopMoving() {
		moving = false;
		if(!jumping) sendMessage("STOP MOVING");
		
	}
	
	/**
	 * sends a message to the observers
	 * @param message
	 */
	@SuppressWarnings("deprecation")
	public void sendMessage(String message) {
		setChanged();
		notifyObservers(message);
	}
	
	/**
	 * checks if the player is moving
	 * @return if the player is moving
	 */
	public boolean isMoving() {
		return moving;
	}
	
	/**
	 * gets the facing direction of the player
	 */
	public Direction getFacing() {
		return facing;
	}

	/**
	 * checks if the player is resetting
	 * @return true if he is
	 */
	public boolean isResetting() {
		return resetting;
	}

	/**
	 * sets the player to the resetting state
	 * @param resetting the new state
	 */
	public void setResetting(boolean resetting) {
		if(resetting && !this.resetting) sendMessage("RESET");
		this.resetting = resetting;
	}

	/**
	 * checks if the player is dead
	 * @return
	 */
	public boolean isDead() {
		return dead;
	}

	/**
	 * sets a new state for the dead condition
	 * @param dead the new state
	 */
	public void setDead(boolean dead) {
		this.dead = dead;
	}

	/**
	 * sets the lives of the player
	 * @param lives2 the new lives
	 */
	public void setLives(int lives2) {
		lives = lives2;
		
	}

	/**
	 * getter for the y speed of the player
	 * @return the y speed
	 */
	public int getySpeed() {
		return ySpeed;
	}

	/**
	 * setter of the y speed of the player
	 * @param ySpeed the new yspeed
	 */
	public void setySpeed(int ySpeed) {
		this.ySpeed = ySpeed;
	}

	/**
	 * getter for the x speed of the player
	 * @return the x speed
	 */
	public int getxSpeed() {
		return xSpeed;
	}

	/**
	 * setter of the x speed of the player
	 * @param xSpeed the new xSpeed
	 */
	public void setxSpeed(int xSpeed) {
		this.xSpeed = xSpeed;
	}

	/**
	 * sets if the player is jumping or not
	 * @param b jumping?
	 */
	public void setJumping(boolean b) {
		jumping = b;
	}

	/**
	 * checks if the player is jumping
	 * @return
	 */
	public boolean isJumping() {
		return jumping;
	}

	/**
	 * checks if the player can move right
	 * @return if the player can move right
	 */
	public boolean canMoveRight() {
		return canMoveRight;
	}

	/**
	 * sets if the player can move right
	 * @param canMoveRight if he can
	 */
	public void setCanMoveRight(boolean canMoveRight) {
		this.canMoveRight = canMoveRight;
	}


	/**
	 * checks if the player can move left
	 * @return if the player can move left
	 */
	public boolean canMoveLeft() {
		return canMoveLeft;
	}

	/**
	 * sets if the player can move left
	 * @param canMoveLeft if he can
	 */
	public void setCanMoveLeft(boolean canMoveLeft) {
		this.canMoveLeft = canMoveLeft;
	}

	/**
	 * checks if the player can move up
	 * @return if the player can move up
	 */
	public boolean canMoveUp() {
		return canMoveUp;
	}

	/**
	 * sets if the player can move up
	 * @param canMoveUp if he can
	 */
	public void setCanMoveUp(boolean canMoveUp) {
		this.canMoveUp = canMoveUp;
	}

	/**
	 * checks if the player can move down
	 * @return if the player can move down
	 */
	public boolean canMoveDown() {
		return canMoveDown;
	}

	/**
	 * sets if the player can move down
	 * @param canMoveDown if he can
	 */
	public void setCanMoveDown(boolean canMoveDown) {
		this.canMoveDown = canMoveDown;
	}

	/**
	 * checks if the player is falling
	 * @return if he is falling
	 */
	public boolean isFalling() {
		return falling;
	}

	/**
	 * sets if the player is falling
	 * @param falling if he is falling
	 */
	public void setFalling(boolean falling) {
		this.falling = falling;
	}
	
	/**
	 * sets the number of cards of the player
	 * @param n the new number
	 */
	public void setCards(int n) {
		cards = n;
	}

	/**
	 * checks if the player can jump
	 * @return if he can
	 */
	public boolean canJump() {
		return canJump;
	}

	/**
	 * sets if the player can jump
	 * @param canJump if he can
	 */
	public void setCanJump(boolean canJump) {
		this.canJump = canJump;
	}

	/**
	 * sets the nearest computer of the player
	 * @param computer the computer
	 */
	public void setNearestComputer(AbstractComputer computer) {
		this.nearestComputer = computer;
	}
	
	/**
	 * gets the nearest computer of the player (can be null)
	 * @return the nearest computer
	 */
	public AbstractComputer getNearestComputer() {
		return nearestComputer;
	}
}

