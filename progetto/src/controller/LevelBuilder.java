package controller;

import java.awt.Image;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import model.GameObject;
import model.Level;
import model.entities.BouncingBall;
import model.entities.Direction;
import model.entities.Robot;
import model.scenario.AbstractComputer;
import model.scenario.AbstractExitDoor;
import model.scenario.AbstractFurniture;
import model.scenario.Card;
import model.scenario.Computer;
import model.scenario.ExitDoor;
import model.scenario.Furniture;
import model.scenario.Lift;
import model.scenario.Platform;
import view.decorators.BouncingBallDecorator;
import view.decorators.ComputerDecorator;
import view.decorators.ExitDoorDecorator;
import view.decorators.FurnitureDecorator;
import view.decorators.LiftDecorator;
import view.decorators.RobotDecorator;
import view.decorators.PlatformDecorator;
import view.supplementaries.Utility;

/**
 * Level builder class.
 * The levels can be built with this helper. This divides the screen in a grid, which y number is decided in building phase
 * every box has a "Block", which type is defined in the inner enumeration.
 * if you add a block to a row where many are already present, the later-added ones are placed after the precedents.
 * Using builder pattern.
 */
public class LevelBuilder{

	/**
	 * the items that are stored before creating the level
	 */
	private List<GameObject> items = new ArrayList<>();

	/**
	 * the number of the level
	 */
	private int number;

	/**
	 * the door of the level
	 */
	private AbstractExitDoor door;

	/**
	 * the computers of the level
	 */
	private List<AbstractComputer> computers = new ArrayList<>();

	/**
	 * the platform texture selected for the level
	 */
	private Image platformTexture;

	/**
	 * the lift texture selected for the level
	 */
	private Image liftTexture;

	/**
	 * the exit door texture selected for the level
	 */
	private Image exitDoorTexture;

	/**
	 * the number of platform levels that are created
	 */
	private int levels;

	/**
	 * general constants
	 */
	public static final int BLOCKS_PER_LEVEL = JImpossibleMission.FRAME_WIDTH / Platform.SINGLE_PLATFORM_SIDE, BLOCK_WIDTH = 48;

	/**
	 * the number of the last level, where the throne is
	 */
	public static final int LAST_LEVEL = 8;

	/**
	 * the heights of the single platform levels
	 */
	private int[] levelsHeights;

	/**
	 * the block matrix created before initializing the level
	 */
	private Blocks[][] blocks;

	/**
	 * the furnitures that still have to be decorated
	 */
	private List<Furniture> unfinalizedFurnitures = new ArrayList<>();

	/**
	 * root paths of various components
	 */
	private static final Path DOORS_PATH = Path.of("resources", "images", "doors"),
			LIFT_TEXTURE_PATH = Path.of("resources", "images", "platforms", "lifts"),
			PLATFORM_TEXTURE_PATH = Path.of("resources", "images", "platforms");

	/**
	 * the level builder constructor
	 * @param numberOfPlatformLevels the number of platform levels
	 * @param levelNumber the number of this level
	 */
	public LevelBuilder(int numberOfPlatformLevels, int levelNumber) {
		number = levelNumber;
		levels = numberOfPlatformLevels + 1;
		blocks = new Blocks[levels][BLOCKS_PER_LEVEL];
		levelsHeights = new int[levels];
		for(int i = 0; i < levels; i++) {
			Arrays.fill(blocks[i], Blocks.AIR);
			levelsHeights[i] = (i + 1) * JImpossibleMission.FRAME_HEIGHT / levels;
		}
	}

	/**
	 * sets the platform texture
	 * @param name the name of the texture
	 * @return the level builder instance
	 */
	public LevelBuilder setPlatformTexture(String name) {
		platformTexture = Utility.loadImage(PLATFORM_TEXTURE_PATH.resolve(name + ".png"));
		return this;
	}

	/**
	 * sets the lift texture
	 * @param name the name of the texture
	 * @return the level builder instance
	 */
	public LevelBuilder setLiftTexture(String name) {
		liftTexture = Utility.loadImage(LIFT_TEXTURE_PATH.resolve(name + ".png"));
		return this;
	}

