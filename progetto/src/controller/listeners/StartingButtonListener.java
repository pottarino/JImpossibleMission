package controller.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import controller.Navigator;
import controller.Options;

/**
 * starting button listener
 */
public class StartingButtonListener implements ActionListener{

	@Override
	public void actionPerformed(ActionEvent e) {
		switch(e.getActionCommand()) {
		case "LOAD GAME" -> Navigator.getInstance().navigate(Options.LOAD_GAME);
		case "NEW GAME" -> Navigator.getInstance().navigate(Options.NEW_GAME);
		default -> {}
		}
	}

}
