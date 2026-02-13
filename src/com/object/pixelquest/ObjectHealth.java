package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectHealth extends Entity{
	GamePanel gp;
	public ObjectHealth(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		type = typeDrop;
		name = "Health";
		value = 2;
		right1 = setup("/objects/heart_full", gp.tileSize, gp.tileSize); 
		image = setup("/objects/heart_full", gp.tileSize, gp.tileSize); 
		image2 = setup("/objects/heart_half", gp.tileSize, gp.tileSize); 
		image3 = setup("/objects/heart_blank", gp.tileSize, gp.tileSize); 
	}
	public boolean use(Entity entity) {
		gp.playSE(3);
		gp.ui.addMessage("Life has been healed by " + value);
		entity.life += value;
		return true;
	}
}
