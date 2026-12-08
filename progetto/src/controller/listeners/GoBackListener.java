package controller.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import controller.Navigator;

/**
 * the listener for the go back button
 */
public class GoBackListener implements ActionListener{

	@Override
	public void actionPerformed(ActionEvent e) {
		Navigator.getInstance().goBack();
	}

}
