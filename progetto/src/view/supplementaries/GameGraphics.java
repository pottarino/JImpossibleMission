package view.supplementaries;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.TexturePaint;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import javax.swing.JComponent;
import model.GameObject;
import model.collisions.Collidable;
import model.entities.Living;
import model.entities.Player;
import model.scenario.AbstractExitDoor;
import model.scenario.AbstractFurniture;
import model.scenario.AbstractPlatform;
import model.scenario.Computer;
import view.decorators.ComputerDecorator;
import view.decorators.PlayerAnimator;
import view.panels.GamingPanel;

/**
 * helper for drawing the game parts
 */
public final class GameGraphics {

	/**
	 * the player animator instance
	 */
	private static PlayerAnimator p = PlayerAnimator.getInstance();

	/**
	 * the texture paints already created for the backgrounds
	 */
	private static final Map<Image, TexturePaint> TEXTURES = new HashMap<>();

	/**
	 * private constructor
	 */
	private GameGraphics() {}

	/**
	 * draws the inspecting bar
	 * @param g graphics
	 * @param areaWidth the width of the area where the bar is centered
	 * @param areaHeight the height of the area where the bar is centered
	 * @param totalTime the total time of the inspection
	 * @param inspectingStartTime when the inspection has started
	 */
	public static void drawInspecting(Graphics g, int areaWidth, int areaHeight, int totalTime, long inspectingStartTime) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		int width = 360;
		int height = 130;
		long totalMillis = totalTime * 1000L;
		int x = (areaWidth - width) / 2;
		int y = (areaHeight - height) / 2;

		g2.setColor(Style.PANEL);
		g2.fillRoundRect(x, y, width, height, 30, 30);
		g2.setColor(Style.ACCENT);
		g2.drawRoundRect(x, y, width, height, 30, 30);

		g2.setFont(Style.bold(30));
		String text = "INSPECTING...";
		int textWidth = g2.getFontMetrics().stringWidth(text);
		g2.setColor(Style.TEXT);
		g2.drawString(text, x + (width - textWidth) / 2, y + 48);

		long elapsed = System.currentTimeMillis() - inspectingStartTime;
		elapsed = Math.min(elapsed, totalMillis);

		int maxBarWidth = width - 40;
		int barWidth = (int) ((elapsed / (double) totalMillis) * maxBarWidth);

		g2.setColor(new Color(255, 255, 255, 40));
		g2.fillRoundRect(x + 20, y + 72, maxBarWidth, 30, 15, 15);
		g2.setColor(new Color(0x38b25a));
		g2.fillRoundRect(x + 20, y + 72, barWidth, 30, 15, 15);
		g2.dispose();
	}


	/**
	 * draws the hearts of the user
	 * @param g the graphics
	 * @param j the component
	 * @param areaWidth the width of the area where the hearts are drawn, aligned to the right
	 */
	public static void drawHearts(Graphics g, JComponent j, int areaWidth) {
		for (int i = 0; i < Player.getInstance().getLives(); i++)
			g.drawImage(GamingPanel.HEART_IMG, areaWidth - 16 * ((i % 10) + 1) - 32, i < 10 ? 0 : 50, j);
	}

	/**
	 * draws the game items
	 * @param g the graphics
	 * @param j the component
	 * @param items the items
	 */
	public static void drawItems(Graphics g, JComponent j, List<GameObject> items){
		drawScenario(g, j, ofType(items, AbstractPlatform.class), ofType(items, AbstractFurniture.class));
		drawEntities(g, j, ofType(items, Living.class));
	}

	/**
	 * private helper that returns the items of a certain type
	 * @param <T> the type
	 * @param items the items
	 * @param type the class of the type
	 * @return the stream of the items of that type
	 */
	private static <T> Stream<T> ofType(List<GameObject> items, Class<T> type) {
		return items.stream().filter(type::isInstance).map(type::cast);
	}

	/**
	 * draws the scenario
	 * @param g the graphics
	 * @param j the component
	 * @param platforms the platforms
	 * @param furnitures the furnitures
	 */
	private static void drawScenario(Graphics g, JComponent j, Stream<AbstractPlatform> platforms, Stream<AbstractFurniture> furnitures) {
		platforms.forEach(platform -> {
			BufferedImage img = (BufferedImage) ((Drawable) platform).getImage();
			int tiles = ((Collidable) platform).getBounds().getWidth() / img.getWidth();
			for (int i = 0; i < tiles; i++)
			g.drawImage(img, platform.getX() + i * img.getWidth(), platform.getY(), j);
		});
		furnitures.forEach(furniture -> g.drawImage(((Drawable) furniture).getImage(), furniture.getX(), furniture.getY(), j));
	}

	/**
	 * draws the entities
	 * @param g the graphics
	 * @param j the component
	 * @param entities the entities
	 */
	private static void drawEntities(Graphics g, JComponent j, Stream<Living> entities) {
		entities.forEach(entity -> g.drawImage(((Drawable) entity).getImage(), entity.getX(), entity.getY(), j));
	}

	/**
	 * draws the exit door
	 * @param g the graphics
	 * @param j the component
	 * @param ed the exit door
	 */
	public static void drawExitDoor(Graphics g, JComponent j, AbstractExitDoor ed) {
		g.drawImage(((Drawable) ed).getImage(), ed.getX(), ed.getY(), j);
	}

	/**
	 * draws the player
	 * @param g the graphics
	 * @param j the component
	 */
	public static void drawPlayer(Graphics g, JComponent j) {
		g.drawImage(p.getImage(), p.getX(), p.getY(), j);
	}

	/**
	 * draws the computer image
	 * @param g the graphics
	 * @param computer the computer
	 * @param j the component
	 */
	public static void drawComputer(Graphics g, ComputerDecorator computer, JComponent j) {
		g.drawImage(computer.getImage(), computer.getX(), computer.getY(), Computer.COMPUTER_WIDTH, Computer.COMPUTER_HEIGHT, j);
	}

	/**
	 * fills an area with a texture
	 * @param g the graphics
	 * @param comp the component
	 * @param texture the texture
	 * @param area the area to fill
	 */
	public static void drawBackground(Graphics g, JComponent comp, Image texture, Rectangle area) {
		Graphics2D g2 = (Graphics2D) g;
		g2.setPaint(TEXTURES.computeIfAbsent(texture, t -> {
			BufferedImage tile = Utility.resizeImage(t, t.getWidth(comp), t.getHeight(comp));
			return new TexturePaint(tile, new Rectangle(0, 0, tile.getWidth(), tile.getHeight()));
		}));
		g2.fill(area);
	}

}
