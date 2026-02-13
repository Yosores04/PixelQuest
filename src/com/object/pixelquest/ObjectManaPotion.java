package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectManaPotion extends Entity{
	GamePanel gp;
	
	public ObjectManaPotion(GamePanel gp) {
		super(gp);
		
		this.gp = gp;
		
		type = typeConsumable;
		name = "Blue Potion";
		value = 2;
		right1 = setup("/objects/potion_blue", gp.tileSize, gp.tileSize); 
		defenseValue = 1;
		description = "[" + name + "]\nA mysterious potion that heals your mana by " + value + "!\nIs it a witchcraft or a goddess' blessing?";
		stackable = true;
	}
	public boolean use(Entity entity) {
		gp.gameState = gp.dialogueState;
		gp.ui.currentDialogue = "You have consumed the " + name + "!\n" + "Your mana has been restored by " + value + ".";
		entity.mana += value;
		gp.playSE(3);
		return true;
	}
}
