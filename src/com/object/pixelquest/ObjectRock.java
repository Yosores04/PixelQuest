package com.object.pixelquest;

import com.entity.pixelquest.Projectile;
import com.main.pixelquest.GamePanel;

public class ObjectRock extends Projectile{
	GamePanel gp;
	public ObjectRock(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		name = "Rock";
		speed = 8;
		maxLife = 30;
		life = maxLife;
		attack = 2;
		useCost = 1;
		alive = false;
		getImage();
	}
	public void getImage() {
		up1 = setup("/projectile/rock_down_1", gp.tileSize, gp.tileSize); 
		up2 = setup("/projectile/rock_down_1", gp.tileSize, gp.tileSize); 
		down1 = setup("/projectile/rock_down_1", gp.tileSize, gp.tileSize); 
		down2 = setup("/projectile/rock_down_1", gp.tileSize, gp.tileSize); 
		left1 = setup("/projectile/rock_down_1", gp.tileSize, gp.tileSize); 
		left2 = setup("/projectile/rock_down_1", gp.tileSize, gp.tileSize); 
		right1 = setup("/projectile/rock_down_1", gp.tileSize, gp.tileSize); 
		right2 = setup("/projectile/rock_down_1", gp.tileSize, gp.tileSize); 
	}
}
