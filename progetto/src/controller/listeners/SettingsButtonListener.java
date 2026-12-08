package controller.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import controller.GameRunner;
import controller.JImpossibleMission;
import controller.Navigator;
import controller.Options;
import model.Model;
import model.Model.InstanceNotCreatedException;

/**
 * the button listener of the settings menu
 */
public class SettingsButtonListener implements ActionListener {

	/**
	 * navigator instance
	 */
	private static Navigator n = Navigator.getInstance();

	/**
	 * saves, resumes or quits the game based off the pressed button
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		switch(e.getActionCommand()) {
		case "SAVE GAME" -> JImpossibleMission.save();
		case "RESUME GAME" -> {
			n.navigate(Options.RESUME);
			GameRunner.getInstance().resume();
		}
		case "LEADERBOARD" -> quitGame(Options.LEADERBOARD);
		default -> quitGame(Options.START);
		}
	}

	/**
	 * private helper that stops the game and navigates to another page
	 * @param destination where to navigate
	 */
	private void quitGame(Options destination) {
		n.navigate(destination);
		GameRunner.getInstance().reset();
		try {
			Model.getInstance().reset();
		} catch (InstanceNotCreatedException e) {
			e.printStackTrace();
		}
	}
}
