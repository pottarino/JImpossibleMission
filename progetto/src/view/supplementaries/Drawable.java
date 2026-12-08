package view.supplementaries;

import java.awt.Image;

/**
 * SAM interface.
 */
@FunctionalInterface
public interface Drawable {

	/**
	 * every drawable has an Image
	 * @return the image
	 */
	Image getImage();

}
