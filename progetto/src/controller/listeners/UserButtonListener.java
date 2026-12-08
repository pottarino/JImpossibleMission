package controller.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import controller.GameRunner;
import controller.JImpossibleMission;
import controller.Navigator;
import controller.Options;
import controller.User;

/**
 * user selector listener
 */
public class UserButtonListener implements ActionListener{

	/**
	 * chooses the user between the saved ones, selects it and then navigates to the level selector
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		User u = User.loadUser(e.getActionCommand());
		if(GameRunner.DEBUG) System.out.println("loading user: " + e.getActionCommand());
		JImpossibleMission.setUser(u);
		if(u.getCards() != User.TOTAL_CARDS) Navigator.getInstance().navigate(Options.SELECT_LEVEL);
		else Navigator.getInstance().navigate(Options.WINNER);
	}

}