	/**
	 * adds an item to the level
	 * @param item the item to add
	 * @return the level builder instance
	 */
	public LevelBuilder addItem(GameObject item) {
		items.add(item);
		return this;
	}

	/**
	 * adds a furniture to the level
	 * @param block the block where the furniture has to be placed
	 * @param level the platform level where the furniture has to be placed
	 * @param type the type of the furniture
	 * @return the level builder instance
	 */
	public LevelBuilder addFurniture(int block, int level, AbstractFurniture.Type type) {
		unfinalizedFurnitures.add(new Furniture(block * BLOCK_WIDTH, levelsHeights[level], type));
		return this;
	}

	/**
	 * adds a platform in the level
	 * @param level the platform level where the platform has to be placed
	 * @param amount how many blocks is long the platform
	 * @return the level builder instance
	 */
	public LevelBuilder addPlatform(int level, int amount) {
		return fill(level, amount, Blocks.PLATFORM);
	}

	/**
	 * adds a lift that goes from a platform level to another
	 * @param firstLevel the highest platform level reached by the lift
	 * @param lastLevel the lowest platform level reached by the lift
	 * @param amount how many blocks is long the lift
	 * @param flipped if true the lift starts from the lowest level
	 * @return the level builder instance
	 */
	public LevelBuilder addLift(int firstLevel, int lastLevel, int amount, boolean flipped) {
		int k = 0;
		while (k < BLOCKS_PER_LEVEL && amount > 0) {
			if (blocks[firstLevel][k] == Blocks.AIR) {
				int level = flipped ? lastLevel : firstLevel;
				while (flipped ? level >= firstLevel : level <= lastLevel) {
					blocks[level][k] = flipped ? Blocks.FLIPPED_LIFT : Blocks.LIFT;
					level += flipped ? -1 : 1;
				}
				amount--;
			}
			k++;
		}
		return this;
	}

	/**
	 * adds a lift that starts from the highest platform level
	 * @param firstLevel the highest platform level reached by the lift
	 * @param lastLevel the lowest platform level reached by the lift
	 * @param amount how many blocks is long the lift
	 * @return the level builder instance
	 */
	public LevelBuilder addLift(int firstLevel, int lastLevel, int amount) {
		return addLift(firstLevel, lastLevel, amount, false);
	}

	/**
	 * adds an empty space in a platform level
	 * @param level the platform level
	 * @param amount how many blocks is long the empty space
	 * @return the level builder instance
	 */
	public LevelBuilder addVoid(int level, int amount) {
		return fill(level, amount, Blocks.VOID);
	}

	/**
	 * private helper that fills the first free blocks of a platform level.
	 * The blocks filled are one more than the amount, as the amount counts the blocks after the first one
	 * @param level the platform level
	 * @param amount how many blocks are filled after the first one
	 * @param type the type of the blocks
	 * @return the level builder instance
	 */
	private LevelBuilder fill(int level, int amount, Blocks type) {
		for(int k = 0; k < BLOCKS_PER_LEVEL && amount > -1; k++) {
			if(blocks[level][k] == Blocks.AIR) {
				blocks[level][k] = type;
				amount--;
			}
		}
		return this;
	}

	/**
	 * private helper that creates the platforms
	 */
	private void createPlatforms() {
		for (int level = 0; level < levels; level++) {
			int blockIdx = 0;
			while (blockIdx < BLOCKS_PER_LEVEL) {
				if (blocks[level][blockIdx] != Blocks.PLATFORM) {
					blockIdx++;
					continue;
				}
				int startIdx = blockIdx;
				while (blockIdx < BLOCKS_PER_LEVEL && blocks[level][blockIdx] == Blocks.PLATFORM) {
					blockIdx++;
				}
				createPlatform(startIdx, blockIdx, level);
			}
		}
	}

