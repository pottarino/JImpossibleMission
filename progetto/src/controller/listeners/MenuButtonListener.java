package controller.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import controller.Navigator;
import controller.Options;

/**
 * The listener of the menu button
 * @see view.buttons.GoToMenuButton
 */
public class MenuButtonListener implements ActionListener{

	@Override
	public void actionPerformed(ActionEvent e) {
		Navigator.getInstance().navigate(Options.START);
	}

}
