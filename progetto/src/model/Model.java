package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Stream;
import model.collisions.BoundingBox;
import model.entities.AbstractBouncingBall;
import model.entities.AbstractRay;
import model.entities.Enemy;
import model.entities.AbstractRobot;
import model.entities.Player;
import model.scenario.AbstractCard;
import model.scenario.AbstractFurniture;
import model.scenario.AbstractLift;
import model.scenario.AbstractPlatform;
import model.scenario.Lift;


/**
 * The Model class uses a modified (by me) singleton pattern
 * it has to update the logic and make level and player communicate
 * The model is built via a Level instance @see Level
 * To change level, Model must be reset with his own reset() method and then re-created
 * @author Francesco Signori
 */

public class Model{
	
	/**
	 * the enemies are stopped for 5 seconds
	 */
	private static final int ENEMIES_STOP_TIME = 5;

	/**
	 * how many frames the player stays dead before being resetted
	 */
	private static final int RESETTING_FRAMES = 20;

	/**
	 * debug var visible in console
	 */
	public static final boolean DEBUG = false;
	
	/**
	 * if the instance has been created
	 */
	private static boolean created = false;
	
	/**
	 * The referring level instance
	 */
	private Level level;
	
	/**
	 * Model's only instance
	 */
	private static Model instance;
	
	/**
	 * how many time has elapsed since the player has been resetted
	 */
	private int resettingSince;
	
	/**
	 * timer for when enemies are stopped
	 */
	private Timer enemiesStopped;
	
	/**
	 * player instance
	 */
	private Player player;
	
	/**
	 * private constructor
	 */
	private Model(Level level) {
		player = Player.getInstance();
		created = true;
		this.level = level;
	}
	
	
	/**
	 * The method that gives the single instance of Model based off a level
	 * @param level the level
	 * @return Model instance
	 */
	public static synchronized Model getInstance(Level level) {
		if(instance == null) {
			instance = new Model(level);
		}
		return instance;
	}
	
	/**
	 * The method that gives the already created instance of the Model.
	 * If the instance has not been created, an InstanceNotCreatedException will be raised
	 * @return the Model instance
	 * @throws InstanceNotCreatedException
	 */
	public static synchronized Model getInstance() throws InstanceNotCreatedException{
		if(instance != null) return instance;
		else throw new InstanceNotCreatedException();
	}
	
	/**
	 * The main method. This uses all the other methods to update
	 * correctly the game logic every time it is called
	 */
	public void update() {
		simpleUpdate();
		updateScenario();
		updatePlayer();
		updateEnemies();	
	}
	
	/**
	 * stops the enemies for the enemies stopped time
	 */
	public void stopEnemies() {
		enemiesStopped = new Timer();
	}

	/**
	 * tries to make the door appear
	 */
	public void gameWon() {
		makeDoorAppear();
	}
	
	/**
	 * makes the door appear if conditions are met
	 */
	public void makeDoorAppear() {
		level.getExitDoor().setVisible(getItems(AbstractFurniture.class).findAny().isEmpty());
	}
	
	/**
	 * checks if the level has been completed
	 * @return if the level has been completed
	 */
	public boolean hasBeenCompleted() {
		return level.completed();
	}
	

	/**
	 * A method useful to get all the items of a certain type in the level.
	 * It works on a copy of the items, so the level can be modified while the stream is consumed
	 * @param <T> the type of the items
	 * @param type the class of the items
	 * @return the items Stream
	 */
	public <T> Stream<T> getItems(Class<T> type){
		return new ArrayList<>(level.getItems()).stream()
				.filter(type::isInstance)
				.map(type::cast);
	}

	/**
	 * A method useful to get the platforms in the level
	 * @return the platform Stream
	 */
	public Stream<AbstractPlatform> getPlatforms(){
		return getItems(AbstractPlatform.class);
	}

	
	/**
	 * A method useful to get all the Robots in the level
	 * @return the Robots stream
	 */
	public Stream<AbstractRobot> getRobots(){
		return getItems(AbstractRobot.class);
	}
	
	/**
	 * Call the rest() method on every robot in the level 
	 * @see AbstractRobot
	 */
	public void makeRobotsRest() {
		getRobots().forEach(x -> x.rest());
	}
	
