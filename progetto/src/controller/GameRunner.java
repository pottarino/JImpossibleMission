package controller;

import model.Level;
import model.Model;
import model.Model.InstanceNotCreatedException;
import view.View;

/**
 * This class manages the game thread
 * Using singleton pattern
 */
public class GameRunner implements Runnable{

	/**
	 * boolean for playing
	 */
	private static volatile boolean playing;

	/**
	 * boolean for pause
	 */
	private static volatile boolean pause;

	/**
	 * the active game thread
	 */
	private static volatile Thread gameThread;

	/**
	 * console debug
	 */
	public static final boolean DEBUG = false;

	/**
	 * the instance of the class
	 */
	private static GameRunner instance;

	/**
	 * private constructor
	 */
	private GameRunner() {}

	/**
	 * the instance getter
	 * @return the instance
	 */
	public static synchronized GameRunner getInstance() {
		if(instance == null) instance = new GameRunner();
		return instance;
	}

	/**
	 * the run method
	 */
	public void run() {
		gameLoop();
	}

	/**
	 * the method for running the game
	 * @param lvl the level we are playing
	 */
	public synchronized void runGame(Level lvl) {
		if (DEBUG) System.out.println("runGame called. Thread alive? " + (gameThread != null && gameThread.isAlive()));
		if (gameThread == null || !gameThread.isAlive()) {
			if (DEBUG) System.out.println("Starting new game thread...");
			Model.getInstance(lvl);
			playing = true;
			gameThread = new Thread(getInstance());
			gameThread.start();
		} else {
			if (DEBUG) System.out.println("Resuming game...");
			resume();
		}
	}

	/**
	 * method for pausing
	 */
	public void pause() {
		synchronized (GameRunner.class) {
			pause = true;
		}
	}

	/**
	 * method for resuming the game
	 */
	public void resume() {
		synchronized (GameRunner.class) {
			pause = false;
			GameRunner.class.notifyAll();
		}
	}

	/**
	 * checks if the player has completed the level and levels up the user
	 */
	public void levelUp() {
		try {
			Model model = Model.getInstance();
			if(!model.hasBeenCompleted()) return;
			if(model.getLevel().getN() >= JImpossibleMission.getMaxLevel()) JImpossibleMission.levelUp();
			Navigator.getInstance().navigate(Options.SELECT_LEVEL);
			reset();
			model.reset();
		} catch (InstanceNotCreatedException e) {
			e.printStackTrace();
		}
	}

	/**
	 * resets the game runner
	 */
	public void reset() {
		if(DEBUG) System.out.println("Resetting the game runner");
		synchronized (GameRunner.class) {
			instance = null;
			gameThread = null;
			playing = false;
			pause = false;
			GameRunner.class.notifyAll();
		}
	}

	/**
	 * checks if the current thread is the active game thread
	 * @return true if the current thread has to keep running the game
	 */
	private boolean isActiveThread() {
		return playing && Thread.currentThread() == gameThread;
	}

	/**
	 * the game loop method
	 */
	public void gameLoop() {
		long lastTime = System.nanoTime();
		double fps = 30.0;
		double nsPerFrame = 1_000_000_000.0 / fps;
		double delta = 0;
		final int framesPerViewUpdate = 6;
		int frameCounter = 0;

		while (isActiveThread()) {
			synchronized (GameRunner.class) {
				while (pause && isActiveThread()) {
					try {
						GameRunner.class.wait();
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
			}
			if (!isActiveThread()) return;

			long now = System.nanoTime();
			delta += (now - lastTime) / nsPerFrame;
			lastTime = now;

			while (delta >= 1 && isActiveThread()) {
				try {
					Model.getInstance().update();
				} catch (InstanceNotCreatedException e) {
					e.printStackTrace();
				}

				if (frameCounter % framesPerViewUpdate == 0) {
					if(View.DEBUG) System.out.println("Updated View");
					View.update();
					JImpossibleMission.getUser().ifPresent(User::save);
				}

				if(!JImpossibleMission.resetIfLost()) levelUp();
				frameCounter++;
				delta--;
			}

			try {
				Thread.sleep(16);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

}
