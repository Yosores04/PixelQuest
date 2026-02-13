package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectFrostDoor extends Entity{
	GamePanel gp;
	public ObjectFrostDoor(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		type = typeObstacle;
		name = "Frost Door";
		right1 = setup("/objects/frostdoor", gp.tileSize, gp.tileSize); 
		collision = true; 
	}
	public void interact() {
		gp.gameState = gp.dialogueState;
		gp.ui.currentDialogue = "Looks like the door is locked for ages.. \nIt cannot be unlocked by an ordinary key.. \nThere has to be some kind of way to unlock \nthis door..";
	}
}
