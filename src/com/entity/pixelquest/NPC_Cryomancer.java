package com.entity.pixelquest;

import java.util.Random;

import com.main.pixelquest.GamePanel;

public class NPC_Cryomancer extends Entity{
	
	public NPC_Cryomancer(GamePanel gp) {
		super(gp);
		
		direction = "left";
		speed = 1;
		getImage();
		setDialogue();
	}
	public void getImage() {
		
		up1 = setup("/npc/cryomancerup", gp.tileSize, gp.tileSize); 
		up2 = setup("/npc/cryomancerup", gp.tileSize, gp.tileSize); 
		down1 = setup("/npc/cryomancerdown", gp.tileSize, gp.tileSize); 
		down2 = setup("/npc/cryomancerdown", gp.tileSize, gp.tileSize); 
		left1 = setup("/npc/cryomancerleft", gp.tileSize, gp.tileSize); 
		left2 = setup("/npc/cryomancerleft", gp.tileSize, gp.tileSize); 
		right1 = setup("/npc/cryomancerright", gp.tileSize, gp.tileSize); 
		right2 = setup("/npc/cryomancerright", gp.tileSize, gp.tileSize); 
		
	}
	public void setDialogue() {
		
		dialogues[0] = "So, you have arrived! My name is Grinberryall and `\nmy twin brother, the pyromancer told me about you";
		dialogues[1] = "What is this place? This is where the \nAncient of the Frost resides.";
		dialogues[2] = "In here you will find the book of the Ancient of the frost. \nBut in order to do that, you must defeat the frost guardians \n"
				+ "that resides inside the maze.";
		dialogues[3] = "Frost guardians are extremly powerful monsters, \nBut I believe that you can defeat them. \n"
				+ "Go fourth and goodluck unlocking the secrets in the book \nof the Frost Ancient!";
	}
	public void setAction() {
	
	actionLockCounter++; 
	
	if(actionLockCounter == 120) {
		Random random = new Random();
		int i = random.nextInt(100) + 1; // pick up a random number
		
		if(i <= 25) {
			direction = "down";
		}
		if(i > 25 && i <= 50) {
			direction = "right";
		}
		if(i > 50 && i <= 75) {
			direction = "left";
		}
		if(i > 75 && i <= 100) {
			direction = "up";
		}	
		
		actionLockCounter = 0;
		}
	}
	public void speak() {
		super.speak();
	}
	
}
