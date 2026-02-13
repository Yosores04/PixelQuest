package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectDoor extends Entity{
	GamePanel gp;
	public ObjectDoor(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		type = typeObstacle;
		name = "Iron Door";
		right1 = setup("/objects/door_iron", gp.tileSize, gp.tileSize); 
		collision = true; 
	}
	public void interact() {
		gp.gameState = gp.dialogueState;
		gp.ui.currentDialogue = "You need a key to unlock the door!";
	}
}
