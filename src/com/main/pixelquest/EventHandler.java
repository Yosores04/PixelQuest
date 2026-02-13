package com.main.pixelquest;

public class EventHandler {

	GamePanel gp;
	EventRect eventRect [][][];
	int previousEventX, previousEventY;
	boolean canTouchEvent;
	
	public EventHandler(GamePanel gp) {
		this.gp = gp;
		
		eventRect = new EventRect [gp.maxMap][gp.maxWorldCol][gp.maxWorldRow];
		int map = 0;
		int col = 0;
		int row = 0;
		while(map < gp.maxMap && col < gp.maxWorldCol && row < gp.maxWorldRow) {
			
			eventRect[map][col][row] = new EventRect();
			eventRect[map][col][row].x = 13;
			eventRect[map][col][row].y = 24;
			eventRect[map][col][row].width = 48;
			eventRect[map][col][row].height = 48;
			eventRect[map][col][row].eventDefaultX = eventRect[map][col][row] .x;
			eventRect[map][col][row].eventDefaultY = eventRect[map][col][row] .y;
			col++;
			if(col == gp.maxWorldCol) {
				col = 0;
				row++;
				if(row == gp.maxWorldRow) {
					row = 0;
					map++;
				}
			}
		}
		
		
	}
	public void checkEvent() {
		int xDistance = Math.abs(gp.player.worldX - previousEventX);
		int yDistance = Math.abs(gp.player.worldY - previousEventY);
		int distance = Math.max(xDistance, yDistance);
		if(distance > gp.tileSize) {
			canTouchEvent = true;
		}
		
		if(canTouchEvent == true) {
			if(hit(0, 20, 8, "down") == true) {damagePit(gp.dialogueState);}
			else if(hit(0, 22, 8, "left") == true) {damagePit(gp.dialogueState);}
			else if(hit(0, 33, 2, "up") == true) {teleport(gp.dialogueState);}
			else if(hit(0, 40, 5, "up") == true) {healingPool(gp.dialogueState);}
			else if(hit(0, 48, 9, "right") == true) {mapTeleport(1, 0, 26);}
			else if(hit(1, 0, 26, "left") == true) {mapTeleport(0, 48, 9);}
			else if(hit(1, 48, 26, "right") == true) {mapTeleport(2, 0, 24);}
			else if(hit(2, 1, 24, "left") == true) {mapTeleport(1, 48, 26);}
		}
		
	}
	public boolean hit(int map, int col, int row, String reqDirection) {
		boolean hit = false;
		
		if(map == gp.currentMap) {
			gp.player.solidArea.x = gp.player.worldX + gp.player.solidArea.x;
			gp.player.solidArea.y = gp.player.worldY + gp.player.solidArea.y;
			eventRect[map][col][row].x = col * gp.tileSize + eventRect[map][col][row].x;
			eventRect[map][col][row].y = row * gp.tileSize + eventRect[map][col][row].y;
			
			if(gp.player.solidArea.intersects(eventRect[map][col][row])) {
				if(gp.player.direction.contentEquals(reqDirection) || reqDirection.contentEquals("any")) {
					hit = true;
				}
			}
			gp.player.solidArea.x = gp.player.solidAreaDefaultX;
			gp.player.solidArea.y = gp.player.solidAreaDefaultY;
			eventRect[map][col][row].x = eventRect[map][col][row].eventDefaultX;
			eventRect[map][col][row].y = eventRect[map][col][row].eventDefaultY;
			
		}

		return hit;
	}
	public void damagePit(int gameState) {
		
		gp.gameState = gameState;
		gp.playSE(8);
		gp.ui.currentDialogue = "Someone just wished for your death";
		gp.player.life -= 2;
	}
	public void healingPool(int gameState) {
		if(gp.keyH.enterPressed == true) {
			gp.gameState = gameState;
			gp.playSE(3);
			gp.ui.currentDialogue = "The pool of water has healed you!\n" + "(The progress has been saved)";
			gp.player.life = gp.player.maxLife;
			gp.player.mana = gp.player.maxMana;
			gp.saveLoad.save();
		}
	}
	public void teleport(int gameState) {
		gp.gameState = gameState;
		gp.playSE(9);
		gp.ui.currentDialogue = "Whattt? Teleportation? Impossible!! :000";
		gp.player.worldX = gp.tileSize * 23;
		gp.player.worldY = gp.tileSize * 48;
	}
	public void mapTeleport(int map, int col, int row) {
		gp.currentMap = map;
		gp.player.worldX = gp.tileSize * col;
		gp.player.worldY = gp.tileSize * row;
		previousEventX = gp.player.worldX;
		previousEventY = gp.player.worldY;
		canTouchEvent = false;
		gp.playSE(9);
	}
}
