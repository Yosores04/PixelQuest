package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectBookVerity extends Entity {
	
	GamePanel gp;
	
	public ObjectBookVerity(GamePanel gp) {
		super(gp);
		
		this.gp = gp;
		
		type = typeConsumable;
		name = "Book of the Ancient Mage";
		value = 1;
		right1 = setup("/objects/bookofverity", gp.tileSize, gp.tileSize); 
		defenseValue = 1;
		description = "[" + name + "]\nA mysterious book that imcreases your \nmana by " + value + " permanantly!";
		stackable = true;
	}
	public boolean use(Entity entity) {
		gp.gameState = gp.dialogueState;
		gp.ui.currentDialogue = "You have consumed the " + name + "!\n" + "Your mana has increased by " + value + ".";
		entity.maxMana += value;
		gp.playSE(3);
		return true;
	}

}
