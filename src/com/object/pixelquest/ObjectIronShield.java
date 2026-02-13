package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectIronShield extends Entity{
	
	public ObjectIronShield(GamePanel gp) {
		super(gp);
		
		type = typeShield2;
		name = "Iron Shield";
		right1 = setup("/objects/ironshield", gp.tileSize, gp.tileSize); 
		defenseValue = 2;
		description = "[" + name + "]\nA shield forge from the iron of the highlands!";
	}
}
