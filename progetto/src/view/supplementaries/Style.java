package view.supplementaries;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.Insets;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.border.EmptyBorder;

/**
 * The common style of the interface: fonts, colors and the look of the icon buttons.
 * Fonts, icons and sizes registered here grow and shrink with the window
 */
public final class Style {

	/**
	 * the color of the texts
	 */
	public static final Color TEXT = Color.WHITE;

	/**
	 * the color used to highlight titles and scores
	 */
	public static final Color ACCENT = new Color(0xffd75a);

	/**
	 * the translucent color of the panels drawn over the backgrounds
	 */
	public static final Color PANEL = new Color(12, 16, 30, 190);

	/**
	 * the font family of the interface
	 */
	private static final String FAMILY = Font.SANS_SERIF;

	/**
	 * the size of the window the interface was designed for
	 */
	public static final int BASE_WIDTH = 1340, BASE_HEIGHT = 860;

	/**
	 * keys of the properties saved in the components to scale them
	 */
	private static final String FONT_SIZE = "style.fontSize", FONT_BOLD = "style.fontBold", ICON = "style.icon",
			ICON_SIZE = "style.iconSize", SIZE = "style.size", SCALE = "style.scale", BORDER = "style.border";

	/**
	 * the current scale of the interface
	 */
	private static double scale = 1;

	/**
	 * private constructor
	 */
	private Style() {}

	/**
	 * returns the bold font of the interface
	 * @param size the size of the font
	 * @return the font
	 */
	public static Font bold(float size) {
		return new Font(FAMILY, Font.BOLD, Math.round(size));
	}

	/**
	 * returns the plain font of the interface
	 * @param size the size of the font
	 * @return the font
	 */
	public static Font plain(float size) {
		return new Font(FAMILY, Font.PLAIN, Math.round(size));
	}

	/**
	 * returns the current scale of the interface
	 * @return the scale, 1 when the window has its original size
	 */
	public static double getScale() {
		return scale;
	}

	/**
	 * returns a size multiplied by the current scale
	 * @param size the size for the original window
	 * @return the scaled size
	 */
	public static int scaled(double size) {
		return (int) Math.round(size * scale);
	}

	/**
	 * gives a component a font that grows and shrinks with the window
	 * @param c the component
	 * @param size the size of the font for the original window
	 * @param bold if the font is bold
	 */
	public static void font(JComponent c, float size, boolean bold) {
		c.putClientProperty(FONT_SIZE, size);
		c.putClientProperty(FONT_BOLD, bold);
		c.setFont(bold ? bold(size * (float) scale) : plain(size * (float) scale));
	}

	/**
	 * gives a button an icon that grows and shrinks with the window
	 * @param b the button
	 * @param icon the image of the icon
	 * @param size the size of the icon for the original window
	 */
	public static void icon(AbstractButton b, Image icon, int size) {
		if (icon == null) return;
		b.putClientProperty(ICON, icon);
		b.putClientProperty(ICON_SIZE, size);
		int side = Math.max(1, scaled(size));
		b.setIcon(new ImageIcon(Utility.resizeImage(icon, side, side)));
	}

	/**
	 * gives a button an icon as big as the image, that grows and shrinks with the window
	 * @param b the button
	 * @param icon the image of the icon
	 */
	public static void icon(AbstractButton b, Image icon) {
		if (icon != null) icon(b, icon, icon.getWidth(null));
	}

	/**
	 * gives a component a preferred size that grows and shrinks with the window
	 * @param c the component
	 * @param width the width for the original window
	 * @param height the height for the original window
	 */
	public static void size(JComponent c, int width, int height) {
		Dimension d = new Dimension(width, height);
		c.putClientProperty(SIZE, d);
		Dimension scaledSize = new Dimension(scaled(width), scaled(height));
		c.setPreferredSize(scaledSize);
		c.setMinimumSize(scaledSize);
		if (c.getMaximumSize().width < Integer.MAX_VALUE / 2) c.setMaximumSize(scaledSize);
	}

	/**
	 * computes the scale of the interface from the size of a component
	 * @param width the width of the component
	 * @param height the height of the component
	 */
	public static void updateScale(int width, int height) {
		if (width <= 0 || height <= 0) return;
		scale = Math.max(0.5, Math.min(width / (double) BASE_WIDTH, height / (double) BASE_HEIGHT));
	}

	/**
	 * applies the current scale to all the components inside a container
	 * @param root the container
	 */
	public static void rescale(Container root) {
		for (Component child : root.getComponents()) {
			if (child instanceof JComponent c && !Double.valueOf(scale).equals(c.getClientProperty(SCALE))) {
				c.putClientProperty(SCALE, scale);
				if (c.getClientProperty(FONT_SIZE) instanceof Float size)
					font(c, size, Boolean.TRUE.equals(c.getClientProperty(FONT_BOLD)));
				if (c instanceof AbstractButton b && b.getClientProperty(ICON) instanceof Image image)
					icon(b, image, (Integer) b.getClientProperty(ICON_SIZE));
				if (c.getClientProperty(SIZE) instanceof Dimension d)
					size(c, d.width, d.height);
				if (c.getBorder() instanceof EmptyBorder border && c.getClientProperty(BORDER) == null)
					c.putClientProperty(BORDER, border.getBorderInsets());
				if (c.getClientProperty(BORDER) instanceof Insets in)
					c.setBorder(BorderFactory.createEmptyBorder(scaled(in.top), scaled(in.left),
						scaled(in.bottom), scaled(in.right)));
			}
			if (child instanceof Container container) rescale(container);
		}
		root.revalidate();
		root.repaint();
	}

	/**
	 * makes a button show only its icon, with a tooltip that explains what it does
	 * @param button the button
	 * @param icon the icon
	 * @param size the size of the icon
	 * @param tooltip the text shown when the mouse is over the button
	 */
	public static void iconButton(AbstractButton button, Image icon, int size, String tooltip) {
		button.setText("");
		button.setToolTipText(tooltip);
		icon(button, icon, size);
		button.setContentAreaFilled(false);
		button.setBorderPainted(false);
		button.setFocusPainted(false);
		button.setOpaque(false);
	}

}
