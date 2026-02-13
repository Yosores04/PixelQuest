package com.main.pixelquest;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

import com.object.pixelquest.ObjectHealth;
import com.object.pixelquest.ObjectMana;
import com.entity.pixelquest.Entity;

public class UI {
	GamePanel gp;
	Graphics2D g2;
	Font testf;
	BufferedImage heart_full, heart_half, heart_blank, mana_full, mana_blank;

	
	public boolean messageOn = false;
	public int commandNum = 0;
	public int titleScreenState = 0;
	public String currentDialogue = "";
	public int slotCol = 0;
	public int slotRow = 0;
	ArrayList<String> message = new ArrayList<>();
	ArrayList<Integer> messageCounter = new ArrayList<>();
	int subState = 0;
	
	
	public UI(GamePanel gp) {
		this.gp = gp;
		
		InputStream is = getClass().getResourceAsStream("/font/marumonica.ttf");
		try {
			testf = Font.createFont(Font.TRUETYPE_FONT, is);
		} catch (FontFormatException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		// HUD Object
		Entity heart = new ObjectHealth(gp);
		heart_full = heart.image;
		heart_half = heart.image2;
		heart_blank = heart.image3;
		Entity mana = new ObjectMana(gp);
		mana_full = mana.image;
		mana_blank = mana.image2;
	}
	
	public void addMessage(String text) {
		
		message.add(text);
		messageCounter.add(0);
		
	}
	
	public void draw(Graphics2D g2) {
		this.g2 = g2;
		
		g2.setFont(testf);
		g2.setColor(Color.WHITE);
		
		// TitleState
		if(gp.gameState == gp.titleState) {
			drawTitleScreen();
		}
		
		// PlayState
		if(gp.gameState == gp.playState) {
			drawPlayerLife();
			drawMessage();
		}
		
		// PauseState
		if(gp.gameState == gp.pauseState) {
			drawPlayerLife();
			drawPauseScreen();
		}
		
		// DialougeState
		if(gp.gameState == gp.dialogueState) {
			drawPlayerLife();
			drawDialogueScreen();
		}
		// Character State
		if(gp.gameState == gp.characterState) {
			drawPlayerLife();
			drawCharacterScreen();
			drawInventory();
		}
		// Option State
		if(gp.gameState == gp.optionState) {
			drawPlayerLife();
			drawOptionScreen();
		}
		// Game over State
		if(gp.gameState == gp.gameoverState) {
			drawGameOverScreen();
		}
		
	}

	public void drawPlayerLife() {
		
		int x = gp.tileSize / 2;
		int y = gp.tileSize / 2;
		int i = 0; 
		
		// Draws Blank Health
		while(i < gp.player.maxLife / 2) {
			g2.drawImage(heart_blank, x, y, null);
			i++;
			x += gp.tileSize;
		}
		
		// Reset Values
		x = gp.tileSize / 2;
		y = gp.tileSize / 2;
		i = 0; 
		
		// Draws Current Health
		while(i < gp.player.life) {
			g2.drawImage(heart_half, x, y, null);
			i++;
			if(i < gp.player.life) {
				g2.drawImage(heart_full, x, y, null);
			}
			i++;
			x += gp.tileSize;
		}
		
		// Draws Max Mana
		x = (gp.tileSize / 2) - 5;
		y = (int)(gp.tileSize * 1.5);
		i = 0;
		
		while(i < gp.player.maxMana) {
			g2.drawImage(mana_blank, x, y, null);
			i++;
			x += 35;
		}
		
		// Draws Player Mana
		x = (gp.tileSize / 2) - 5;
		y = (int)(gp.tileSize * 1.5);
		i = 0;
		while(i < gp.player.mana) {
			g2.drawImage(mana_full, x, y, null);
			i++;
			x += 35;
		}
	}
	public void drawMessage() {
		int meesageX = gp.tileSize;
		int messageY = gp.tileSize * 4;
		g2.setFont(g2.getFont().deriveFont(Font.BOLD, 25F));
		
		for(int i = 0; i < message.size(); i++) {
			if(message.get(i) != null) {
				g2.setColor(Color.black);
				g2.drawString(message.get(i), meesageX + 2, messageY + 2);
				g2.setColor(Color.white);
				g2.drawString(message.get(i), meesageX, messageY);
				
				int counter = messageCounter.get(i) + 1;
				messageCounter.set(i, counter);
				messageY += 50;
				
				if(messageCounter.get(i) > 180) {
					message.remove(i);
					messageCounter.remove(i);
				}
			}
		}
		
		
	}
	public void drawTitleScreen() {
		
		if(titleScreenState == 0) {
			g2.setColor(Color.DARK_GRAY);
			g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
			
			g2.setFont(g2.getFont().deriveFont(Font.BOLD, 106F));
			String text = "Pixel Quest";
			int x = getXForCenteredText(text);
			int y = gp.tileSize * 3;
			
			// Shadow Color
			g2.setColor(Color.BLACK);
			g2.drawString(text, x + 5, y + 5);
			
			// Main Color
			g2.setColor(Color.WHITE);
			g2.drawString(text, x, y);
			
			// Character Image
			x = gp.screenWidth / 2 - (gp.tileSize * 2) / 2;
			y += gp.tileSize * 2;
			g2.drawImage(gp.player.down1, x, y, gp.tileSize * 2, gp.tileSize * 2, null);
			
			// Menu
			g2.setFont(g2.getFont().deriveFont(Font.BOLD, 56F));
			
			text = "New Game";
			x = getXForCenteredText(text);
			y += gp.tileSize * 4;
			g2.drawString(text, x, y);
			if(commandNum == 0) {
				g2.drawString(">", x-gp.tileSize, y);
			}
			
			text = "Load Game";
			x = getXForCenteredText(text);
			y += gp.tileSize * 2;
			g2.drawString(text, x, y);
			if(commandNum == 1) {
				g2.drawString(">", x-gp.tileSize, y);
			}
			
			text = "How to Play";
			x = getXForCenteredText(text);
			y += gp.tileSize * 2;
			g2.drawString(text, x, y);
			if(commandNum == 2) {
				g2.drawString(">", x-gp.tileSize, y);
			}
			
			text = "Quit Game";
			x = getXForCenteredText(text);
			y += gp.tileSize * 2;
			g2.drawString(text, x, y);
			if(commandNum == 3) {
				g2.drawString(">", x-gp.tileSize, y);
			}
		} 
		else if(titleScreenState == 1) {
			g2.setColor(Color.DARK_GRAY);
			g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
			
			g2.setFont(g2.getFont().deriveFont(Font.BOLD, 90F));
			String text = "How to Play";
			int x = getXForCenteredText(text);
			int y = gp.tileSize * 3;
			
			g2.setColor(Color.BLACK);
			g2.drawString(text, x + 5, y + 5);
			g2.setColor(Color.WHITE);
			g2.drawString(text, x, y);
			
			
			g2.setFont(g2.getFont().deriveFont(Font.BOLD, 30F));
			
			
			text = "Players must traverse the map and kill opponents in order to get stronger";
			x += gp.tileSize * 3;
			y += gp.tileSize * 1;
			g2.drawString(text, x-360, y);
			
			// Basic Character Controls
			text = "W - Up";
			y += gp.tileSize * 1;
			g2.drawString(text, x, y);
			
			text = "S - Down";
			y += gp.tileSize * 1;
			g2.drawString(text, x, y);
			
			text = "A - Left";
			y += gp.tileSize * 1;
			g2.drawString(text, x, y);
			
			text = "D - Right";
			y += gp.tileSize * 1;
			g2.drawString(text, x, y);
			
			text = "Q - Fireball";
			y += gp.tileSize * 1;
			g2.drawString(text, x, y);
			
			// Game Controls
			text = "P - Pause";
			y += gp.tileSize * 1;
			g2.drawString(text, x, y);
			
			text = "F1 - Player Status and Inventory";
			y += gp.tileSize * 1;
			g2.drawString(text, x, y);
			
			text = "Esc - Options";
			y += gp.tileSize * 1;
			g2.drawString(text, x, y);
			
			text = "Enter - Confirm";
			y += gp.tileSize * 1;
			g2.drawString(text, x, y);
			
			text = "Space - Attack/Read Dialogue";
			y += gp.tileSize * 1;
			g2.drawString(text, x, y);
			
			text = "Back";
			x = getXForCenteredText(text);
			y += gp.tileSize * 2;
			g2.drawString(text, x-360, y-48);
			g2.drawString(">", x-gp.tileSize-360, y-48);
		}
		
	}

	public void drawDialogueScreen() {
		// Dialogue Window
		int x = gp.tileSize * 2;
		int y = gp.tileSize * 10;
		int width = gp.screenWidth - (gp.tileSize * 4);
		int height = gp.tileSize * 5;
		drawSubWindow(x, y, width, height);
		
		x += gp.tileSize;
		y += gp.tileSize;
		g2.setFont(g2.getFont().deriveFont(Font.BOLD, 30F));
		for(String line : currentDialogue.split("\n")) {
			g2.drawString(line, x, y);
			y += 40;
		}
		
	}
	public void drawCharacterScreen() {
		// Frame
		final int frameX = gp.tileSize * 1;
		final int frameY = gp.tileSize * 2;
		final int frameWidth = gp.tileSize * 5;
		final int frameHeight = (gp.tileSize * 11) + 10;
		drawSubWindow(frameX, frameY, frameWidth, frameHeight);
		
		// Text
		g2.setColor(Color.WHITE);
		g2.setFont(g2.getFont().deriveFont(32F));
		
		int textX = frameX + 20;
		int textY = frameY + gp.tileSize;
		final int lineHeight = 40;
		
		// Names
		g2.drawString("Level", textX, textY);
		textY += lineHeight;
		g2.drawString("Life", textX, textY);
		textY += lineHeight;
		g2.drawString("Mana", textX, textY);
		textY += lineHeight;
		g2.drawString("Strength", textX, textY);
		textY += lineHeight;
		g2.drawString("Dexterity", textX, textY);
		textY += lineHeight;
		g2.drawString("Attack", textX, textY);
		textY += lineHeight;
		g2.drawString("Defense", textX, textY);
		textY += lineHeight;
		g2.drawString("Exp", textX, textY);
		textY += lineHeight;
		g2.drawString("Next Level", textX, textY);
		textY += lineHeight;
		g2.drawString("Coin", textX, textY);
		textY += lineHeight + 5;
		g2.drawString("Weapon", textX, textY);
		textY += lineHeight + 15;
		g2.drawString("Shield", textX, textY);
		textY += lineHeight;
		
		// Values
		int tailX = (frameX + frameWidth) - 30;
		// Reset textY
		textY = frameY + gp.tileSize;
		String value;
		
		value = String.valueOf(gp.player.level);
		textX = getXForAlignToRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;
		
		value = String.valueOf(gp.player.life + "/" + gp.player.maxLife);
		textX = getXForAlignToRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;
		
		value = String.valueOf(gp.player.mana + "/" + gp.player.maxMana);
		textX = getXForAlignToRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;
		
		value = String.valueOf(gp.player.strength);
		textX = getXForAlignToRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;
		
		value = String.valueOf(gp.player.dexterity);
		textX = getXForAlignToRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;
		
		value = String.valueOf(gp.player.attack);
		textX = getXForAlignToRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;
		
		value = String.valueOf(gp.player.defense);
		textX = getXForAlignToRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;
		
		value = String.valueOf(gp.player.exp);
		textX = getXForAlignToRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;
		
		value = String.valueOf(gp.player.nextLevelExp);
		textX = getXForAlignToRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;
		
		value = String.valueOf(gp.player.coin);
		textX = getXForAlignToRightText(value, tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;

		g2.drawImage(gp.player.currentWeapon.right1, tailX - gp.tileSize, textY - 22, null);
		textY += gp.tileSize;
		g2.drawImage(gp.player.currentShield.right1, tailX - gp.tileSize, textY - 22, null);
		textY += gp.tileSize;
	}
	public void drawInventory(){
		
		// Frame
		int frameX = gp.tileSize * 9;
		int frameY = gp.tileSize * 2;
		int frameWidth = gp.tileSize * 10 + 18;
		int frameHeight = gp.tileSize * 7;
		drawSubWindow(frameX, frameY, frameWidth, frameHeight);
		
		// Slot
		final int slotXstart = frameX + 20;
		final int slotYstart = frameY + 20;
		int slotX = slotXstart;
		int slotY = slotYstart;
		int slotSize = gp.tileSize + 3;
		
		// Items
		for(int i = 0; i < gp.player.inventory.size(); i++) {
			
			if(gp.player.inventory.get(i) == gp.player.currentWeapon || gp.player.inventory.get(i) == gp.player.currentShield) {
				g2.setColor(new Color(240, 190, 90));
				g2.fillRoundRect(slotX, slotY, gp.tileSize, gp.tileSize, 10, 10);
			}
			
			g2.drawImage(gp.player.inventory.get(i).right1, slotX, slotY, null);
			
			slotX += slotSize;
			
			if(i == 8 || i == 17 || i == 26 || i == 35 || i == 44 || i == 53) {
				slotX = slotXstart;
				slotY += slotSize;
			}
		}
		
		// Cursor
		int cursorX = slotXstart + (slotSize * slotCol);
		int cursorY = slotYstart + (slotSize * slotRow);
		int cursorWidth = gp.tileSize;
		int cursorHeight = gp.tileSize;
		
		// Draw Cursor
		g2.setColor(Color.white);
		g2.setStroke(new BasicStroke(3));
		g2.drawRoundRect(cursorX, cursorY, cursorWidth, cursorHeight, 10, 10);
		
		// Description window
		int dFrameX = frameX;
		int dFrameY = frameY + frameHeight;
		int dFramewWidth = frameWidth;
		int dFrameHeight = gp.tileSize * 3;
		
		
		// Draw description text
		int textX = dFrameX + 20;
		int textY = dFrameY + gp.tileSize;
		g2.setFont(g2.getFont().deriveFont(Font.BOLD, 25F));
		
		int itemIndex = getItemIndexOnSlot();
		
		if(itemIndex < gp.player.inventory.size()) {
			drawSubWindow(dFrameX, dFrameY, dFramewWidth, dFrameHeight);
			for(String line: gp.player.inventory.get(itemIndex).description.split("\n")) {
				g2.drawString(line, textX, textY);
				textY += 30;
			}
		}
		
	}
	public int getItemIndexOnSlot() {
		int itemIndex = slotCol + (slotRow*9);
		return itemIndex;
	}
	public void drawGameOverScreen() {
		
		g2.setColor(new Color(0,0,0,150));
		g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
		
		int x;
		int y;
		String text;
		g2.setFont(g2.getFont().deriveFont(Font.BOLD, 110f));	
		text = "Game Over!";
		
		// Shadow
		g2.setColor(Color.BLACK);
		x = getXForCenteredText(text);
		y = gp.tileSize * 4;
		g2.drawString(text, x, y);
		// Main
		g2.setColor(Color.RED);
		g2.drawString(text, x-4, y-4);
		
		
		// Retry
		g2.setColor(Color.WHITE);
		g2.setFont(g2.getFont().deriveFont(50f));
		text = "Retry";
		x = getXForCenteredText(text);
		y += gp.tileSize * 6;
		g2.drawString(text, x, y);
		if(commandNum == 0) {
			g2.drawString(">", x-40, y);
		}
		
		// Quit
		text = "Quit";
		x = getXForCenteredText(text);
		y += 65;
		g2.drawString(text, x, y);
		if(commandNum == 1) {
			g2.drawString(">", x-40, y);
		}
		
	}
	public void drawOptionScreen() {
		g2.setColor(Color.WHITE);
		g2.setFont(g2.getFont().deriveFont(Font.BOLD, 30f));
		
		int frameX = gp.tileSize * 6;
		int frameY = gp.tileSize * 3;
		int frameWidth = gp.tileSize * 8;
		int frameHeight = gp.tileSize * 10;
		drawSubWindow(frameX, frameY, frameWidth, frameHeight);
		
		switch(subState) {
		case 0: optionTop(frameX, frameY); break;
		case 1: optionControl(frameX, frameY);break;
		case 2: optionQuitGame(frameX, frameY); break;
		}
		
	}
	public void optionTop(int frameX, int frameY) {
		
		int textX;
		int textY;
		
		// Title
		String text = "Options";
		textX = getXForCenteredText(text);
		textY = frameY + gp.tileSize;
		g2.drawString(text, textX, textY);

		// Music
		textX = frameX + gp.tileSize;
		textY += gp.tileSize * 2;
		g2.drawString("Music", textX, textY);
		if(commandNum == 0) {
			g2.drawString(">", textX-25, textY);
		}
		// Sound effects
		textY += gp.tileSize;
		g2.drawString("Sound", textX, textY);
		if(commandNum == 1) {
			g2.drawString(">", textX-25, textY);
		}
		// Controls
		textY += gp.tileSize;
		g2.drawString("Controls", textX, textY);
		if(commandNum == 2) {
			g2.drawString(">", textX-25, textY);
			if(gp.keyH.enterPressed == true) {
				subState = 1;
				commandNum = 0;
			}
		}
		// Quit
		textY += gp.tileSize;
		g2.drawString("Quit Game", textX, textY);
		if(commandNum == 3) {
			g2.drawString(">", textX-25, textY);
			if(gp.keyH.enterPressed == true) {
				subState = 2;
				commandNum = 0;
			}
		}
		// Quit
		textY += gp.tileSize * 3;
		g2.drawString("Back", textX, textY);
		if(commandNum == 4) {
			g2.drawString(">", textX-25, textY);
			if(gp.keyH.enterPressed == true) {
				gp.gameState = gp.playState;
			}
		}
		
		// Music Volume
		textX = frameX + (int)(gp.tileSize*4.5);
		textY = frameY + gp.tileSize * 2 + 24;
		g2.setStroke(new BasicStroke(3));
		g2.drawRect(textX, textY, 120, 24);
		int volumeWidth = 24 * gp.music.volumeScale;
		g2.fillRect(textX, textY, volumeWidth, 24);
		
		// Sound Effects Volume
		textY += gp.tileSize;
		g2.drawRect(textX, textY, 120, 24);
		volumeWidth = 24 * gp.se.volumeScale;
		g2.fillRect(textX, textY, volumeWidth, 24);
		
		
		
	}
	public void optionControl(int frameX, int frameY) {
		int textX;
		int textY;
		
		// Title
		String text = "Controls";
		textX = getXForCenteredText(text);
		textY = frameY + gp.tileSize;
		g2.drawString(text, textX, textY);
		
		textX = frameX + gp.tileSize;
		textY += gp.tileSize;
		g2.drawString("Move", textX, textY);
		
		textY += gp.tileSize;
		g2.drawString("Attack", textX, textY);
		
		textY += gp.tileSize;
		g2.drawString("Cast", textX, textY);
		
		textY += gp.tileSize;
		g2.drawString("Pause", textX, textY);
		
		textY += gp.tileSize;
		g2.drawString("Character Info", textX, textY);
		
		textY += gp.tileSize;
		g2.drawString("Options", textX, textY);
		
		textY += gp.tileSize;
		g2.drawString("Confirm", textX, textY);
		
		textX = frameX + gp.tileSize * 6;
		textY = frameY + gp.tileSize * 2;
		g2.drawString("WASD", textX, textY);
		
		textY += gp.tileSize;
		g2.drawString("Space", textX, textY);
		
		textY += gp.tileSize;
		g2.drawString("Q", textX, textY);
		
		textY += gp.tileSize;
		g2.drawString("P", textX, textY);
		
		textY += gp.tileSize;
		g2.drawString("F1", textX, textY);
		
		textY += gp.tileSize;
		g2.drawString("ESC", textX, textY);
		
		textY += gp.tileSize;
		g2.drawString("Enter", textX, textY);
		
		textX = frameX + gp.tileSize;
		textY = frameY + gp.tileSize * 9;
		g2.drawString("Back", textX, textY);
		if(commandNum == 0) {
			g2.drawString(">", textX-25, textY);
			if(gp.keyH.spacePressed == true) {
				subState = 0;
				commandNum = 0;
			}
		}
	}
	public void optionQuitGame(int frameX, int frameY) {
		
		int textX = frameX + gp.tileSize;
		int textY = frameY + gp.tileSize * 3;
		
		currentDialogue = "Quit the game and \nreturn to title screen?";
		
		for(String line: currentDialogue.split("\n")) {
			g2.drawString(line, textX, textY);
			textY += 40;
		}
		
		String text = "Yes";
		textX = getXForCenteredText(text);
		textY += gp.tileSize * 3;
		g2.drawString(text, textX, textY);
		if(commandNum == 0) {
			g2.drawString(">", textX-25, textY);
			if(gp.keyH.spacePressed == true) {
				subState = 0;
				gp.gameState = gp.titleState;
			}
		}
		
		text = "No";
		textX = getXForCenteredText(text);
		textY += gp.tileSize;
		g2.drawString(text, textX, textY);
		if(commandNum == 1) {
			g2.drawString(">", textX-25, textY);
			if(gp.keyH.spacePressed == true) {
				subState = 0;
				commandNum = 0;
			}
		}
	}
	public void drawSubWindow(int x, int y, int width, int height) {
		Color c = new Color(0, 0, 0, 210);
		g2.setColor(c);
		g2.fillRoundRect(x, y, width, height, 35, 35); 
		
		c = new Color(255, 255, 255);
		g2.setColor(c);
		g2.setStroke(new BasicStroke(5));
		g2.drawRoundRect(x + 5, y + 5, width - 10, height - 10, 25, 25);
		
	}
	
	public void drawPauseScreen() {
		g2.setFont(g2.getFont().deriveFont(Font.BOLD, 106F));
		String text = "GAME IS PAUSED";
		g2.setColor(Color.RED);
		int x = getXForCenteredText(text);
		int y = gp.screenHeight / 2;
		
		g2.drawString(text, x, y);
	}
	public int getXForCenteredText(String text) {
		
		int length = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
		int x = gp.screenWidth / 2 - length / 2;
		
		return x;
	}
	public int getXForAlignToRightText(String text, int tailX) {
		
		int length = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
		int x = tailX - length;
		
		return x;
	}
}
