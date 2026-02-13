package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectShieldWood extends Entity{

	public ObjectShieldWood(GamePanel gp) {
		super(gp);
		
		type = typeShield;
		name = "Wooden Shield";
		right1 = setup("/objects/shield", gp.tileSize, gp.tileSize); 
		defenseValue = 1;
		description = "[" + name + "]\nA normal shield an adventurer would need";
		stackable = false;
	}
}
