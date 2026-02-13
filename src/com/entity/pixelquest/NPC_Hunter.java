package com.entity.pixelquest;

import java.util.Random;

import com.main.pixelquest.GamePanel;

public class NPC_Hunter extends Entity{
	public NPC_Hunter(GamePanel gp) {
		super(gp);
		
		direction = "right";
		speed = 1;
		getImage();
		setDialogue();
	}
	public void getImage() {
		
		up1 = setup("/npc/hunterup", gp.tileSize, gp.tileSize); 
		up2 = setup("/npc/hunterup1", gp.tileSize, gp.tileSize); 
		down1 = setup("/npc/hunterdown", gp.tileSize, gp.tileSize); 
		down2 = setup("/npc/hunterdown1", gp.tileSize, gp.tileSize); 
		left1 = setup("/npc/hunterleft", gp.tileSize, gp.tileSize); 
		left2 = setup("/npc/hunterleft1", gp.tileSize, gp.tileSize); 
		right1 = setup("/npc/hunterright", gp.tileSize, gp.tileSize); 
		right2 = setup("/npc/hunterright1", gp.tileSize, gp.tileSize); 
		
	}
public void setDialogue() {
		
		dialogues[0] = "Hello, lad!";
		dialogues[1] = "You see this forest to your left? This forest is the maze \nof the Ancient Demon Lord that resides within this very \nland.";
		dialogues[2] = "They say a hoarde of treasure awaits inside the maze \nbut everyone who attempted to go in never got out \nof the forest.";
		dialogues[3] = "Tales of the ballads said that whoever enters the maze \nalso enters the limbo which the Ancient Demon Lord awaits \nto eat their souls.";
		
	}
	public void setAction() {
		
		actionLockCounter++; 
		
		if(actionLockCounter == 120) {
			Random random = new Random();
			int i = random.nextInt(100) + 1; // pick up a random number
			
			if(i <= 25) {
				direction = "left";
			}
			if(i > 25 && i <= 50) {
				direction = "down";
			}
			if(i > 50 && i <= 75) {
				direction = "up";
			}
			if(i > 75 && i <= 100) {
				direction = "right";
			}	
			
			actionLockCounter = 0;
		}
		
		
		
	}
	public void speak() {
		super.speak();
	}
}
