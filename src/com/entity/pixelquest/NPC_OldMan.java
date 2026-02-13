package com.entity.pixelquest;

import java.util.Random;

import com.main.pixelquest.GamePanel;

public class NPC_OldMan extends Entity{

	public NPC_OldMan(GamePanel gp) {
		super(gp);
		
		direction = "left";
		speed = 1;
		getImage();
		setDialogue();
	}
	public void getImage() {
		
		up1 = setup("/npc/oldman5", gp.tileSize, gp.tileSize); 
		up2 = setup("/npc/oldman5", gp.tileSize, gp.tileSize); 
		down1 = setup("/npc/oldman1", gp.tileSize, gp.tileSize); 
		down2 = setup("/npc/oldman1", gp.tileSize, gp.tileSize); 
		left1 = setup("/npc/oldman3", gp.tileSize, gp.tileSize); 
		left2 = setup("/npc/oldman3", gp.tileSize, gp.tileSize); 
		right1 = setup("/npc/oldman7", gp.tileSize, gp.tileSize); 
		right2 = setup("/npc/oldman7", gp.tileSize, gp.tileSize); 
		
	}
	public void setDialogue() {
		
		dialogues[0] = "Hello, Young man! \nWelcome to the Land of the Ancients!";
		dialogues[1] = "Where dark secrets lies and powerful myths resides";
		dialogues[2] = "If you wish to go on a journey towards discovering these \nsecrets, then this old man has nothing but wishing \nyou a good luck on your journey!";
		dialogues[3] = "Go fourth and discover the secrets of the ancients!";
		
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
