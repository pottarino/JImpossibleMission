package view.panels;

import view.supplementaries.Style;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.nio.file.Path;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import controller.Avatar;
import controller.User;
import view.buttons.GoBackButton;
import view.buttons.GoToMenuButton;
import controller.listeners.StartGameListener;
import view.supplementaries.Utility;

/**
 * Class made for creating a new User
 */
public class NewGamePanel extends JPanel {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	/**
	 * the field for the name of the user
	 */
	private NameField nameField;
	/**
	 * the avatar selector
	 */
	private AvatarSelector avatarSelector;

	/**
	 * constructor method
	 */
	public NewGamePanel() {
		this.setLayout(new BorderLayout());

		nameField = new NameField("Insert name...");
		nameField.setHorizontalAlignment(JTextField.CENTER);
		add(nameField, BorderLayout.NORTH);

		avatarSelector = new AvatarSelector();
		add(avatarSelector, BorderLayout.CENTER);

		SwingUtilities.invokeLater(() -> nameField.requestFocusInWindow());

		Timer timer = new Timer(1000 / 6, e -> updateSprites());
		timer.start();
	}

	/**
	 * updates the sprites of the selector and the logic
	 */
	public void updateSprites() {
		avatarSelector.updateSprites();
		repaint();
		revalidate();
	}

	/**
	 * the class of the name field of the player
	 */
	public class NameField extends JTextField {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 1L;

		/**
		 * the placeholder
		 */
		private final String placeholder;
		/**
		 * constructor method
		 * @param placeholder the String to be displayed when no name has been selected
		 */
		public NameField(String placeholder) {
			super(placeholder);
			this.placeholder = placeholder;
			Style.size(this, 300, 56);
			Style.font(this, 30, true);
			setOpaque(true);
			setBackground(Color.BLACK);
			setForeground(Color.WHITE);
			addFocusListener(new FocusAdapter() {
				@Override
				public void focusGained(FocusEvent e) {
					if (getText().equals(placeholder)) setText("");
				}

				@Override
				public void focusLost(FocusEvent e) {
					if (getText().isEmpty()) setText(placeholder);
				}
			});
		}
		/**
		 * checks if a name has been selected
		 * @return true if the field contains a name
		 */
		private boolean checkIfValid() {
			return !getText().isEmpty() && !getText().equals(placeholder);
		}
	}

	/**
	 * the panel for selecting the avatar
	 */
	public class AvatarSelector extends JPanel {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 1L;
		/**
		 * the index of the selected avatar viewer
		 */
		private int showing;
		/**
		 * the list of all the avatar viewers
		 */
		private AvatarViewer[] avatars;
		/**
		 * the main viewer that is being selected
		 */
		private EnhancedAvatarViewer mainViewer;
		/**
		 * the field with the lore of the avatar
		 */
		private JTextArea loreField;

		/**
		 * the background of the panel
		 */
		private Image backgroundImage;

		/**
		 * the start game button
		 */
		private StartGameButton button;

		/**
		 * Constructor method
		 */
		public AvatarSelector() {
			super(new GridBagLayout());

			GridBagConstraints gbc = new GridBagConstraints();
			gbc.insets = new Insets(10, 10, 10, 10);

			avatars = new AvatarViewer[Avatar.values().length];
			int i = 0;
			for (Avatar avatar : Avatar.values()) {
				AvatarViewer av = new AvatarViewer(avatar);
				av.setOpaque(false);
				Style.size(av, 120, 120);
				av.setToolTipText(avatar.name);
				av.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
				int index = i;
				av.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						select(index);
					}
				});
				avatars[i++] = av;
			}

			showing = 0;
			avatars[0].setSelected(true);
			mainViewer = new EnhancedAvatarViewer(avatars[0]);
			Style.size(mainViewer, 300, 300);
			backgroundImage = avatars[0].getAvatar().getComputerTexture();

			loreField = new JTextArea(avatars[0].getAvatar().avatar.lore);
			loreField.setEditable(false);
			loreField.setOpaque(true);
			loreField.setBackground(Style.PANEL);
			loreField.setForeground(Color.WHITE);
			Style.font(loreField, 22, false);
			loreField.setLineWrap(true);
			loreField.setWrapStyleWord(true);
			Style.size(loreField, 700, 420);
			loreField.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

			gbc.gridx = 0;
			gbc.gridy = 0;
			gbc.weightx = 1.0;
			gbc.weighty = 1.0;
			add(mainViewer, gbc);

			gbc.gridx = 1;
			gbc.gridwidth = 2;
			gbc.fill = GridBagConstraints.BOTH;
			add(loreField, gbc);

			gbc.gridy = 1;
			gbc.gridwidth = 1;
			gbc.weighty = 0;
			gbc.fill = GridBagConstraints.NONE;
			gbc.gridx = 1;
			button = new StartGameButton();
			add(button, gbc);

			JPanel avatarPanel = new JPanel(new GridLayout(1, avatars.length, 24, 0));
			avatarPanel.setOpaque(false);
			for (AvatarViewer av : avatars) {
				avatarPanel.add(av);
			}
			gbc.gridx = 0;
			gbc.gridy = 2;
			gbc.gridwidth = 3;
			add(avatarPanel, gbc);

			gbc.gridy = 3;
			gbc.gridwidth = 1;
			gbc.anchor = GridBagConstraints.WEST;
			add(new GoBackButton(), gbc);

			gbc.gridx = 2;
			gbc.anchor = GridBagConstraints.EAST;
			add(new GoToMenuButton(), gbc);
		}

		/**
		 * avatar getter
		 * @return the selected avatar
		 */
		public Avatar getAvatar() {
			return avatars[showing].getAvatar().avatar;
		}

		/**
		 * selects one of the avatars and shows its lore
		 * @param index the index of the avatar
		 */
		public void select(int index) {
			showing = index;
			for (int k = 0; k < avatars.length; k++) avatars[k].setSelected(k == showing);
			mainViewer.setAvatar(avatars[showing].getAvatar().avatar);
			loreField.setText(avatars[showing].getAvatar().avatar.lore);
			loreField.setCaretPosition(0);
			backgroundImage = avatars[showing].getAvatar().getComputerTexture();
			repaint();
		}

		/**
		 * returns the user created with the inserted name and the selected avatar
		 * @return the new user
		 */
		public User returnSelected() {
			return new User(nameField.getText(), mainViewer.getAvatar().avatar);
		}

		/**
		 * updates all the sprites
		 */
		public void updateSprites() {
			for(AvatarViewer avatar: avatars) {
				avatar.updateSprite();
			}
			mainViewer.updateSprite();
			button.update();
		}

		/**
		 * paint component override
		 */
		@Override
		public void paintComponent(Graphics g) {
			super.paintComponent(g);
			Utility.drawCover(g, backgroundImage, this);
		}

		/**
		 * button that starts the game
		 */
		private class StartGameButton extends JButton {

			/**
			 * serialVersionUID
			 */
			private static final long serialVersionUID = 1L;

			/**
			 * private constructor
			 */
			private StartGameButton() {
				addActionListener(new StartGameListener(AvatarSelector.this));
				Style.iconButton(this, Utility.loadImage(Path.of("resources", "images", "miscellaneous", "play.png")), 110, "START THE GAME");
				update();
			}

			/**
			 * shows the button only when a name has been inserted
			 */
			private void update() {
				setVisible(nameField.checkIfValid());
			}
		}
	}
}
