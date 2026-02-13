package com.main.pixelquest;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import javax.swing.JPanel;

import com.data.pixelquest.SaveLoad;
import com.entity.pixelquest.Entity;
import com.entity.pixelquest.Player;
import com.tile.pixelquest.TileManager;

public class GamePanel extends JPanel implements Runnable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	// Screen Settings
	final int origTileSize = 16; // 16x16 tile size
	final int scale = 3; // scale
	
	public final int tileSize = origTileSize * scale; // Multiplies the 16x16 pixel into 48x48 so it will be bigger for modern screens
	public final int maxScreenCol = 20; // Screen size
	public final int maxScreenRow = 16; // Screen size
	public final int screenWidth = tileSize * maxScreenCol; //960px
	public final int screenHeight = tileSize * maxScreenRow; // 768px
	
	// World Settings
	public final int maxWorldCol = 50; // Max world map size (50x50)
	public final int maxWorldRow = 50; // Max world map size (50x50)
	public final int worldWidth = tileSize * maxWorldCol; // World map multiplier
	public final int worldHeight = tileSize * maxWorldRow; // World map multiplier
	public final int maxMap = 10;
	public int currentMap = 0;

	
	// Frames per second
	public int FPS = 60;
	
	// System
	public TileManager tileM = new TileManager(this); // Instantiate the Tile Manager class
	public KeyHandler keyH = new KeyHandler(this); // Instantiate the Key Handler class
	public Sound music = new Sound(); // Instantiate the background music Sound class
	public Sound se = new Sound(); // Instantiate the sound effects in the Sound class
	public CollisionChecker cChecker = new CollisionChecker(this); // Instantiate the Collision Checker class
	public AssetSetter aSetter = new AssetSetter(this); // Instantiate the Asset Setter class
	public UI ui = new UI(this); // Instantiate the User Interface Setter class
	public EventHandler eHandler = new EventHandler(this); // Instantiate the Event Handler class
	Thread gameThread; // Instantiate the Thread class
	SaveLoad saveLoad = new SaveLoad(this); // Instantiate the Save and Load class
	
	// Entity and Objects
	public Player player = new Player(this, keyH); // Instantiate the Player class
	public Entity obj[][] = new Entity[maxMap][30]; // Create an array and instantiate the Object
	public Entity npc[][] = new Entity[maxMap][10]; // Create an array and instantiate the NPC
	public Entity mob[][] = new Entity[maxMap][50]; // Create an array and instantiate the Monster
	public ArrayList<Entity> entityList = new ArrayList<>(); // Putting all objects and entity into this list
	public ArrayList<Entity> projectileList = new ArrayList<>(); // Putting projectiles into this list
	
	
	// Game State
	public int gameState; // General State
	public final int titleState = 0; // Title Screen
	public final int playState = 1; // Game Screen
	public final int pauseState = 2; // Pause Screen
	public final int dialogueState = 3; // Dialogue/Notification Screen
	public final int characterState = 4; // Player Information screen
	public final int optionState = 5; // Option Screen
	public final int gameoverState = 6; // Game over Screen
	
	
	public GamePanel() {
		this.setPreferredSize(new Dimension(screenWidth, screenHeight));
		this.setBackground(Color.BLACK);
		this.setDoubleBuffered(true);
		this.addKeyListener(keyH);
		this.setFocusable(true);
	}
	
	public void setUpGame() {
		aSetter.setObject();
		aSetter.setNPC();
		aSetter.setMonster();
		gameState = titleState;
		
	}
	public void retry() {
		player.setDefaultPositions();
		player.restore();
		aSetter.setNPC();
		aSetter.setMonster();
	}
	public void restart() {
		player.setDefaultValues();
		player.setItems();
		aSetter.setObject();
		aSetter.setNPC();
		aSetter.setMonster();
	}
	public void startGameThread() {
		
		gameThread = new Thread(this);
		gameThread.start();
		
	}
	@Override
	public void run() {
		
		double drawInterval = 1000000000/FPS;
		double nextDrawTime = System.nanoTime() + drawInterval;
		
		while(gameThread != null) {
			
			
			// Update information such as character position
			update();
			
			// Draws the screen with updated information
			repaint();

			
			//Setting FPS using sleep method
			try {				
				double remainingTime = nextDrawTime - System.nanoTime();
				remainingTime = remainingTime/1000000;
				
				if(remainingTime < 0) {
					remainingTime = 0;
				}
				
				Thread.sleep((long) remainingTime);	
				
				nextDrawTime += drawInterval;
			} 
			catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		
	}
	
	public void update() {
		
		if(gameState == playState) {
			player.update(); // Updates the player position
			
			// Updates the NPC position
			for(int i = 0; i < npc[1].length; i++) {
				if(npc[currentMap][i] != null) {
					npc[currentMap][i].update();
				}	
			}
			
			// Updates the Monster position
			for(int i = 0; i < mob[1].length; i++) {
				if(mob[currentMap][i] != null) {
					if(mob[currentMap][i].alive == true && mob[currentMap][i].die == false) {
						mob[currentMap][i].update();
					}
					if(mob[currentMap][i].alive == false) {
						playSE(7);
						mob[currentMap][i].checkDrop();
						mob[currentMap][i] = null;
					}
				}
			}
			
			// Updates the Projectile position
			for(int i = 0; i < projectileList.size(); i++) {
				if(projectileList.get(i) != null) {
					if(projectileList.get(i).alive == true) {
						projectileList.get(i).update();
					}
					if(projectileList.get(i).alive == false) {
						projectileList.remove(i);
					}
				}
			}
		}
		if(gameState == pauseState) {
			
		}
	}
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D)g;
			// TITLE SCREEN
				if(gameState == titleState) {
					ui.draw(g2);
				}
				else {
					// TILE
					tileM.draw(g2); 
					
					// Adding the entities to the list
					entityList.add(player);
					
					for(int i = 0; i < npc[1].length; i++) {
						if(npc[currentMap][i] != null) {
							entityList.add(npc[currentMap][i]);
						}
					}
					
					for(int i = 0; i < obj[1].length; i++) {
						if(obj[currentMap][i] != null) {
							entityList.add(obj[currentMap][i]);
						}
					}
					
					for(int i = 0; i < mob[1].length; i++) {
						if(mob[currentMap][i] != null) {
							entityList.add(mob[currentMap][i]);
						}
					}
					
					for(int i = 0; i < projectileList.size(); i++) {
						if(projectileList.get(i) != null) {
							entityList.add(projectileList.get(i));
						}
					}
					
					// Sorting
					Collections.sort(entityList, new Comparator<Entity>() {

						@Override
						public int compare(Entity e1, Entity e2) {
							
							int result = Integer.compare(e1.worldY, e2.worldY);
							return result;
						}
						
					});
					
					// Draw entities
					for(int i = 0; i < entityList.size(); i++) {
						entityList.get(i).draw(g2);
					}
					//Empty out entity list
					entityList.clear();
					
					// UI
					ui.draw(g2);
				}
				g2.dispose();
	}
	
	public void playMusic(int i) {
		 music.setFile(i);
		 music.play();
		 music.loop();
	}
	public void stopMusic() {
		music.stop();
	}
	public void playSE(int i) {
		
		se.setFile(i);
		se.play();
		
		
	}
}
