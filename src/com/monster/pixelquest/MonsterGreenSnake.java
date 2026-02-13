package com.monster.pixelquest;

import java.util.Random;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;
import com.object.pixelquest.ObjectBronzeCoin;
import com.object.pixelquest.ObjectHealth;
import com.object.pixelquest.ObjectMana;
import com.object.pixelquest.ObjectRock;

public class MonsterGreenSnake extends Entity{
	GamePanel gp;
	public MonsterGreenSnake(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		type = typeMob;
		name = "Green Snake";
		speed = 1;
		maxLife = 6;
		life = maxLife;
		attack = 5;
		defense = 0;
		exp = 2;
		projectile = new ObjectRock(gp);
		
		
		solidArea.x = 3;
		solidArea.y = 18;
		solidArea.width = 42;
		solidArea.height = 30;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
		
		getImage();
	}
	public void getImage() {
		up1 = setup("/monster/snakeback2", gp.tileSize, gp.tileSize); 
		up2 = setup("/monster/snakeback2", gp.tileSize, gp.tileSize); 
		down1 = setup("/monster/snakefront2", gp.tileSize, gp.tileSize); 
		down2 = setup("/monster/snakefront2", gp.tileSize, gp.tileSize); 
		left1 = setup("/monster/snakeleft2", gp.tileSize, gp.tileSize); 
		left2 = setup("/monster/snakeleft2", gp.tileSize, gp.tileSize); 
		right1 = setup("/monster/snakeright2", gp.tileSize, gp.tileSize); 
		right2 = setup("/monster/snakeright2", gp.tileSize, gp.tileSize); 
	}
	public void setAction() {
		
		actionLockCounter++; 
		
		if(actionLockCounter == 120) {
			Random random = new Random();
			int i = random.nextInt(100) + 1; // pick up a random number
			
			if(i <= 25) {
				direction = "left";
			}
			if(i > 25 && i <= 50) {
				direction = "down";
			}
			if(i > 50 && i <= 75) {
				direction = "up";
			}
			if(i > 75 && i <= 100) {
				direction = "right";
			}	
			actionLockCounter = 0;
		}
		int i = new Random().nextInt(100)+1;
		if(i > 99 && projectile.alive == false && shotAvailCounter == 30) {
			projectile.set(worldX, worldY, direction, true, this);
			gp.projectileList.add(projectile);
			shotAvailCounter = 0;
		}
	}
	public void damageReaction() {
		actionLockCounter = 0;
		direction = gp.player.direction;
		
	}
public void checkDrop() {
		
		// Random drop selector
		int i = new Random().nextInt(100)+1;
		
		// Set the drops
		if(i < 50) {
			dropItem(new ObjectBronzeCoin(gp));
		}
		if(i > 50 && i < 75) {
			dropItem(new ObjectHealth(gp));
		}
		if(i > 75 && i < 100) {
			dropItem(new ObjectMana(gp));
		}
	}
}
