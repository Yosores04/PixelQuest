package com.object.pixelquest;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;

public class ObjectBronzeCoin extends Entity{

	GamePanel gp;
	
	public ObjectBronzeCoin(GamePanel gp) {
		super(gp);
		this.gp = gp;
		type = typeDrop;
		name = "Bronze Coin";
		value = 1;
		right1 = setup("/objects/bronzecoin", gp.tileSize, gp.tileSize);
	}
	public boolean use(Entity entity) {
		gp.playSE(1);
		gp.ui.addMessage("Coin + " + value);
		gp.player.coin += value;
		return true;
	}
}
