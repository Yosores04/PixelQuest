package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectFrostCrystal extends Entity{

	GamePanel gp;
	
	public ObjectFrostCrystal(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		type = typeConsumable;
		name = "...";
		right1 = setup("/objects/frostcrystal", gp.tileSize, gp.tileSize); 
		description = "[" + name + "]\nAn ancient crystal no one knows what it is used for..";
		stackable = true;
	}
	public boolean use(Entity entity) {
		gp.gameState = gp.dialogueState;
		
		int objIndex = getDetected(entity, gp.obj, "Frost Door");
		
		if(objIndex != 999) {
			gp.ui.currentDialogue = "You used the " + name + "to unlock the door";
			gp.playSE(2);
			gp.obj[gp.currentMap][objIndex] = null;
			return true;
		}
		else {
			gp.ui.currentDialogue = "It is meant to keep a great secret.. \nPerhaps a key to something far greater..";
			return false;
		}
	}
}