	/**
	 * Summons the rays of the robots in the level that are able to attack.
	 * A ray is added only once, even if the robot keeps attacking for many frames
	 * @see AbstractRobot, AbstractRay
	 */
	public void makeRobotsAttack() {
		getRobots()
		.map(AbstractRobot::getRay)
		.flatMap(Optional::stream)
		.filter(r -> !level.getItems().contains(r))
		.forEach(level::addItem);
	}

	
	/**
	 * Calls the updateRobot() method on every Robot
	 * @see AbstractRobot
	 */
	public void updateRobots() {
		makeRobotsRest();
		makeRobotsAttack();
		getRobots().forEach(x -> x.updateRobot());
	}

	/**
	 * Checks for every Ray if it is still valid, with the invalid() method
	 * if the ray is invalid, it is removed
	 * @see AbstractRay
	 */
	public void updateRays() {
		getItems(AbstractRay.class)
		.filter(AbstractRay::invalid)
		.forEach(level::removeItem);
	}

	/**
	 * Checks if a ball is on the ground
	 * @param b the ball
	 * @return true if the ball is over a platform
	 * @see AbstractBouncingBall
	 */
	public boolean isBallOnGround(AbstractBouncingBall b) {
		return getPlatforms()
				.anyMatch(b::checkOnTop);
	}

	/**
	 * Supplementary method that calls all the update methods of the enemies
	 */
	public void updateEnemies() {
		if(player.isDead() || (enemiesStopped != null && enemiesStopped.getTime() <= ENEMIES_STOP_TIME)) return;
		updateRobots();
		updateRays();
		updateBouncingBalls();
	}
	
	/**
	 * resets the lifts to their initial position
	 */
	public void makeLiftsGoBack() {
		getItems(AbstractLift.class)
		.forEach(AbstractLift::backToDefault);
	}
	
	/**
	 * sets the player's nearest door if conditions are met
	 */
	public void setDoor() {
		if(level.getExitDoor().isVisible() &&
				player.getBounds().intersects(level.getExitDoor().getBounds()))
			player.setDoor(level.getExitDoor());
		else player.setDoor(null);
	}

	/**
	 * Calls the method update() on every BouncingBall
	 * @see AbstractBouncingBall
	 */
	public void updateBouncingBalls() {
		getItems(AbstractBouncingBall.class)
		.forEach(x -> x.update(getPlatforms()));
	}
	
	/**
	 * Checks if the player is on the ground
	 * @see Player, AbstractPlatform
	 * @return boolean
	 */
	public boolean isPlayerOnGround() {
		return getPlatforms()
				.anyMatch(player::checkOnTop);
	}
	
	/**
	 * Checks if the player is dead
	 * the player dies by colliding with an enemy or by falling down the map
	 * @return boolean
	 */
	public boolean isPlayerDead() {
		return !player.isInGame() || getItems(Enemy.class)
				.anyMatch(player::checkCollisions);
	}

	/**
	 * makes the player fall when he is not on the ground! ( and more )
	 */
	public void makePlayerFall() {
	    boolean wasFalling = player.isFalling();
	    
	    if(player.isLifting() || player.wasLifting()) return;

	    // check if the player is on the ground
	    if (isPlayerOnGround()) {
	        // a jump that has just started (going up) must go on,
	        // but a player who is coming down onto the ground has landed
	        if (!player.isJumping() || player.getySpeed() >= 0) {
	            player.land();
	            player.setxSpeed(0);
	        } else {
	            player.setOnGround(true);
	            player.setFalling(false);
	        }
	        return;
	    }

	    // player is not on the ground
	    player.setOnGround(false);

	    // predict vertical and horizontal collisions
	    BoundingBox futureHeight = new BoundingBox(
	        player.getX(),
	        player.getY() + player.getySpeed(),
	        Player.PLAYER_WIDTH,
	        Player.PLAYER_HEIGHT
	    );

	    BoundingBox futureSide = new BoundingBox(
	        player.getX() + player.getxSpeed(),
	        player.getY(),
	        Player.PLAYER_WIDTH,
	        Player.PLAYER_HEIGHT
	    );

	    // check vertical collision
	    Optional<AbstractPlatform> hitHeight = getPlatforms()
	        .filter(p -> p.getBounds().intersects(futureHeight))
	        .findFirst();

	    // check horizontal collision with vertical alignment
	    Optional<AbstractPlatform> hitSide = getPlatforms()
	        .filter(p -> p.getBounds().intersects(futureSide) &&
	                     BoundingBox.areVerticallyAligned(futureSide, p.getBounds()))
	        .findFirst();

	    // handle horizontal collision: stop movement
	    hitSide.ifPresent(hs -> player.setxSpeed(0));

	    // handle vertical collision
	    if (hitHeight.isPresent()) {
	        BoundingBox platformBounds = hitHeight.get().getBounds();

	        // player is landing on top of the platform
	        if (player.getY() + Player.PLAYER_HEIGHT <= platformBounds.getY() + 1) {
	            player.land();
	        }
	        // player hits the platform from below
	        else if (player.getY() >= platformBounds.getY() + platformBounds.getHeight() - 1) {
	            player.setySpeed(0);
	        }
	        // side collision with platform
	        else {
	            player.fall(); // apply gravity
	        }
	    } else {
	        // no collision: keep falling
	        player.setFalling(true);
	        player.fall();
	        if (wasFalling) {
	            player.sendMessage("FALLING");
	        }
	    }
	}


