package view.panels;

import java.awt.Graphics;
import javax.swing.BorderFactory;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.nio.file.Path;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JPanel;
import controller.listeners.LevelSelectorButtonListener;
import view.AnimatedAvatar;
import view.View;
import view.supplementaries.Style;
import view.supplementaries.Utility;
import controller.User;
import view.buttons.BackAndMenuPanel;

/**
 * the level selector panel
 */
public class LevelSelectorPanel extends JPanel {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * the action listener of the level selector panel
	 */
	private ActionListener actionListener = new LevelSelectorButtonListener();
	/**
	 * the user that is selecting
	 */
	private User u;
	/**
	 * the buttons array
	 */
	private ArrayList<LevelButton> buttons = new ArrayList<>();
	/**
	 * the instance of the level selector panel
	 */
	private static LevelSelectorPanel instance;

	/**
	 * private constructor method
	 * @param u the user that is choosing
	 */
	private LevelSelectorPanel(User u) {
		this.u = u;
		setLayout(new GridBagLayout());
		setOpaque(false);

		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.anchor = GridBagConstraints.CENTER;

		LevelPanel levelPanel = new LevelPanel();
		add(levelPanel, gbc);

		gbc.gridy = 1;
		gbc.insets = new Insets(20, 0, 0, 0);
		add(new BackAndMenuPanel(), gbc);
	}

	/**
	 * instance getter
	 * @param u the user that is selecting
	 * @return the instance
	 */
	public static LevelSelectorPanel getInstance(User u) {
		if(instance == null) instance = new LevelSelectorPanel(u);
		return instance;
	}

	/**
	 * sets another user to the selector
	 * @param u the new user
	 */
	public void changeUser(User u) {
		this.u = u;
		repaint();
		validateButtons();
	}

	/**
	 * paint component override
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		if(View.DEBUG) System.out.println("Painting LevelSelectorPanel!");
		Utility.drawCover(g, AnimatedAvatar.getAnimatedVersion(u.getAvatar()).getComputerTexture(), this);
	}

	/**
	 * revalidates all the buttons
	 */
	public void validateButtons() {
		buttons.forEach(b -> b.setEnabled(b.getNumber() <= u.getMaxLevel()));
	}

	/**
	 * the panel which contains the level selectors
	 */
	private class LevelPanel extends JPanel {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 1L;

		/**
		 * private constructor
		 */
		private LevelPanel() {
			super(new GridBagLayout());
			setOpaque(true);
			setBackground(Style.PANEL);
			setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

			GridBagConstraints gbc = new GridBagConstraints();
			gbc.insets = new Insets(16, 16, 16, 16);

			int index = 1;
			for (int row = 0; row < 2; row++) {
				for (int col = 0; col < 4; col++) {
					LevelButton b = new LevelButton(index);
					b.addActionListener(actionListener);
					b.setEnabled(index <= u.getMaxLevel());
					Style.size(b, LevelButton.SIZE, LevelButton.SIZE);

					gbc.gridx = col;
					gbc.gridy = row;
					add(b, gbc);

					buttons.add(b);
					index++;
				}
			}
		}
	}

	/**
	 * the single level button that can select a level
	 */
	private static class LevelButton extends JButton {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 1L;
		/**
		 * the size of the button
		 */
		private static final int SIZE = 110;

		/**
		 * the number of the level
		 */
		private final int n;

		/**
		 * the private builder of a level selector button
		 * @param n the number of the level
		 */
		private LevelButton(int n) {
			this.n = n;
			setActionCommand(String.valueOf(n));
			Style.iconButton(this, Utility.loadImage(Path.of("resources", "images", "numbers", n + ".png")), SIZE, "LEVEL " + n);
		}

		/**
		 * returns the number of the level selector button
		 * @return the number
		 */
		public int getNumber() {
			return n;
		}
	}
}
