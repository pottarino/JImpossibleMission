package view.panels;

import view.supplementaries.Style;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.Timer;
import controller.Avatar;
import controller.User;
import view.buttons.GoToMenuButton;
import controller.listeners.UserButtonListener;
import view.AnimatedAvatar;

import view.supplementaries.Utility;

import static view.supplementaries.Utility.loadImage;

/**
 * The load user panel. Here you can load your user from saves!
 */
public class LoadUserPanel extends JPanel {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * the image shown when no users are saved
	 */
	private static final Path NO_USERS_PATH = Path.of("resources", "images", "miscellaneous", "no users.png");

	/**
	 * users list
	 */
	private List<User> users;

	/**
	 * which user panel is being showed
	 */
	private int showing;
	/**
	 * the card layout
	 */
	private CardLayout cd;
	/**
	 * the panels list
	 */
	private List<UserPanel> panels;

	/**
	 * constructor method
	 */
	public LoadUserPanel() {
		cd = new CardLayout();
		this.setLayout(cd);
		panels = new ArrayList<>();
		recreatePanel();
	}

	/**
	 * shows the next user panel
	 */
	private void showNext() {
		showing = showing == users.size() - 1 ? 0 : showing + 1;
		cd.show(this, showing + "");
	}

	/**
	 * shows the previous user panel
	 */
	private void showPrevious() {
		showing = showing == 0 ? users.size() - 1 : showing - 1;
		cd.show(this, showing + "");
	}

	/**
	 * updates the user panels, creating them again if the saved users have changed
	 */
	public void reupdate() {
		List<User> saved = User.getUsers();
		if(!saved.equals(users)) {
			recreatePanel(saved);
			return;
		}
		users = saved;
		for(int i = 0; i < panels.size(); i++) {
			panels.get(i).reupdate(saved.get(i));
		}
	}

	/**
	 * re creates the user panels from the saved users
	 */
	public void recreatePanel() {
		recreatePanel(User.getUsers());
	}

	/**
	 * private helper that re creates the user panels
	 * @param saved the saved users
	 */
	private void recreatePanel(List<User> saved) {
		panels.forEach(UserPanel::stopAnimation);
		removeAll();
		panels.clear();
		users = saved;
		showing = 0;
		int u = 0;
		for (User user : users) {
			UserPanel panel = new UserPanel(user);
			this.add(panel, "" + u++);
			panels.add(panel);
		}
		if(users.isEmpty()) {
			this.add(new NoUsersPanel(), "NO USERS");
			cd.show(this, "NO USERS");
		}
		else cd.show(this, showing + "");
		revalidate();
		repaint();
	}

	/**
	 * private helper that creates a button that shows only its icon
	 * @param icon the name of the icon image
	 * @param size the size of the icon
	 * @param tooltip the text shown when the mouse is over the button
	 * @param listener what the button does
	 * @return the button
	 */
	private static JButton iconButton(String icon, int size, String tooltip, ActionListener listener) {
		JButton button = new JButton();
		Style.iconButton(button, loadImage(Path.of("resources", "images", "miscellaneous", icon)), size, tooltip);
		button.addActionListener(listener);
		return button;
	}

	/**
	 * the panel shown when no users are saved
	 */
	private class NoUsersPanel extends JPanel{

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 1L;

		/**
		 * private constructor
		 */
		private NoUsersPanel() {
			setLayout(new GridBagLayout());

			GridBagConstraints gbc = new GridBagConstraints();
			gbc.gridx = 0;
			gbc.gridy = 0;
			gbc.anchor = GridBagConstraints.CENTER;
			gbc.weightx = 1.0;
			gbc.weighty = 1.0;

			add(new GoToMenuButton(), gbc);
		}

		/**
		 * the background image
		 */
		private final Image background = loadImage(NO_USERS_PATH);

		/**
		 * paint component override
		 */
		@Override
		public void paintComponent(Graphics g) {
			super.paintComponent(g);
			Utility.drawCover(g, background, this);
		}
	}

	/**
	 * the user panel that shows main information for a user
	 */
	private class UserPanel extends JPanel {

		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 1L;
		/**
		 * the texture of the background
		 */
		private Image texture;
		/**
		 * the user that is being displayed
		 */
		private User user;
		/**
		 * the avatar viewer
		 */
		private EnhancedAvatarViewer avatar;
		/**
		 * the user data panel
		 */
		private UserDataPanel udp;

