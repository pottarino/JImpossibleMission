package view.supplementaries;

import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;
import javax.imageio.ImageIO;

/**
 * Utility methods for the view
 */
public final class Utility {

	/**
	 * the images already loaded from the disk, so every file is read only once
	 */
	private static final Map<Path, Image> IMAGES = new ConcurrentHashMap<>();

	/**
	 * the animations already loaded from the disk
	 */
	private static final Map<Path, Image[]> ANIMATIONS = new ConcurrentHashMap<>();

	/**
	 * the images already loaded and resized to a certain size
	 */
	private static final Map<String, BufferedImage> RESIZED = new ConcurrentHashMap<>();

	/**
	 * the last scaled version of the images drawn with drawCover and drawContain
	 */
	private static final Map<Image, BufferedImage> SCALED = new WeakHashMap<>();

	/**
	 * constructor method
	 */
	private Utility() {}

	/**
	 * loads an image from a path. Every image is read from the disk only the first time
	 * @param path the path of the image
	 * @return the image, or null if it can't be loaded
	 */
	public static Image loadImage(Path path) {
		Image cached = IMAGES.get(path);
		if (cached != null) return cached;
		try (InputStream is = Files.newInputStream(path)) {
			Image image = ImageIO.read(is);
			if (image != null) IMAGES.put(path, image);
			return image;
		} catch (IOException e) {
			System.err.println("not loading " + path);
			e.printStackTrace();
			return null;
		}
	}

	/**
	 * loads an animation from its folder path. The frames are sorted by the number in their file name
	 * @param folder the folder of the animation
	 * @return the frames of the animation
	 */
	public static Image[] loadAnimation(Path folder) {
		Image[] cached = ANIMATIONS.get(folder);
		if (cached != null) return cached;
		try (Stream<Path> frames = Files.list(folder)) {
			Image[] animation = frames.sorted(Comparator.comparingInt(Utility::frameNumber).thenComparing(Path::toString))
					.map(Utility::loadImage)
					.toArray(Image[]::new);
			ANIMATIONS.put(folder, animation);
			return animation;
		} catch (IOException e) {
			e.printStackTrace();
			return new Image[0];
		}
	}

	/**
	 * private helper that returns the number contained in the file name of a frame
	 * @param frame the path of the frame
	 * @return the number of the frame, or 0 if the name has no number
	 */
	private static int frameNumber(Path frame) {
		String digits = frame.getFileName().toString().replaceAll("\\D", "");
		return digits.isEmpty() ? 0 : Integer.parseInt(digits);
	}

	/**
	 * resizes an image with a scale
	 * @param original the image
	 * @param multiplier the multiplier
	 * @return the scaled image
	 */
	public static Image resizeImage(Image original, double multiplier) {
		int width = (int) (original.getWidth(null) * multiplier);
		int height = (int) (original.getHeight(null) * multiplier);
		return original.getScaledInstance(width, height, Image.SCALE_SMOOTH);
	}

	/**
	 * resizes an image to a certain size
	 * @param original the image
	 * @param width the new width
	 * @param height the new height
	 * @return the resized image
	 */
	public static BufferedImage resizeImage(Image original, int width, int height) {
		BufferedImage resized = new BufferedImage(Math.max(1, width), Math.max(1, height), BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2d = resized.createGraphics();
		g2d.drawImage(original.getScaledInstance(resized.getWidth(), resized.getHeight(), Image.SCALE_SMOOTH), 0, 0, null);
		g2d.dispose();
		return resized;
	}

	/**
	 * draws an image so that it covers the whole component, keeping its proportions.
	 * The parts of the image that exceed the component are cut equally on both sides
	 * @param g the graphics
	 * @param image the image
	 * @param comp the component
	 */
	public static void drawCover(Graphics g, Image image, Component comp) {
		if (image == null || comp.getWidth() <= 0 || comp.getHeight() <= 0) return;
		int iw = image.getWidth(comp), ih = image.getHeight(comp);
		if (iw <= 0 || ih <= 0) return;
		double scale = Math.max(comp.getWidth() / (double) iw, comp.getHeight() / (double) ih);
		int w = (int) Math.ceil(iw * scale), h = (int) Math.ceil(ih * scale);
		g.drawImage(scaled(image, w, h), (comp.getWidth() - w) / 2, (comp.getHeight() - h) / 2, comp);
	}

	/**
	 * draws an image as big as possible inside an area, keeping its proportions and centering it
	 * @param g the graphics
	 * @param image the image
	 * @param comp the component used as observer
	 * @param x the x of the area
	 * @param y the y of the area
	 * @param width the width of the area
	 * @param height the height of the area
	 */
	public static void drawContain(Graphics g, Image image, Component comp, int x, int y, int width, int height) {
		if (image == null || width <= 0 || height <= 0) return;
		int iw = image.getWidth(comp), ih = image.getHeight(comp);
		if (iw <= 0 || ih <= 0) return;
		double scale = Math.min(width / (double) iw, height / (double) ih);
		int w = (int) (iw * scale), h = (int) (ih * scale);
		g.drawImage(scaled(image, w, h), x + (width - w) / 2, y + (height - h) / 2, comp);
	}

	/**
	 * private helper that returns an image scaled to a certain size.
	 * The last scaled version of every image is kept, so it is not scaled again at every repaint
	 * @param image the image
	 * @param width the width
	 * @param height the height
	 * @return the scaled image
	 */
	private static synchronized Image scaled(Image image, int width, int height) {
		BufferedImage cached = SCALED.get(image);
		if (cached == null || cached.getWidth() != width || cached.getHeight() != height) {
			cached = new BufferedImage(Math.max(1, width), Math.max(1, height), BufferedImage.TYPE_INT_ARGB);
			Graphics2D g2d = cached.createGraphics();
			g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
			g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
			g2d.drawImage(image, 0, 0, width, height, null);
			g2d.dispose();
			SCALED.put(image, cached);
		}
		return cached;
	}

	/**
	 * loads an image resized to a certain size
	 * @param path the image path
	 * @param width the new width
	 * @param height the new height
	 * @return the resized image
	 */
	public static BufferedImage loadImageResized(Path path, int width, int height) {
		Image original = loadImage(path);
		if (original == null) throw new IllegalArgumentException("error with path " + path);
		return RESIZED.computeIfAbsent(path + "@" + width + "x" + height, k -> resizeImage(original, width, height));
	}

}
