package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectGoldenSword extends Entity{

	public ObjectGoldenSword(GamePanel gp) {
		super(gp);
		
		type = typeGoldSword;
		name = "Golden Sword";
		right1 = setup("/objects/goldensword", gp.tileSize, gp.tileSize); 
		attackValue = 15;
		attackArea.width = 48;
		attackArea.height = 48;
		description = "[" + name + "]\nA sword forge from the pits of the underworld!";
	}
}
