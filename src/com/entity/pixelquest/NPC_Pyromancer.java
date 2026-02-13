package com.entity.pixelquest;

import java.util.Random;

import com.main.pixelquest.GamePanel;

public class NPC_Pyromancer extends Entity{
	
	public NPC_Pyromancer(GamePanel gp) {
		super(gp);
		
		direction = "left";
		speed = 1;
		getImage();
		setDialogue();
	}
	public void getImage() {
		
		up1 = setup("/npc/pyroXevBack", gp.tileSize, gp.tileSize); 
		up2 = setup("/npc/pyroXevBack", gp.tileSize, gp.tileSize); 
		down1 = setup("/npc/pyroXevFront", gp.tileSize, gp.tileSize); 
		down2 = setup("/npc/pyroXevFront", gp.tileSize, gp.tileSize); 
		left1 = setup("/npc/pyroXevLeft", gp.tileSize, gp.tileSize); 
		left2 = setup("/npc/pyroXevLeft", gp.tileSize, gp.tileSize); 
		right1 = setup("/npc/pyroXevRight", gp.tileSize, gp.tileSize); 
		right2 = setup("/npc/pyroXevRight", gp.tileSize, gp.tileSize); 
		
	}
	public void setDialogue() {
		
		dialogues[0] = "Who are you?";
		dialogues[1] = "I see, you're an adventurer..\nWhat are you doing in the underworld?";
		dialogues[2] = "I have so many questions as to why you are \nhere. But first, I am Novachrono and I am a pyromancer \n"
				+ "I train here in this harsh environment to improve \nmy pyrokinesis";
		dialogues[3] = "This land is not for a normal adventurer to traverse through \nunless you are after for something great. \n"
				+ "Rumors are true that the legendary golden sword \nand shield resides here.";
		dialogues[4] = "But as for you, who's not a pyromancer, navigating \nthis land can be dangerous. \nSpawns of the Ancient of the Underworld "
				+ "is rampant \nhere, if you can defeat them then the treasure will be \non your grasps";
		dialogues[5] = "If you think you are strong enough then best of luck!";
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
