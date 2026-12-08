package controller.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import model.scenario.AbstractComputer;

/**
 * Listeners for the computer
 */
public class ComputerListeners {

	/**
	 * the referring computer
	 */
	private AbstractComputer referringComputer;

	/**
	 * constructor method
	 * @param pc the referring computer
	 */
	public ComputerListeners(AbstractComputer pc) {
		this.referringComputer = pc;
	}

	/**
	 * the exit listener
	 */
	public class Exit implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e) {
			referringComputer.exit();
		}

	}

	/**
	 * the stop listener
	 */
	public class Stop implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e) {
			referringComputer.stopEnemies();
		}

	}

	/**
	 * the lift call listener
	 */
	public class Lifts implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e) {
			referringComputer.resetLifts();
		}

	}

}