	/**
	 * private helper that creates the lifts
	 */
	private void createLifts() {
		for (Blocks liftType : List.of(Blocks.LIFT, Blocks.FLIPPED_LIFT)) {
			boolean[][] visited = new boolean[levels][BLOCKS_PER_LEVEL];

			for (int level = 0; level < levels; level++) {
				int blockIdx = 0;

				while (blockIdx < BLOCKS_PER_LEVEL) {

					if (visited[level][blockIdx] || blocks[level][blockIdx] != liftType) {
						blockIdx++;
						continue;
					}

					int startIdx = blockIdx;
					while (blockIdx < BLOCKS_PER_LEVEL &&
							blocks[level][blockIdx] == liftType &&
							!visited[level][blockIdx]) {
						blockIdx++;
					}
					int lastIdx = blockIdx - 1;

					if (level > 0) {
						boolean upperRowHasSameLift = true;
						for (int i = startIdx; i <= lastIdx; i++) {
							if (blocks[level - 1][i] != liftType) {
								upperRowHasSameLift = false;
								break;
							}
						}
						if (upperRowHasSameLift) {
							continue;
						}
					}

					int startLevel = level;
					int currentLevel = level + 1;
					while (currentLevel < levels) {
						boolean allLift = true;
						for (int i = startIdx; i <= lastIdx; i++) {
							if (blocks[currentLevel][i] != liftType || visited[currentLevel][i]) {
								allLift = false;
								break;
							}
						}
						if (!allLift) break;
						currentLevel++;
					}
					int lastLevel = currentLevel - 1;

					for (int l = startLevel; l <= lastLevel; l++) {
						for (int i = startIdx; i <= lastIdx; i++) {
							visited[l][i] = true;
						}
					}

					createLift(startIdx, lastIdx, startLevel, lastLevel);
				}
			}
		}
	}

	/**
	 * private helper that creates a lift
	 * @param startBlock the first block of the lift
	 * @param lastBlock the last block of the lift
	 * @param firstLevel the highest platform level of the lift
	 * @param lastLevel the lowest platform level of the lift
	 */
	private void createLift(int startBlock, int lastBlock, int firstLevel, int lastLevel) {
		int x = startBlock * Lift.SINGLE_LIFT_WIDTH;
		int width = (lastBlock - startBlock + 1) * Lift.SINGLE_LIFT_WIDTH;
		int height = Lift.SINGLE_LIFT_HEIGHT;

		int[] liftHeights = Arrays.copyOfRange(levelsHeights, firstLevel, lastLevel + 1);
		boolean flipped = blocks[firstLevel][startBlock] == Blocks.FLIPPED_LIFT;
		int startLevel = flipped ? liftHeights.length - 1 : 0;
		addItem(new LiftDecorator(new Lift(x, width, height, startLevel, liftHeights), liftTexture));
	}

	/**
	 * adds a ball to the level
	 * @param block the block where the ball is placed
	 * @param level the platform level where the ball is placed
	 * @param restTime the rest time of the ball
	 * @see BouncingBall
	 * @return the level builder instance
	 */
	public LevelBuilder addBall(int block, int level, int restTime) {
		BouncingBall b = new BouncingBall(block * BLOCK_WIDTH, levelsHeights[level], restTime);
		return addItem(new BouncingBallDecorator(b));
	}

	/**
	 * private helper that creates a platform
	 * @param startBlock the first block of the platform
	 * @param lastBlock the block after the last one of the platform
	 * @param level the platform level
	 */
	private void createPlatform(int startBlock, int lastBlock, int level) {
		int x, y, width, height;
		x = startBlock * Platform.SINGLE_PLATFORM_SIDE;
		y = levelsHeights[level];
		width = (lastBlock - startBlock) * Platform.SINGLE_PLATFORM_SIDE;
		height = Platform.SINGLE_PLATFORM_SIDE;
		Platform p = new Platform(x, y, width, height);
		PlatformDecorator pd = new PlatformDecorator(p, platformTexture);
		addItem(pd);
	}

