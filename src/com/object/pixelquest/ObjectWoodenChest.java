package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectWoodenChest extends Entity {

	GamePanel gp;
	Entity loot;
	boolean open = false;
	
	public ObjectWoodenChest(GamePanel gp) {
		super(gp);
		this.gp = gp;

		
		type = typeObstacle;
		name = "Wooden Chest";
		image = setup("/objects/chest", gp.tileSize, gp.tileSize); 
		image2 = setup("/objects/chest_opened", gp.tileSize, gp.tileSize); 
		right1 = image;
		collision = true;
		
		solidArea.x = 4;
		solidArea.y = 16;
		solidArea.width = 40;
		solidArea.height = 32;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
	}
	public void setLoot(Entity loot) {
		this.loot = loot;
	}
	public void interact() {
		gp.gameState = gp.dialogueState;
		
		if(open == false) {
			gp.playSE(2);
			
			StringBuilder sb = new StringBuilder();
			sb.append("You opened the chest and found a " + loot.name + "!");
			
			if(gp.player.inventory.size() == gp.player.maxInventorySize) {
				sb.append("\n.. But you cannot carry it anymore!");
			}
			else {
				sb.append("\nYou obtained " + loot.name + " be greateful!" );
				gp.player.inventory.add(loot);
				right1 = image2;
				open = true;
			}
			gp.ui.currentDialogue = sb.toString();
		}
		else {
			gp.ui.currentDialogue = "Chest is empty";
		}
	}
}
