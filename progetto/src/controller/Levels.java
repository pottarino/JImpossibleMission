package controller;

import java.awt.Image;
import java.nio.file.Path;
import java.util.function.Supplier;
import model.Level;
import model.scenario.AbstractFurniture.Type;
import view.supplementaries.Utility;

/**
 * this enumeration has the pre-made levels
 */
public enum Levels {

	LEVEL1(() -> new LevelBuilder(4, 1)
			.setExitDoorTexture("futuristic")
			.setLiftTexture("brick")
			.setPlatformTexture("wood")
			.addPlatform(0, 8).addLift(0, 3, 2).addPlatform(0, 12)
			.addPlatform(1, 8).addPlatform(1, 3).addLift(1, 2, 3)
			.addPlatform(2, 24).addFurniture(4, 2, Type.CABINET)
			.addPlatform(3, 8)
			.addRobot(1, 1, 1, 2, 4).addRobot(21, 2, 2, 2, 2)
			.addExitDoor(1, 3), "Brown"),

	LEVEL2(() -> new LevelBuilder(3, 2)
			.setExitDoorTexture("dangerous")
			.setLiftTexture("copper")
			.setPlatformTexture("grass")
			.addPlatform(0, 4).addLift(0, 2, 3).addPlatform(0, 8)
			.addPlatform(1, 10).addLift(1, 2, 3).addPlatform(1, 4).addFurniture(19, 1, Type.CABINET)
			.addPlatform(2, 30)
			.addRobot(0, 1, 0, 1, 10).addRobot(0, 2, 4, 1, 2).addRobot(11, 0, 4, 1, 3)
			.addFurniture(2, 1, Type.BOOKSHELF).addFurniture(2,  2, Type.VERY_SHORT_TABLE)
			.addExitDoor(25, 2), "Gray"),

	LEVEL3(() -> new LevelBuilder(7, 3)
			.setExitDoorTexture("wooden")
			.setLiftTexture("brick")
			.setPlatformTexture("stone")
			.addPlatform(0, 4).addVoid(0, 6).addPlatform(0,  4).addLift(0, 2, 4).addPlatform(0, 3).addBall(20, 0, 1)
			.addVoid(1, 4).addPlatform(1, 4).addBall(0, 1, 4)
			.addVoid(2, 8).addPlatform(2, 8)
			.addPlatform(3, 4).addVoid(3, 4).addPlatform(3, 10)
			.addLift(0, 4, 2).addPlatform(4, 5)
			.addLift(5, 6, 2, true).addPlatform(5,  15).addLift(5, 6, 2).addPlatform(5,  9)
			.addPlatform(6, 20).addBall(24, 5, 1)
			.addExitDoor(24, 5)
			.addComputer(1, 0), "Purple"),

	LEVEL4(() -> new LevelBuilder(15, 4)
			.setExitDoorTexture("wooden")
			.setLiftTexture("brick")
			.setPlatformTexture("stone")
			.addVoid(0, 8).addPlatform(0, 3).addVoid(0, 4).addPlatform(0, 3)
			.addVoid(1, 6).addPlatform(1, 1).addVoid(1, 3).addPlatform(1, 1).addVoid(1, 0).addPlatform(1, 1).addVoid(1, 3).addPlatform(1, 1)
			.addVoid(2, 14).addPlatform(2, 0)
			.addPlatform(4, 3).addLift(4, 13, 2, true)
			.addVoid(7, 5).addLift(7, 11, 2).addPlatform(7, 10).addLift(7, 11, 2, true)
			.addVoid(11, 5).addPlatform(11, 2).addVoid(11, 4).addPlatform(11, 2)
			.addVoid(12, 10).addPlatform(12, 1).addVoid(12, 0).addPlatform(12, 1)
			.addVoid(13, 12).addPlatform(13, 0)
			.addExitDoor(0, 1)
			.addRobot(11, 7, 3, 4, 2).addRobot(16, 7, 3, 4, 2).addBall(15, 13, 1)
			.addComputer(13, 11)
			.addFurniture(9, 7, Type.BOOKSHELF).addFurniture(19, 11, Type.SHORT_TABLE).addFurniture(19, 7, Type.SHORT_CABINET), "Pink"),

