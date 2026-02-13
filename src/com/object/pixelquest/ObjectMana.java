package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectMana extends Entity{
	
	GamePanel gp;
	
	public ObjectMana(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		type = typeDrop;
		name = "Mana";
		value = 1;
		right1 = setup("/objects/manacrystal", gp.tileSize, gp.tileSize); 
		image = setup("/objects/manacrystal", gp.tileSize, gp.tileSize); 
		image2 = setup("/objects/manacrystalempty", gp.tileSize, gp.tileSize); 
	}
	public boolean use(Entity entity) {
		gp.playSE(3);
		gp.ui.addMessage("Mana has been healed by " + value);
		entity.mana += value;
		return true;
	}
}
