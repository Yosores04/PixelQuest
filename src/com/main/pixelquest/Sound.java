package com.main.pixelquest;

import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

public class Sound {
	Clip clip;
	URL soundURL[] = new URL[30];
	FloatControl fc;
	int volumeScale = 3;
	float volume;
	
	public Sound() {
		
		soundURL[0] = getClass().getResource("/music/terraria.wav");
		soundURL[1] = getClass().getResource("/music/key.wav");
		soundURL[2] = getClass().getResource("/music/doorunlock.wav");
		soundURL[3] = getClass().getResource("/music/buff.wav");
		soundURL[4] = getClass().getResource("/music/attack.wav");
		soundURL[5] = getClass().getResource("/music/hit.wav");
		soundURL[6] = getClass().getResource("/music/gethit.wav");
		soundURL[7] = getClass().getResource("/music/death.wav");
		soundURL[8] = getClass().getResource("/music/trap.wav");
		soundURL[9] = getClass().getResource("/music/teleport.wav");
		soundURL[10] = getClass().getResource("/music/cursor.wav");
		soundURL[11] = getClass().getResource("/music/burning.wav");
		soundURL[12] = getClass().getResource("/music/gameover.wav");
	}
	
	public void setFile(int i) {
		try {
			
			AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
			clip = AudioSystem.getClip();
			clip.open(ais);
			fc = (FloatControl)clip.getControl(FloatControl.Type.MASTER_GAIN);
			checkVolume();
			
		}catch(Exception e) {
			
		}
	}
	public void play() {
		clip.start();
	}
	public void loop() {
		clip.loop(Clip.LOOP_CONTINUOUSLY);
	}
	public void stop() {
		clip.stop();
	}
	public void checkVolume() {
		
		switch(volumeScale){
			case 0: volume = -80f; break;
			case 1: volume = -20f; break;
			case 2: volume = -12f; break;
			case 3: volume = -5f; break;
			case 4: volume = 1f; break;
			case 5: volume = 6f; break;
		}
		fc.setValue(volume);
	}
}
