package view.panels;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.awt.Image;
import java.nio.file.Path;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import controller.listeners.StartingButtonListener;
import view.supplementaries.Utility;

/**
 * The starting panel. Some options are defined here:
 * New game
 * Load game
 */
public class StartingPanel extends JPanel {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * the action listener of the panel
	 */
	private static final ActionListener actionListener = new StartingButtonListener();

	/**
	 * constructor method
	 */
	public StartingPanel() {
		this.setLayout(new GridLayout(2, 1, 5, 5));

		add(new StartingButton(Path.of("resources", "images", "miscellaneous", "new game.png"), actionListener, "NEW GAME"));
		add(new StartingButton(Path.of("resources", "images", "miscellaneous", "load game.png"), actionListener, "LOAD GAME"));
	}

	/**
	 * inner button of the panel
	 */
	private class StartingButton extends JButton {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 1L;

		/**
		 * the image of the button
		 */
		private final Image image;

		/**
		 * the image resized to the last size of the button
		 */
		private Image resized;

		/**
		 * The constructor method
		 * @param imagePath the imagepath
		 * @param listener the actionlistener
		 * @param command the action command
		 */
		private StartingButton(Path imagePath, ActionListener listener, String command) {
			image = Utility.loadImage(imagePath);
			setForeground(Color.WHITE);
			setFocusPainted(false);
			setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
			addActionListener(listener);
			setActionCommand(command);
		}

		/**
		 * paint component override
		 */
		@Override
		public void paintComponent(Graphics g) {
			super.paintComponent(g);
			if (resized == null || resized.getWidth(this) != getWidth() || resized.getHeight(this) != getHeight())
				resized = Utility.resizeImage(image, getWidth(), getHeight());
			g.drawImage(resized, 0, 0, getWidth(), getHeight(), this);
		}
	}

}
