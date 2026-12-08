package view.panels;

import view.supplementaries.Style;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.Image;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Observable;
import java.util.Observer;
import javax.swing.JPanel;
import javax.swing.Timer;
import controller.JImpossibleMission;
import controller.Levels;
import controller.Navigator;
import controller.User;
import controller.Options;
import controller.listeners.GameKeyListener;
import model.GameObject;
import model.Level;
import model.entities.Player;
import model.scenario.AbstractComputer;
import model.scenario.AbstractFurniture;
import view.decorators.ComputerDecorator;
import view.decorators.DecoratedCard;
import view.supplementaries.AudioManager;
import view.supplementaries.GameGraphics;
import view.supplementaries.Utility;

/**
 * A specific JPanel, which regulates the gaming
 */
@SuppressWarnings("deprecation")
public class GamingPanel extends JPanel implements Observer{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * heart png Path
	 */
	private static final Path HEART = Path.of("resources", "images", "miscellaneous", "heart.png");

	/**
	 * card found sound path
	 */
	private static final Path CARD_FOUND_PATH = Path.of("resources", "audio", "game", "cardfound.wav");

	/**
	 * Private code to end inspecting
	 */
	private static final String STOP_CODE = "STOP INSPECTING";

	/**
	 * size of the game world, drawn scaled to fit the panel
	 */
	public static final int WORLD_WIDTH = JImpossibleMission.FRAME_WIDTH, WORLD_HEIGHT = JImpossibleMission.FRAME_HEIGHT - 40;

	/**
	 * heart image
	 */
	public static final Image HEART_IMG = Utility.loadImage(HEART);

	/**
	 * The level which is going to be drawn in this panel
	 */
	private Level level;

	/**
	 * the boolean for inspecting
	 */
	private boolean inspecting;

	/**
	 * how much time is required by the inspection
	 */
	private int inspectingTime;

	/**
	 * returns an instance of a GamingPanel based off a level
	 * @param l the level
	 */
	public GamingPanel(Level l) {
		level = l;
		Player.getInstance().addObserver(this);
		addKeyListener(new GameKeyListener());
		setFocusable(true);
	}


	/**
	 * updates himself when the player notifies an update
	 */
	@Override
	public void update(Observable o, Object arg) {
		repaint();
		revalidate();
		if(arg instanceof AbstractFurniture furniture) {
			inspecting = true;
			inspectingTime = furniture.getType().getInspectingTime();
		}
		else if(STOP_CODE.equals(arg)) {
			inspecting = false;
			inspectingTime = 0;
		}
	}

	/**
	 * stops observing the player, to be called when the panel is not used anymore
	 */
	public void dispose() {
		Player.getInstance().deleteObserver(this);
	}

	/**
	 * gets a safe copy of the items
	 * @return the copy of the items
	 */
	public List<GameObject> getItemsCopy() {
		if(level.getItems() == null) return List.of();
		return new ArrayList<>(level.getItems()).stream()
				.filter(Objects::nonNull)
				.toList();
	}

	/**
	 * starts drawing a card by creating and displaying his panel for a limited time
	 * @param c the card to draw
	 */
	public void startDrawingCard(DecoratedCard c) {
		if(c.getNumber() == User.TOTAL_CARDS - 1) Navigator.getInstance().navigate(Options.WINNER);
		CardAcquiredPanel cap = new CardAcquiredPanel(c.getImage(), c.getNumber());
		int width = Style.scaled(512), height = Style.scaled(256);
		cap.setBounds((getWidth() - width) / 2, (getHeight() - height) / 2, width, height);
		add(cap);
		setComponentZOrder(cap, 0);
		repaint();
		AudioManager.getInstance().playFromPath(CARD_FOUND_PATH);
		Timer t = new Timer(3000, e -> {
			remove(cap);
			repaint();
			((Timer)e.getSource()).stop();
		});
		t.start();
	}

	/**
	 * Paints all Drawable components of the level
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		if(isShowing() && !hasFocus()) requestFocusInWindow();

		Graphics2D g2 = (Graphics2D) g.create();
		double scale = getScale();
		g2.translate((getWidth() - WORLD_WIDTH * scale) / 2, (getHeight() - WORLD_HEIGHT * scale) / 2);
		g2.scale(scale, scale);

		GameGraphics.drawBackground(g2, this, Levels.values()[level.getN() - 1].background, getVisibleWorld(scale));
		GameGraphics.drawHearts(g2, this, WORLD_WIDTH);
		if(level.getExitDoor() != null && level.getExitDoor().isVisible()) GameGraphics.drawExitDoor(g2, this, level.getExitDoor());
		GameGraphics.drawItems(g2, this, getItemsCopy());
		for(AbstractComputer pc : level.getComputers()) {
			if(pc instanceof ComputerDecorator computer) GameGraphics.drawComputer(g2, computer, this);
		}
		GameGraphics.drawPlayer(g2, this);
		if(inspecting) {
			GameGraphics.drawInspecting(g2, WORLD_WIDTH, WORLD_HEIGHT, inspectingTime, Player.getInstance().getInspectingStartTime());
		}
		g2.dispose();
	}

	/**
	 * returns the scale used to draw the game world, so that it fits the panel keeping its proportions
	 * @return the scale of the game world
	 */
	private double getScale() {
		if(getWidth() <= 0 || getHeight() <= 0) return 1;
		return Math.min(getWidth() / (double) WORLD_WIDTH, getHeight() / (double) WORLD_HEIGHT);
	}

	/**
	 * returns the part of the game world that is visible in the panel, borders included
	 * @param scale the scale of the game world
	 * @return the visible area, in game world coordinates
	 */
	private Rectangle getVisibleWorld(double scale) {
		int x = (int) Math.floor(-(getWidth() - WORLD_WIDTH * scale) / 2 / scale);
		int y = (int) Math.floor(-(getHeight() - WORLD_HEIGHT * scale) / 2 / scale);
		return new Rectangle(x, y, (int) Math.ceil(getWidth() / scale) + 1, (int) Math.ceil(getHeight() / scale) + 1);
	}

}