	/**
	 * sets the player's capabilities of moving horizontally
	 */
	public void updatePlayerHorizontalMovement() {
	    final int futureXRight = player.getX() + Player.SPEED;
	    final int futureXLeft = player.getX() - Player.SPEED;
	    final int y = player.getY();

	    final BoundingBox futureRight = new BoundingBox(futureXRight, y, Player.PLAYER_WIDTH, Player.PLAYER_HEIGHT);
	    final BoundingBox futureLeft = new BoundingBox(futureXLeft, y, Player.PLAYER_WIDTH, Player.PLAYER_HEIGHT);

	    boolean canMoveRight = true;
	    boolean canMoveLeft = true;

	    for (AbstractPlatform platform : getPlatforms().toList()){
	        BoundingBox platformBounds = platform.getBounds();

	        if (player.getBounds().intersects(platformBounds) && !(platform instanceof AbstractLift)) {
	            if (player.getX() < platformBounds.getX()) {
	                player.setPosition(platformBounds.getX() - Player.PLAYER_WIDTH, player.getY());
	            } else {
	                player.setPosition(platformBounds.getX() + platformBounds.getWidth(), player.getY());
	            }
	        }

	        canMoveRight = canMoveRight && !futureRight.intersects(platformBounds);
	        canMoveLeft  = canMoveLeft && !futureLeft.intersects(platformBounds);
	    }

	    boolean onValidMovingLift = player.getNearestLift()
	        .map(l -> l.isLifting() && l.isStillValid())
	        .orElse(false);

	    player.setCanMoveRight(canMoveRight && !onValidMovingLift);
	    player.setCanMoveLeft(canMoveLeft && !onValidMovingLift);
	}



