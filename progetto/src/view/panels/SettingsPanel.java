package view.panels;


import java.awt.Color;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.nio.file.Path;
import javax.swing.JButton;
import javax.swing.JPanel;
import controller.listeners.SettingsButtonListener;
import view.supplementaries.Utility;

/**
 * pause panel with main settings
 */
public class SettingsPanel extends JPanel {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * the action listener of the panel
	 */
	private final ActionListener actionListener = new SettingsButtonListener();

	/**
	 * the root of the panel images
	 */
	private static final Path ROOT = Path.of("resources", "images", "miscellaneous");

	/**
	 * constructor method
	 */
	public SettingsPanel() {
		this.setLayout(new GridLayout(2, 2));

		add(createButton("SAVE GAME", "save game.png", actionListener));
		add(createButton("LEADERBOARD", "leaderboard.png", actionListener));
		add(createButton("BACK TO MENU", "menu.png", actionListener));
		add(createButton("RESUME GAME", "resume.png", actionListener));
	}

	/**
	 * creates a button
	 * @param text the text of the button
	 * @param name the name of the button image
	 * @param actionListener the action listener
	 * @return the created button
	 */
	private JButton createButton(String text, String name, ActionListener actionListener) {
		JButton button = new ImageButton(Utility.loadImage(ROOT.resolve(name)));
		button.setActionCommand(text);
		button.addActionListener(actionListener);
		return button;
	}

	/**
	 * button that draws its image scaled to its size
	 */
	private static class ImageButton extends JButton {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 1L;

		/**
		 * the image of the button
		 */
		private final Image image;

		/**
		 * constructor method
		 * @param image the image of the button
		 */
		private ImageButton(Image image) {
			this.image = image;
			setContentAreaFilled(false);
			setFocusPainted(false);
			setBorderPainted(false);
			setBackground(new Color(0x1d2a44));
			setOpaque(true);
		}

		/**
		 * paint component override
		 */
		@Override
		public void paintComponent(Graphics g) {
			g.setColor(getBackground());
			g.fillRect(0, 0, getWidth(), getHeight());
			Utility.drawContain(g, image, this, 0, 0, getWidth(), getHeight());
			if (getModel().isRollover()) {
				g.setColor(new Color(255, 255, 255, 40));
				g.fillRect(0, 0, getWidth(), getHeight());
			}
		}
	}
}
