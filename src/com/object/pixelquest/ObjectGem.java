package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectGem extends Entity{
	GamePanel gp;
	
	public ObjectGem(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		name = "Gem of ???";
		right1 = setup("/objects/gem", gp.tileSize, gp.tileSize); 
		description = "[" + name + "]\nIt's emiting great chaotic power!";
	}
}