	/**
	 * sets the player's vertical moving capabilities 
	 */
	public void updatePlayerVerticalMovement() {
	    boolean canMoveDown = true;
	    boolean canMoveUp = true;
	    boolean canJump = true;

	    int x = player.getX();
	    int futureYDown = player.getY() + player.getySpeed() + Lift.LIFTING_SPEED;
	    int futureYUp = player.getY() + player.getySpeed() + Lift.LIFTING_SPEED - Player.PLAYER_HEIGHT;
	    int futureYJump = player.getY() + Player.PLAYER_Y_JUMP_STRENGTH;

	    BoundingBox futureDown = new BoundingBox(x, futureYDown, Player.PLAYER_WIDTH, Player.PLAYER_HEIGHT);
	    BoundingBox futureUp = new BoundingBox(x, futureYUp, Player.PLAYER_WIDTH, Player.PLAYER_HEIGHT);
	    BoundingBox futureJump = new BoundingBox(x, futureYJump, Player.PLAYER_WIDTH, Player.PLAYER_HEIGHT);

	    for (AbstractPlatform p : getPlatforms().toList()) {
	        if (!(p instanceof AbstractLift)) {
	            BoundingBox bounds = p.getBounds();

	            if (player.getBounds().intersects(bounds)) {
	                if (player.getY() < bounds.getY()) {
	                    player.setPosition(player.getX(), bounds.getY() - Player.PLAYER_HEIGHT);
	                } else {
	                    player.setPosition(player.getX(), bounds.getY() + bounds.getHeight());
	                }
	            }

	            if (futureDown.intersects(bounds)) canMoveDown = false;
	            if (futureUp.intersects(bounds)) canMoveUp = false;
	            if (futureJump.intersects(bounds)) canJump = false;
	        }
	    }

	    AbstractLift lift = player.getNearestLift().orElse(null);
	    if (lift != null) {
	        BoundingBox liftBounds = lift.getBounds();
	        boolean playerAboveLift = player.getY() + Player.PLAYER_HEIGHT <= liftBounds.getY();

	        if (!playerAboveLift || !canMoveDown) {
	            if (futureDown.intersects(liftBounds)) canMoveDown = false;
	        }
	        if (futureUp.intersects(liftBounds)) canMoveUp = false;
	        if (futureJump.intersects(liftBounds)) canJump = false;
	        if (player.getY() + Player.PLAYER_HEIGHT > liftBounds.getY()) {
	            player.setPosition(player.getX(), liftBounds.getY() - Player.PLAYER_HEIGHT);
	        }
	        
	    }
	    player.setCanMoveDown(canMoveDown);
	    player.setCanMoveUp(canMoveUp);
	    player.setCanJump(canJump);
	}




	
	/**
	 * Kills the player and, after the death animation, calls the reset() method on him
	 * @see Player
	 */
	public void playerKill() {
		player.setDead(true);
		if(player.isResetting()) resettingSince++;
		if(resettingSince >= RESETTING_FRAMES) {
			player.reset();
			resettingSince = 0;
		}
	}
	
	/**
	 * Very useful for debug. 
	 */
	public void simpleUpdate() {
		
		if(DEBUG) {
			System.out.println("/////////////////////////////////////////////////////////////////////////////////////////////");			
			System.out.println("Can move right? " + player.canMoveRight());
			System.out.println("Can move left? " + player.canMoveLeft());
			System.out.println("Can move up? " + player.canMoveUp());
			System.out.println("Can move down? " + player.canMoveDown());
			System.out.println("Player is facing: " + player.getFacing());
			System.out.println("Is player falling? " + player.isFalling());
			System.out.println("Is player jumping " + player.isJumping());
			System.out.println("Player is on the lift: " + player.getNearestLift());
			System.out.println("Player has the computer? " + (player.getNearestComputer() != null));
			System.out.println("Player bounds " + player.getBounds());
			System.out.println("Player ySpeed = " + player.getySpeed());
			System.out.println("Player has " + player.getCards() + " cards");
			System.out.println("There are " + AbstractCard.howManyExisting() + " cards");
		}
	}
	
	/**
	 * sets the player's nearest lift if conditions are met
	 */
	private void setPlayerNearestLift() {
	    Optional<AbstractLift> nearestLiftOpt = getItems(AbstractLift.class)
	        .filter(lift -> player.getBounds().onTop(lift.getBounds(), -10, 10))
	        .findFirst();
	    player.setNearestLift(nearestLiftOpt.orElse(null));
	    if(DEBUG) System.out.println("Nearest lift set to: " + nearestLiftOpt.map(AbstractLift::getBounds).orElse(null));
	}

	
	/**
	 * fixes the player's y level with the sourroundings
	 * @return -1 if no correction has been found, else a number;
	 */
	public int fixPlayerY() {
	    // when coming down, in the last move the player may have sunk into a platform (or a lift)
	    // by at most his vertical speed: he was above it before, so he has landed on it
	    final int sinkTolerance = -Math.max(0, player.getySpeed());
	    Optional<AbstractPlatform> platformUnderPlayer = getPlatforms()
	        .filter(platform -> player.getBounds().onTop(platform.getBounds(), sinkTolerance, 10))
	        .min(Comparator.comparingInt(p -> Math.abs(p.getBounds().getY() - (player.getY() + player.getBounds().getHeight()))));

	    if (DEBUG) System.out.println("Player is over: " + platformUnderPlayer);

	    if (platformUnderPlayer.isPresent()) {
	        player.land();
	        return platformUnderPlayer.get().getBounds().getY() - player.getBounds().getHeight() - 1;
	    }
	    return -1; // no correction
	}

	
	/**
	 * All the methods to update the player
	 */
	public void updatePlayer() {
		
		if(isPlayerDead()) {
			playerKill();
			player.setResetting(true);
		}
		else {
			
			updatePlayerHorizontalMovement();
			
			updatePlayerVerticalMovement();
			
			setPlayerNearestLift();
			
			makePlayerFall();
			
			attachPlayerToLift();
			
			setDoor();
			
			setPlayerNearestFurniture();
			
			setPlayerComputer();
			
			checkIfPlayerHasInspected();
			
			makePlayerMove();
			
		}
	}
	