		/**
		 * the timer of the avatar animation
		 */
		private Timer timer;

		/**
		 * private constructor
		 * @param u the user
		 */
		private UserPanel(User u) {
			setLayout(new GridBagLayout());
			GridBagConstraints gbc = new GridBagConstraints();

			Avatar av = u.getAvatar();
			avatar = new EnhancedAvatarViewer(av);
			Style.size(avatar, 200, 200);
			avatar.setOpaque(false);
			texture = AnimatedAvatar.getAnimatedVersion(av).getComputerTexture();
			this.user = u;
			udp = new UserDataPanel();
			udp.setVisible(true);

			gbc.fill = GridBagConstraints.NONE;
			gbc.gridx = 1;
			gbc.gridy = 1;
			gbc.weightx = 0;
			gbc.weighty = 0;
			gbc.anchor = GridBagConstraints.CENTER;
			add(avatar, gbc);

			gbc.gridx = 1;
			gbc.gridy = 0;
			gbc.weightx = 1;
			gbc.weighty = 0.3;
			gbc.fill = GridBagConstraints.BOTH;
			add(udp, gbc);

			gbc.fill = GridBagConstraints.NONE;
			gbc.gridx = 0;
			gbc.gridy = 3;
			gbc.weightx = 0.5;
			gbc.weighty = 0.5;
			add(iconButton("previous.png", 64, "PREVIOUS USER", e -> showPrevious()), gbc);

			gbc.gridx = 2;
			gbc.gridy = 3;
			gbc.weightx = 0.5;
			gbc.weighty = 0.5;
			add(iconButton("next.png", 64, "NEXT USER", e -> showNext()), gbc);

			gbc.gridx = 0;
			gbc.gridy = 0;
			JButton select = iconButton("play.png", 72, "PLAY", new UserButtonListener());
			select.setActionCommand(user.getUsername());
			add(select, gbc);

			gbc.gridx = 2;
			gbc.gridy = 0;
			add(iconButton("data.png", 64, "SHOW DATA", e -> udp.setVisible(true)), gbc);

			gbc.gridx = 1;
			gbc.gridy = 2;
			add(new GoToMenuButton(), gbc);

			timer = new Timer(1000 / 6, e -> updateSprites());
			timer.start();
		}

		/**
		 * stops the avatar animation
		 */
		public void stopAnimation() {
			timer.stop();
		}

		/**
		 * reupdates the text of the user data
		 * @param updated the updated version of the user
		 */
		public void reupdate(User updated) {
			user = updated;
			udp.label.setText(user.toString());
		}

		/**
		 * updates the sprites
		 */
		public void updateSprites() {
			avatar.updateSprite();
			repaint();
			revalidate();
		}

		/**
		 * paint component override
		 */
		@Override
		public void paintComponent(Graphics g) {
			super.paintComponent(g);
			Utility.drawCover(g, texture, this);
		}

		/**
		 * the user data panel
		 */
		private class UserDataPanel extends JPanel {

			/**
			 * serialVersionUID
			 */
			private static final long serialVersionUID = 1L;
			/**
			 * the text area with the data
			 */
			private JTextArea label;

			/**
			 * private constructor
			 */
			private UserDataPanel() {
				super(new BorderLayout());
				setOpaque(false);

				JPanel content = new JPanel(new BorderLayout());
				content.setOpaque(false);

				label = new JTextArea();
				label.setEditable(false);
				label.setFocusable(false);
				label.setLineWrap(true);
				label.setWrapStyleWord(true);
				Style.font(label, 28, true);
				label.setForeground(Color.WHITE);
				label.setBackground(new Color(0, 0, 0, 180));
				label.setOpaque(true);
				label.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

				label.setText(user.toString());

				content.add(label, BorderLayout.CENTER);

				JButton close = iconButton("close.png", 48, "CLOSE", e -> udp.setVisible(false));

				JPanel bar = new JPanel(new BorderLayout());
				bar.setOpaque(false);
				bar.add(close, BorderLayout.EAST);

				add(bar, BorderLayout.NORTH);
				add(content, BorderLayout.CENTER);
			}
		}
	}
}
