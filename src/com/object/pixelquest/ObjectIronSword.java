package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectIronSword extends Entity{
	
	public ObjectIronSword(GamePanel gp) {
		super(gp);
		
		type = typeSword2;
		name = "Axe";
		right1 = setup("/objects/axe", gp.tileSize, gp.tileSize); 
		attackValue = 2;		
		attackArea.width = 30;
		attackArea.height = 30;
		description = "[" + name + "]\nAn axe forge from the iron of the highlands!";
	}
}