	/**
	 * adds a robot to the level
	 * @param block the block where the robot is
	 * @param level the platform level where the robot is
	 * @param blockRange the range of patrol of the robot
	 * @param attackingTime the attacking time of the robot
	 * @param restingTime the resting time of the robot
	 * @see Robot
	 * @return the level builder instance
	 */
	public LevelBuilder addRobot(int block, int level, int blockRange, int attackingTime, int restingTime) {
		int x = block * BLOCK_WIDTH;
		Robot r = new Robot(x, levelsHeights[level] - Robot.ROBOT_HEIGHT, x, x + blockRange * BLOCK_WIDTH,
				attackingTime, restingTime, Direction.EAST);
		return addItem(new RobotDecorator(r));
	}

	/**
	 * sets the exit door texture
	 * @param name the name of the texture
	 * @return the level builder instance
	 */
	public LevelBuilder setExitDoorTexture(String name) {
		this.exitDoorTexture = Utility.loadImage(DOORS_PATH.resolve(name + ".png"));
		return this;
	}

	/**
	 * adds an exit door to the level
	 * @param block the block where the door is
	 * @param level the platform level where the door is
	 * @return the level builder instance
	 */
	public LevelBuilder addExitDoor(int block, int level) {
		ExitDoor d = new ExitDoor(block * BLOCK_WIDTH, levelsHeights[level], ExitDoor.SIZE, ExitDoor.SIZE);
		door = new ExitDoorDecorator(d, exitDoorTexture);
		return this;
	}


	/**
	 * private helper that assigns to the furnitures the number of cards of the level based off his number
	 */
	private void finalizeFurnitures() {
		List<Furniture> furnitures = new ArrayList<>(unfinalizedFurnitures);
		if(number == LAST_LEVEL) {
			furnitures.stream()
					.filter(f -> f.getType().isThrone())
					.findFirst()
					.ifPresent(f -> Card.getCard().ifPresent(f::addCard));
		}
		else if(JImpossibleMission.getMaxLevel() <= number) {
			int cards = switch(number) {
			case 3 -> 0;
			case 7 -> 2;
			default -> 1;
			};
			Collections.shuffle(furnitures);
			furnitures.stream()
					.limit(cards)
					.forEach(f -> Card.getCard().ifPresent(f::addCard));
		}
		furnitures.forEach(f -> addItem(new FurnitureDecorator(f)));
	}

	/**
	 * adds a computer to the level
	 * @param block the block where the computer has to be placed
	 * @param level the platform level where the computer has to be placed
	 * @return the level builder instance
	 */
	public LevelBuilder addComputer(int block, int level) {
		computers.add(new ComputerDecorator(new Computer(block * BLOCK_WIDTH, levelsHeights[level])));
		return this;
	}

	/**
	 * adds a throne to the level
	 * @param block the block where the throne has to be placed
	 * @param level the platform level where the throne has to be placed
	 * @return the level builder instance
	 */
	public LevelBuilder addThrone(int block, int level) {
		AbstractFurniture.Type throne = switch(JImpossibleMission.getUser().get().getAvatar()) {
		case AVATAR1 -> AbstractFurniture.Type.THRONE1;
		case AVATAR2 -> AbstractFurniture.Type.THRONE2;
		case AVATAR3 -> AbstractFurniture.Type.THRONE3;
		default -> AbstractFurniture.Type.THRONE4;
		};
		return addFurniture(block, level, throne);
	}

	/**
	 * closes the building of the level and gives back the built level
	 * @return the built level
	 */
	public Level build() {
		createPlatforms();
		createLifts();
		finalizeFurnitures();
		return new Level(number, door, computers.toArray(new AbstractComputer[0]), items);
	}

	/**
	 * private enumeration for the block types
	 */
	private enum Blocks{
		/** a block of a platform */
		PLATFORM,
		/** a block of a lift that starts from its highest level */
		LIFT,
		/** a block of a lift that starts from its lowest level */
		FLIPPED_LIFT,
		/** a free block */
		AIR,
		/** an empty space where the player can fall */
		VOID
	}

}
