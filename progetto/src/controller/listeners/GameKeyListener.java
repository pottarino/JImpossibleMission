package controller.listeners;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import controller.Navigator;
import controller.Options;
import controller.GameRunner;
import model.entities.Player;


/**
 * This class has the role to decide which command call based off the input
 * @author Francesco Signori
 */
public class GameKeyListener implements KeyListener {

	/**
	 * the player instance
	 */
	private Player player = Player.getInstance();

	/**
	 * boolean for the space pressed
	 */
	private boolean spacePressed;

	/**
	 * A for moving left
	 * D for moving right
	 * W to make the elevator move upwards
	 * S to make the elevator move downwards
	 * SPACE to jump
	 * LSHIFT to inspect a furniture
	 * RSHIFT to open the computer
	 * ESC to pause and open settings
	 * @param e The pressed key
	 */
	@Override
	public void keyPressed(KeyEvent e) {
		if(player.isInspecting() || player.isDead()) return;
		switch (e.getKeyCode()) {
		case KeyEvent.VK_A:
			player.moveLeft();
			break;
		case KeyEvent.VK_D:
			player.moveRight();
			break;
		case KeyEvent.VK_W:
			player.interactWithComputer();
			player.raiseLift();
			player.openDoor();
			player.inspectFurniture();
			break;
		case KeyEvent.VK_S:
			player.lowerLift();
			break;
		case KeyEvent.VK_ESCAPE:
			Navigator.getInstance().navigate(Options.SETTINGS);
			GameRunner.getInstance().pause();
			break;
		case KeyEvent.VK_SPACE:
			if(!spacePressed) {
				player.jump();
				spacePressed = true;
			}
			break;
		default:
			break;
		}
	}

	/**
	 * if the player releases the key, it stops the action
	 */
	@Override
	public void keyReleased(KeyEvent e) {
		if(player.isInspecting() && e.getKeyCode() == KeyEvent.VK_W) player.stopInspecting();
		if(player.isMoving() && isMovingKey(e.getKeyCode())) player.stopMoving();
		if(e.getKeyCode() == KeyEvent.VK_SPACE) spacePressed = false;
	}

	/**
	 * returns if the number refers to a virtual A or a virtual D
	 * @param k the number
	 * @return if the number refers to a virtual A or a virtual D
	 */
	private boolean isMovingKey(int k) {
		return k == KeyEvent.VK_A || k == KeyEvent.VK_D;
	}

	/**
	 * empty
	 */
	@Override
	public void keyTyped(KeyEvent e) {
		// nothing to do here
	}
}
