package model;

/**
 * Utility class. I need it to update various entities / components based off time
 * @author Francesco Signori
 */
public class Timer {

	/**
	 * private intern field which saves the time when the Timer is created or reset
	 */
    private long starting;

    /**
     * Constructor, returns an instance of Timer
     */
    public Timer() {
        starting = System.nanoTime();
    }

    /**
     * The main method that gets the elapsed time
     * @return the elapsed time in seconds
     */
    public int getTime() {
        return (int) ((System.nanoTime() - starting) / 1_000_000_000L); //get elapsed seconds
    }

    /**
     * resets the timer to 0
     */
    public void reset() {
        starting = System.nanoTime();
    }

}
