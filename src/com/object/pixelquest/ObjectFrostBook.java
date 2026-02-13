package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectFrostBook extends Entity{

	GamePanel gp;
	
	public ObjectFrostBook(GamePanel gp) {
		super(gp);
		
		this.gp = gp;
		
		name = "Book of the Frost Ancient [Vol.1]";
		right1 = setup("/objects/bookofverity", gp.tileSize, gp.tileSize); 
		description = "[" + name + "]\nA book that hold the secrets of the \npast that the Frost Ancient left behind.";

	}
}
