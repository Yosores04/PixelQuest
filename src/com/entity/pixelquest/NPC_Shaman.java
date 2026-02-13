package com.entity.pixelquest;

import java.util.Random;

import com.main.pixelquest.GamePanel;

public class NPC_Shaman extends Entity{
	
	public NPC_Shaman(GamePanel gp) {
		super(gp);
		
		direction = "left";
		speed = 1;
		getImage();
		setDialogue();
	}
	public void getImage() {
		
		up1 = setup("/npc/shamanup", gp.tileSize, gp.tileSize); 
		up2 = setup("/npc/shamanup1", gp.tileSize, gp.tileSize); 
		down1 = setup("/npc/shamandown", gp.tileSize, gp.tileSize); 
		down2 = setup("/npc/shamandown1", gp.tileSize, gp.tileSize); 
		left1 = setup("/npc/shamanleft", gp.tileSize, gp.tileSize); 
		left2 = setup("/npc/shamanleft1", gp.tileSize, gp.tileSize); 
		right1 = setup("/npc/shamanright", gp.tileSize, gp.tileSize); 
		right2 = setup("/npc/shamanright1", gp.tileSize, gp.tileSize); 
		
	}
	public void setDialogue() {
		
		dialogues[0] = "Hello, Young man! \nI am Deus the Shaman!";
		dialogues[1] = "In these parts you can discover, the healing pool,\nthe mysterious dungeon, and the empty shrine";
		dialogues[2] = "I should warn you that the mysterious dungeon is full \nof traps, and weird stuff \nsome even says that they got teleported randomly!";
		dialogues[3] = "Im not telling you not to go there, but its up to you..";
		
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
