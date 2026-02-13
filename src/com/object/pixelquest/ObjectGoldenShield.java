package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectGoldenShield extends Entity{
	
	public ObjectGoldenShield(GamePanel gp) {
		super(gp);
		
		type = typeShield2;
		name = "Golden Shield";
		right1 = setup("/objects/goldshield", gp.tileSize, gp.tileSize); 
		defenseValue = 10;
		description = "[" + name + "]\nA shield forge from the pits of the underworld!";
	}
}