	LEVEL5(() -> new LevelBuilder(15,5)
			.setExitDoorTexture("dirty")
			.setLiftTexture("gold")
			.setPlatformTexture("prismarine")
			.addPlatform(1, 10).addLift(1, 15, 4).addFurniture(5, 1, Type.SHORT_TABLE).addRobot(5, 1, 4, 1, 5).addComputer(1, 1)
			.addVoid(3, 10).addPlatform(3, 10).addFurniture(20, 3, Type.TABLE).addRobot(15, 3, 4, 1, 5).addComputer(25, 3)
			.addPlatform(5, 10).addFurniture(5, 5, Type.SHORT_TABLE).addRobot(5, 5, 4, 1, 5).addComputer(1, 5)
			.addVoid(7, 10).addPlatform(7,  10).addFurniture(20, 7, Type.TABLE).addRobot(15, 7, 4, 1, 5).addComputer(25, 7)
			.addPlatform(9, 10).addFurniture(5, 9, Type.SHORT_TABLE).addRobot(5, 9, 4, 1, 5).addComputer(1, 9)
			.addVoid(11, 10).addPlatform(11, 10).addFurniture(20, 11, Type.TABLE).addRobot(15, 11, 4, 1, 5).addComputer(25, 11)
			.addExitDoor(2, 1), "Blue"),

	LEVEL6(() -> new LevelBuilder(20, 6)
			.setExitDoorTexture("wooden")
			.setLiftTexture("copper")
			.setPlatformTexture("grass")
			.addPlatform(2, 6)
			.addVoid(3, 5).addPlatform(3,  5).addFurniture(10, 3, Type.CABINET).addBall(12, 3, 4)
			.addVoid(4, 10).addPlatform(4, 5).addFurniture(15, 4, Type.SHORT_TABLE).addBall(17, 5, 8)
			.addVoid(5,  15).addPlatform(5, 5).addFurniture(20, 5, Type.SHORT_CABINET)
			.addVoid(6, 20).addPlatform(6, 2).addComputer(23, 6).addLift(6, 13, 3)
			.addVoid(9, 15).addPlatform(9, 5)
			.addVoid(10, 10).addPlatform(10, 5)
			.addVoid(11, 5).addPlatform(11, 5).addFurniture(8, 11, Type.SHORT_CABINET)
			.addPlatform(12, 6).addFurniture(5, 12, Type.VERY_SHORT_TABLE)
			.addVoid(13, 13).addLift(13, 15, 2).addLift(9, 13, 2, true)
			.addVoid(15, 5).addPlatform(15, 7).addBall(11, 7, 3).addPlatform(13, 10).addFurniture(8, 15, Type.BOOKSHELF)
			.addExitDoor(2, 12), "Gray"),

	LEVEL7(() -> new LevelBuilder(13, 7)
			.setExitDoorTexture("futuristic")
			.setLiftTexture("gold")
			.setPlatformTexture("prismarine")
			.addPlatform(0, 22)
			.addPlatform(2, 8)
			.addVoid(4, 10).addPlatform(4, 8)
			.addRobot(12, 4, 3, 2, 2)
			.addPlatform(6, 6)
			.addLift(4, 6, 2)
			.addVoid(8, 6).addPlatform(8, 10)
			.addBall(7, 8, 2)
			.addPlatform(10, 14)
			.addLift(10, 13, 2, true)
			.addVoid(12, 12).addPlatform(12, 8)
			.addExitDoor(14, 12)
			.addRobot(5, 12, 3, 2, 2)
			.addFurniture(2, 0, Type.CABINET)
			.addFurniture(16, 10, Type.SHORT_TABLE)
			.addComputer(3, 8).addComputer(12, 0), "Green"),


	LEVEL8(() -> new LevelBuilder(14, 8)
			.setExitDoorTexture("futuristic")
			.setLiftTexture("gold")
			.setPlatformTexture("prismarine")
			.addPlatform(2, 6).addVoid(2, 10).addPlatform(2, 10)
			.addVoid(4, 4).addPlatform(4, 8)
			.addRobot(5, 4, 3, 2, 2)
			.addVoid(6, 14).addPlatform(6, 8)
			.addLift(6, 14, 2)
			.addPlatform(8, 10)
			.addBall(6, 8, 2)
			.addBall(10, 10, 3)
			.addVoid(10, 6).addPlatform(10, 6)
			.addVoid(12, 12).addPlatform(12, 10)
			.addExitDoor(18, 12)
			.addRobot(15, 12, 3, 5, 1)
			.addBall(20, 2, 2)
			.addThrone(18, 12)
			.addComputer(20, 2).addComputer(12, 10), "Purple");

	/**
	 * the supplier for the level builder
	 */
	private final Supplier<LevelBuilder> factory;

	/**
	 * the background of the level based off the texture's name
	 */
	public final Image background;

	/**
	 * constructor
	 * @param factory the level builder supplier
	 * @param name the name of the background texture
	 */
	private Levels(Supplier<LevelBuilder> factory, String name) {
		this.factory = factory;
		background = Utility.loadImage(Path.of("resources", "images", "background", name + ".png"));

	}

	/**
	 * level getter, builds a new instance of the level
	 * @return the built level
	 */
	public Level getLevel() {
		return factory.get().build();
	}


}
