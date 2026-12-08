package controller.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import controller.JImpossibleMission;
import controller.Navigator;
import controller.Options;
import view.panels.NewGamePanel.AvatarSelector;

/**
 * The listener of the new game panel, responsible of creating the new user
 */
public class StartGameListener implements ActionListener{

	/**
	 * the avatar selector of the referring panel
	 */
	private AvatarSelector selector;

	/**
	 * constructor method
	 * @param instance the avatar selector
	 */
	public StartGameListener(AvatarSelector instance) {
		this.selector = instance;
	}

	/**
	 * creates and sets the new user, then navigates to the selector
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		JImpossibleMission.setUser(selector.returnSelected());
		Navigator.getInstance().navigate(Options.SELECT_LEVEL);
	}

}
