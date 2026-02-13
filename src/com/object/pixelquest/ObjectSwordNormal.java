package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectSwordNormal extends Entity{

	public ObjectSwordNormal(GamePanel gp) {
		super(gp);
		
		type = typeSword;
		name = "Default Sword";
		right1 = setup("/objects/sword", gp.tileSize, gp.tileSize); 
		attackValue = 1;
		attackArea.width = 36;
		attackArea.height = 36;
		description = "[" + name + "]\nA normal sword an adventurer would own";
		stackable = false;
	}
}
