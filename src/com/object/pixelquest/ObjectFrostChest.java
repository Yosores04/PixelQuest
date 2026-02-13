package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectFrostChest extends Entity{


	GamePanel gp;

	public ObjectFrostChest(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		type = typeObstacle;
		name = "Frost Chest";
		image = setup("/objects/frostchest", gp.tileSize, gp.tileSize); 
		image2 = setup("/objects/frostchestopen", gp.tileSize, gp.tileSize); 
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
			sb.append("You opened the chest and found a " + loot.name + "! \nAncient spirits has started to run amok!");
			
			if(gp.player.inventory.size() == gp.player.maxInventorySize) {
				sb.append("\n.. But you cannot carry it anymore!");
			}
			else {
				sb.append("\nYou obtained " + loot.name + ", a *c-.ha.*.-[c. gem \nThe Ancient powers that scourged this \nland in the past has started to clash against one another!" );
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