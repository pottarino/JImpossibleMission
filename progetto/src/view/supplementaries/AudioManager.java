package view.supplementaries;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.UnsupportedAudioFileException;

import view.View;

/**
 * audio manager class, imported from the material and modified a little
 */
public class AudioManager {

	/**
	 * the instance (multi thread safe)
	 */
	private static volatile AudioManager instance;

	/**
	 * clips that are being played
	 */
	private final Map<Path, Clip> playings;

	/**
	 * the sounds already read from the disk
	 */
	private final Map<Path, Sound> sounds = new ConcurrentHashMap<>();

	/**
	 * music tracks that are being played in loop
	 */
	private final Map<Path, MusicTrack> musics;

	/**
	 * private builder
	 */
	private AudioManager() {
		playings = new ConcurrentHashMap<>();
		musics = new ConcurrentHashMap<>();
	}

	/**
	 * gets the instance of the audio manager
	 * @return the audio manager instance
	 */
	public static AudioManager getInstance() {
		if (instance == null) {
			synchronized (AudioManager.class) {
				if (instance == null) {
					instance = new AudioManager();
				}
			}
		}
		return instance;
	}

	/**
	 * plays an audio from a path over and over, until it is stopped
	 * @param path the path of the audio
	 */
	public void loop(Path path) {
		if (!Files.exists(path)) {
			System.err.println("Audio file does not exist at path: " + path);
			return;
		}
		MusicTrack track = new MusicTrack(path);
		MusicTrack old = musics.put(path, track);
		if (old != null) old.stopTrack();
		track.start();
	}

	/**
	 * plays a sound from the path
	 * @param path the path of the sound
	 */
	public void playFromPath(Path path) {
		if (!Files.exists(path)) {
			System.err.println("Audio file does not exist at path: " + path);
			return;
		}
		if(View.DEBUG) System.out.println("Starting playing sound: " + path);

		new Thread(() -> {
			try {
				Sound sound = load(path);
				Clip clip = AudioSystem.getClip();
				clip.addLineListener(event -> {
					if (event.getType() == LineEvent.Type.STOP) {
						clip.close();
						playings.remove(path, clip);
					}
				});
				synchronized (clip) {
					clip.open(sound.format(), sound.data(), 0, sound.data().length);
					clip.start();
				}
				playings.put(path, clip);
				if(View.DEBUG) System.out.println("Ready!: " + path);
			} catch (IOException | UnsupportedAudioFileException | LineUnavailableException e) {
				e.printStackTrace();
			}
		}).start();
	}

	/**
	 * stops a sound path from being played
	 * @param path the path of the sound
	 */
	public void stop(Path path) {
		MusicTrack track = musics.remove(path);
		if (track != null) track.stopTrack();
		Clip clip = playings.get(path);
		if (clip != null) {
			synchronized (clip) {
				clip.stop();
			}
		}
	}

	/**
	 * private helper that returns a sound, reading it from the disk only the first time
	 * @param path the path of the sound
	 * @return the sound
	 * @throws IOException if the file can't be read
	 * @throws UnsupportedAudioFileException if the file is not a supported audio file
	 */
	private Sound load(Path path) throws IOException, UnsupportedAudioFileException {
		Sound cached = sounds.get(path);
		if (cached != null) return cached;
		try (AudioInputStream in = AudioSystem.getAudioInputStream(new BufferedInputStream(Files.newInputStream(path)))) {
			Sound sound = new Sound(in.getFormat(), in.readAllBytes());
			sounds.put(path, sound);
			return sound;
		}
	}

	/**
	 * a sound already decoded
	 * @param format the format of the audio data
	 * @param data the audio data
	 */
	private record Sound(AudioFormat format, byte[] data) {}

	/**
	 * A music track played in loop on its own thread.
	 * The audio is written on a line with a large buffer, so the music does not stutter when the game is busy
	 */
	private static class MusicTrack extends Thread {

		/**
		 * seconds of audio kept in the buffer of the line
		 */
		private static final double BUFFER_SECONDS = 1.0;

		/**
		 * the path of the track
		 */
		private final Path path;

		/**
		 * if the track is still playing
		 */
		private volatile boolean playing = true;

		/**
		 * constructor method
		 * @param path the path of the track
		 */
		private MusicTrack(Path path) {
			super("music " + path.getFileName());
			this.path = path;
			setDaemon(true);
			setPriority(Thread.MAX_PRIORITY);
		}

		/**
		 * stops the track
		 */
		private void stopTrack() {
			playing = false;
		}

		/**
		 * plays the track until it is stopped
		 */
		@Override
		public void run() {
			try (AudioInputStream in = AudioSystem.getAudioInputStream(new BufferedInputStream(Files.newInputStream(path)))) {
				AudioFormat format = in.getFormat();
				byte[] data = in.readAllBytes();
				int frame = format.getFrameSize();
				int bufferSize = (int) (format.getFrameRate() * BUFFER_SECONDS) * frame;
				try (SourceDataLine line = AudioSystem.getSourceDataLine(format)) {
					line.open(format, bufferSize);
					line.start();
					int chunk = Math.max(frame, bufferSize / 4 / frame * frame);
					int position = 0;
					while (playing && data.length > 0) {
						int length = Math.min(chunk, data.length - position);
						line.write(data, position, length);
						position = (position + length) % data.length;
					}
					line.stop();
					line.flush();
				}
			} catch (IOException | UnsupportedAudioFileException | LineUnavailableException e) {
				e.printStackTrace();
			}
		}
	}
}
