package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectHealthPotion extends Entity{
	
	GamePanel gp;
	
	public ObjectHealthPotion(GamePanel gp) {
		super(gp);
		
		this.gp = gp;
		
		type = typeConsumable;
		name = "Red Potion";
		value = 5;
		right1 = setup("/objects/potion_red", gp.tileSize, gp.tileSize); 
		defenseValue = 1;
		description = "[" + name + "]\nA mysterious potion that heals your life by " + value + "!\nIs it a witchcraft or a goddess' blessing?";
		stackable = true;
	}
	public boolean use(Entity entity) {
		gp.gameState = gp.dialogueState;
		gp.ui.currentDialogue = "You have consumed the " + name + "!\n" + "Your life has been recovered by " + value + ".";
		entity.life += value;
		gp.playSE(3);
	return true;
	}
}
