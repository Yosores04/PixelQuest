package com.monster.pixelquest;

import java.util.Random;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;
import com.object.pixelquest.ObjectFrostCrystal;
import com.object.pixelquest.ObjectIceball;

public class MonsterFrostGuardian extends Entity {
	GamePanel gp;
	public MonsterFrostGuardian(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		type = typeMob;
		name = "Frost Guardian";
		speed = 2;
		maxLife = 300;
		life = maxLife;
		attack = 65;
		defense = 50;
		exp = 20;
		projectile = new ObjectIceball(gp);
		
		
		solidArea.x = 3;
		solidArea.y = 18;
		solidArea.width = 42;
		solidArea.height = 30;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
		
		getImage();
	}
	public void getImage() {
		up1 = setup("/monster/frostup", gp.tileSize, gp.tileSize); 
		up2 = setup("/monster/frostup", gp.tileSize, gp.tileSize); 
		down1 = setup("/monster/frostdown", gp.tileSize, gp.tileSize); 
		down2 = setup("/monster/frostdown", gp.tileSize, gp.tileSize); 
		left1 = setup("/monster/frostleft", gp.tileSize, gp.tileSize); 
		left2 = setup("/monster/frostleft", gp.tileSize, gp.tileSize); 
		right1 = setup("/monster/frostright", gp.tileSize, gp.tileSize); 
		right2 = setup("/monster/frostright", gp.tileSize, gp.tileSize); 
	}
	public void setAction() {
		
		actionLockCounter++; 
		
		if(actionLockCounter == 90) {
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
	}
	public void checkDrop() {
		dropItem(new ObjectFrostCrystal(gp));
	}
}