package controller;

import java.nio.file.Path;
import java.util.Optional;
import model.Model;
import model.Model.InstanceNotCreatedException;
import model.entities.Player;
import view.View;
import view.decorators.PlayerAnimator;
import view.panels.LevelSelectorPanel;
import view.panels.MainPanel;
import view.supplementaries.AudioManager;


/**
 * The class that has the main. It also manages the user and general info
 */
public final class JImpossibleMission{

	/**
	 * The selected User
	 * @see User
	 */
	private static User user;

	/**
	 * screen sizes
	 */
	public static final int FRAME_HEIGHT = 900, FRAME_WIDTH = 1340;

	/**
	 * sound paths
	 */
	private static final Path LOSS_PATH = Path.of("resources", "audio", "game", "loss.wav"),
			LEVEL_UP_SOUND = Path.of("resources", "audio", "game", "levelcompleted.wav");

	/**
	 * private constructor
	 */
	private JImpossibleMission() {}

	/**
	 * saves the user
	 */
	public static void save() {
		user.save();
	}

	/**
	 * sets the user
	 * @param u the user
	 */
	public static void setUser(User u) {
		if(GameRunner.DEBUG) System.out.println("Selected user: " + u);
		if(user != null) LevelSelectorPanel.getInstance(u).changeUser(u);
		user = u;
		user.alignPlayerToUser();
		PlayerAnimator.getInstance().setAvatar(u.getAvatar());
	}

	/**
	 * the user getter, returns an optional as in some contexts the user could be null
	 * @return the optional of the selected user
	 */
	public static Optional<User> getUser() {
		return Optional.ofNullable(user);
	}

	/**
	 * levels the user up
	 */
	public static void levelUp() {
		user.levelUp();
		AudioManager.getInstance().playFromPath(LEVEL_UP_SOUND);
	}

	/**
	 * returns the user's max level
	 * @return user max level
	 */
	public static int getMaxLevel() {
		return user.getMaxLevel();
	}

	/**
	 * checks if the player has 0 lives.
	 * The {@code ==} instead of {@code <=} is intended as having negative lives is an admin's exclusive
	 * @return true if the game has been lost
	 */
	public static boolean resetIfLost() {
		if(Player.getInstance().getLives() == 0) {
			if(GameRunner.DEBUG) System.out.println("Game has been lost. Resetting");
			user.addLoss();
			resetGame();
			Navigator.getInstance().navigate(Options.LOSS);
			AudioManager.getInstance().playFromPath(LOSS_PATH);
			return true;
		}
		return false;
	}

	/**
	 * goes back to the level selector after a lost game
	 */
	public static void reset() {
		MainPanel.getInstance().revalidatePanels();
		Navigator.getInstance().navigate(Options.SELECT_LEVEL);
	}

	/**
	 * resets the user after a won game and goes back to the level selector
	 */
	public static void resetIfWon() {
		user.addWin();
		resetGame();
		MainPanel.getInstance().revalidatePanels();
		Navigator.getInstance().navigate(Options.SELECT_LEVEL);
	}

	/**
	 * private helper that stops the game, resets the model and starts a new game for the user
	 */
	private static void resetGame() {
		GameRunner.getInstance().reset();
		try {
			if(Model.hasBeenCreated()) Model.getInstance().reset();
		} catch (InstanceNotCreatedException e) {
			e.printStackTrace();
		}
		user.reset();
	}

	/**
	 * the main method
	 * @param args string array
	 */
	public static void main(String[] args) {
		View.enableView();
	}

}