	/**
	 * sets the player's nearest computer if conditions are met
	 */
	public void setPlayerComputer() {
		player.setNearestComputer(Arrays.stream(level.getComputers())
		.filter(x -> x.getBounds().intersects(player.getBounds()))
		.findFirst().orElse(null));
		if(DEBUG) System.out.println("Nearest computer set to: " + player.getNearestComputer());
	}
	
	/**
	 * attaches the player's y to the lift he is moving (if he is)
	 */
	public void attachPlayerToLift() {
		if(player.isJumping()) return;
	    Optional<AbstractLift> optionalLift = player.getNearestLift();

	    if (optionalLift.isPresent()) {
	        AbstractLift lift = optionalLift.get();
	        BoundingBox liftBounds = lift.getBounds();

	        // stop falling
	        player.land();

	        // attach player 
	        int correctedY = liftBounds.getY() - Player.PLAYER_HEIGHT - 1;
	        player.setPosition(player.getX(), correctedY);

	        // move him
	        if (lift.isLifting() && lift.getDirection() != null) {
	            player.setPosition(
	                player.getX(),
	                player.getY() + Lift.LIFTING_SPEED * lift.getDirection().VECTOR
	            );
	        }
	    }
	}


	/**
	 * makes the player move with his speed
	 */
	public void makePlayerMove() {
	    player.setPosition(player.getX() + player.getxSpeed(), player.getY() + player.getySpeed());

	    int correctedY = fixPlayerY();
	    if (correctedY != -1) {
	        player.setPosition(player.getX(), correctedY);
	    }
	}

	/**
	 * makes the player try to successfully inspect his nearest furniture
	 */
	public void checkIfPlayerHasInspected() {
		player.successfullyInspected();
	}
	
	/**
	 * methods for updating the scenario
	 */
	public void updateScenario() {
		makeLiftsLift();
		makeDoorAppear();
	}
	
	/**
	 * Simple, self-talking.
	 * makes the lifts lift if they are being lifted by a lifter! (or if they are being lifted back from a laptop)
	 */
	public void makeLiftsLift() {
		getItems(AbstractLift.class).forEach(AbstractLift::lift);
		getItems(AbstractLift.class).forEach(AbstractLift::resettingLift);
	}
	
	/**
	 * Reset method for the Model instance
	 */
	public void reset() {
		if(level != null && level.getExitDoor() != null) {
			level.getExitDoor().setInteracted(false);
			level.getExitDoor().setVisible(false);
		}
		player.resetPosition();
		instance = null;
		level = null;
		created = false;
	}
	
	/**
	 * changes the level
	 * @param l the new level
	 */
	public void setLevel(Level l) {
		this.level = l;
	}
	
	/**
	 * sets the player's nearest furniture if conditions are met
	 */
	public void setPlayerNearestFurniture() {
		player.setNearestFurniture(
			getItems(AbstractFurniture.class)
			.filter(x -> x.getBounds().intersects(player.getBounds()))
			.findAny().orElse(null));
	}
	
	/**
	 * level getter
	 * @return the level
	 */
	public Level getLevel() {
		return level;
	}
	
	/**
	 * checks if the model has been created
	 * @return if the model has been created
	 */
	public static boolean hasBeenCreated() {
		return created;
	}
	
	/**
	 * removes an item from the level
	 * @param g the item to remove
	 */
	public void removeItem(GameObject g) {
		level.removeItem(g);
	}
	
	
	/**
	 * Exception that is thrown when model has not been created and someone tries to bypass the creation
	 */
	public static class InstanceNotCreatedException extends Exception{

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 1L;
		
		/**
		 * Constructor method for the exception
		 */
		public InstanceNotCreatedException() {
			super("Instance must be created first");
		}
		
	}
	

}
