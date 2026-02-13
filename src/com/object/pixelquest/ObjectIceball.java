package com.object.pixelquest;

import com.entity.pixelquest.Projectile;
import com.main.pixelquest.GamePanel;

public class ObjectIceball extends Projectile{
	GamePanel gp;
	public ObjectIceball(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		name = "Icicle";
		speed = 5;
		maxLife = 30;
		life = maxLife;
		attack = 52;
		useCost = 1;
		alive = false;
		getImage();
	}
	public void getImage() {
		up1 = setup("/projectile/iceup", gp.tileSize, gp.tileSize); 
		up2 = setup("/projectile/iceup", gp.tileSize, gp.tileSize); 
		down1 = setup("/projectile/icedown", gp.tileSize, gp.tileSize); 
		down2 = setup("/projectile/icedown", gp.tileSize, gp.tileSize); 
		left1 = setup("/projectile/iceleft", gp.tileSize, gp.tileSize); 
		left2 = setup("/projectile/iceleft", gp.tileSize, gp.tileSize); 
		right1 = setup("/projectile/iceright", gp.tileSize, gp.tileSize); 
		right2 = setup("/projectile/iceright", gp.tileSize, gp.tileSize); 
	}
}
