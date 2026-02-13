package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectKey extends Entity{
	
	GamePanel gp;
	
	public ObjectKey(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		type = typeConsumable;
		name = "Key";
		right1 = setup("/objects/key3", gp.tileSize, gp.tileSize); 
		description = "[" + name + "]\nA key to unlock the secrets of the Ancients!";
		stackable = true;
	}
	public boolean use(Entity entity) {
		gp.gameState = gp.dialogueState;
		
		int objIndex = getDetected(entity, gp.obj, "Iron Door");
		
		if(objIndex != 999) {
			gp.ui.currentDialogue = "You used the " + name + "to unlock the door";
			gp.playSE(2);
			gp.obj[gp.currentMap][objIndex] = null;
			return true;
		}
		else {
			gp.ui.currentDialogue = "Use it on a door not on other things.";
			return false;
		}
	}
}
