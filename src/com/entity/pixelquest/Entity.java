// Super class for the characters, objects, and mobs
package com.entity.pixelquest;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

import com.main.pixelquest.GamePanel;
import com.main.pixelquest.UtilityTool;

public class Entity {
	GamePanel gp;
	
	// General
	public BufferedImage image, image2, image3;
	public BufferedImage up1, up2, down1, down2, left1, left2, right1, right2;
	public BufferedImage attackUp1, attackUp2, attackDown1, attackDown2, attackLeft1, attackLeft2, attackRight1, attackRight2;
	public Rectangle solidArea = new Rectangle(0, 0, 48, 48);
	public Rectangle attackArea = new Rectangle(0, 0, 0, 0);
	public String direction = "right";
	public String dialogues[] = new String[20];
	public int spriteNum = 1;
	public int solidAreaDefaultX, solidAreaDefaultY;
	
	// State
	public boolean collisionOn = false;
	public boolean invincible = false;
	public boolean attacking = false;
	public boolean die = false;
	public boolean hpBarOn = false;
	public boolean collision = false;
	public boolean alive = true;
	public boolean open = false;

	// Counters
	public int hpBarCounter = 0;
	public int invincibleCounter = 0;
	public int dieCounter = 0;
	public int actionLockCounter = 0;
	public int spriteCounter = 0;
	public int dialogueIndex = 0;
	public int shotAvailCounter = 0;
	
	// Character Attribute
	public int maxLife;
	public int life;
	public int maxMana;
	public int mana;
	public int worldX, worldY;
	public int speed;
	public int level;
	public int strength;
	public int dexterity;
	public int attack;
	public int defense;
	public int exp;
	public int nextLevelExp;
	public int coin;
	public Entity currentWeapon;
	public Entity currentShield;
	public Entity loot;
	public Projectile projectile;
	public String name;
	
	// Item Attribute
	public int value;
	public int attackValue;
	public int defenseValue;
	public int useCost;
	public int amount = 1;
	public boolean stackable = false;
	public String description = "";
	
	// Type
	public int type;
	public final int typePlayer = 0;
	public final int typeNpc = 1;
	public final int typeMob = 2;
	public final int typeSword = 3;
	public final int typeSword2 = 4;
	public final int typeShield = 5;
	public final int typeShield2 = 6;
	public final int typeConsumable = 7;
	public final int typeDrop = 8;
	public final int typeObstacle = 9;
	public final int typeGoldSword = 10;
	
	
	public Entity(GamePanel gp) {
		this.gp = gp;
	}
	public int getLeftX() {
		return worldX + solidArea.x;
	}
	public int getRightX() {
		return worldX + solidArea.x + solidArea.width;
	}
	public int getTopY() {
		return worldY + solidArea.y;
	}
	public int getBottomY() {
		return worldY + solidArea.y + solidArea.height;
	}
	public int getCol() {
		return (worldX + solidArea.x)/gp.tileSize;
	}
	public int getRow() {
		return (worldY + solidArea.y)/gp.tileSize;
	}
	public void setAction() {
		// Empty methods so it can be override in child classes
	}
	public void setLoot(Entity loot) {
		// Empty methods so it can be override in child classes
	}
	public void damageReaction() {
		// Empty methods so it can be override in child classes
	}
	public void checkDrop() {
		// Empty methods so it can be override in child classes
	}
	public void interact() {
		// Empty methods so it can be override in child classes
	}
	public boolean use(Entity entity) {
		return false;
	}
	public void speak() {
		if(dialogues[dialogueIndex] == null) {
			dialogueIndex = 0;
		}
		gp.ui.currentDialogue = dialogues[dialogueIndex];
		dialogueIndex++;
		
		switch(gp.player.direction) {
		case "up":
			direction = "down";
			break;
		case "down":
			direction = "up";
			break;
		case "left":
			direction = "right";
			break;
		case "right":
			direction = "left";
			break;
		}
	
	}
	public void dropItem(Entity droppedItem) {
		
		for(int i = 0; i < gp.obj[1].length; i++) {
			if(gp.obj[gp.currentMap][i] == null) {
				gp.obj[gp.currentMap][i] = droppedItem;
				gp.obj[gp.currentMap][i].worldX = worldX;
				gp.obj[gp.currentMap][i].worldY = worldY;
				break;
			}
		}
	}
	public void checkCollision() {
		
		collisionOn = false;
		gp.cChecker.checkTile(this);
		gp.cChecker.checkObject(this, false);
		gp.cChecker.checkEntity(this, gp.npc);
		gp.cChecker.checkEntity(this, gp.mob);
		boolean contactPlayer = gp.cChecker.checkPlayer(this);
		
		if(this.type == typeMob && contactPlayer == true) {
			damagePlayer(attack);
		}
	}
	public void update() {
		
		setAction();
		checkCollision();
		
		if(collisionOn == false) {
			
			switch(direction) {
			case "up":
				worldY -= speed;
				break;
			case "down":
				worldY += speed;
				break;
			case "left":
				worldX -= speed;
				break;
			case "right":
				worldX += speed;
				break;
			}
		}
		
		
		spriteCounter++;
		if(spriteCounter < 12) {
			if(spriteNum == 1) {
				spriteNum = 2;
			}
			else if(spriteNum == 2) {
				spriteNum = 1;
			}
			spriteCounter = 0;
		}
		
		if(invincible == true) {
			invincibleCounter++;
			if(invincibleCounter > 40) {
				invincible = false;
				invincibleCounter = 0;
			}
		}
		if(shotAvailCounter < 30) {
			shotAvailCounter++;
		}
}	
	public void damagePlayer(int attack) {
		
		if(gp.player.invincible == false) {
			gp.playSE(6);
			int damage = attack - gp.player.defense;
			if(damage < 0) {
				damage = 0;
			}
			gp.player.life -= damage;
			gp.player.invincible = true;
		}
	}
	public void draw(Graphics2D g2) {
		
		BufferedImage image = null;
		
		// Where the object will be drawn
		int screenX = worldX - gp.player.worldX + gp.player.screenX;
		int screenY = worldY - gp.player.worldY + gp.player.screenY;
		
		/* The if statement creates a boundary for the object that will be drawn, 
		 * making the game memory efficient and less trash memory */
		if(worldX + gp.tileSize > gp.player.worldX - gp.player.screenX &&
		   worldX - gp.tileSize < gp.player.worldX + gp.player.screenX &&
		   worldY + gp.tileSize > gp.player.worldY - gp.player.screenY &&
		   worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {
			
		
			
			switch(direction) {
			
			case "up": 
				if(attacking == false) {
					if(spriteNum == 1) {image = up1;}
					if(spriteNum == 2) {image = up2;}
				}
				if(attacking == true) {
					if(spriteNum == 1) {image = attackUp1;}
					if(spriteNum == 2) {image = attackUp2;}
				}
				
				break;
			
			case "down": 
				if(attacking == false) {
					if(spriteNum == 1) {image = down1;}
					if(spriteNum == 2) {image = down2;}
				}
				if(attacking == true) {
					if(spriteNum == 1) {image = attackDown1;}
					if(spriteNum == 2) {image = attackDown2;}
				}
				break;
			
			case "left": 
				if(attacking == false) {
					if(spriteNum == 1) {image = left1;}
					if(spriteNum == 2) {image = left2;}
				}
				if(attacking == true) {
					if(spriteNum == 1) {image = attackLeft1;}
					if(spriteNum == 2) {image = attackLeft2;}
				}
				break;
			
			case "right": 
				if(attacking == false) {
					if(spriteNum == 1) {image = right1;}
					if(spriteNum == 2) {image = right2;}
				}
				if(attacking == true) {
					if(spriteNum == 1) {image = attackRight1;}
					if(spriteNum == 2) {image = attackRight2;}
				}
				break;
			}
			
			// Mob HP bar
			if(type == 2 && hpBarOn == true) {
				
				double oneScale = (double)gp.tileSize/maxLife;
				double hpBarValue = oneScale * life;
				
				
				g2.setColor(new Color(35, 35, 35));
				g2.fillRect(screenX-1, screenY-16, gp.tileSize+2, 12);
				g2.setColor(new Color(255, 0, 30));
				g2.fillRect(screenX, screenY - 15, (int)hpBarValue, 10);
				
				hpBarCounter++;
				
				if(hpBarCounter > 600) {
					hpBarCounter = 0;
					hpBarOn = false;
				}
			}

			if(invincible == true) {
				hpBarOn = true;
				hpBarCounter = 0;
				changeAlpha(g2, 0.4f);
			}
			if(die == true) {
				dieAnimation(g2);
			}
			g2.drawImage(image, screenX, screenY, null);
			
			changeAlpha(g2, 1f);
		}
		
	}
	public void dieAnimation(Graphics2D g2) {
		
		dieCounter++;
		
		int i = 5; 
		
		if(dieCounter <= i) {changeAlpha(g2, 0f);}
		if(dieCounter > i && dieCounter <= i*2) {changeAlpha(g2, 1f);}
		if(dieCounter > i*2 && dieCounter <= i*3) {changeAlpha(g2, 0f);}	
		if(dieCounter > i*3 && dieCounter <= i*4) {changeAlpha(g2, 1f);}
		if(dieCounter > i*4 && dieCounter <= i*5) {changeAlpha(g2, 0f);}
		if(dieCounter > i*5 && dieCounter <= i*6) {changeAlpha(g2, 1f);}
		if(dieCounter > i*6 && dieCounter <= i*7) {changeAlpha(g2, 0f);}
		if(dieCounter > i*7 && dieCounter <= i*8) {changeAlpha(g2, 1f);}
		if(dieCounter > i*8) {
			alive = false;
		}
	}
	public void changeAlpha(Graphics2D g2, float alphaValue) {
		
		g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alphaValue));
	}
	
	public BufferedImage setup(String imagePath, int width, int height) {
		
		UtilityTool utool = new UtilityTool();
		BufferedImage image = null;
		
		try {
			image = ImageIO.read(getClass().getResourceAsStream(imagePath + ".png"));
			image = utool.scaledImage(image, width, height);
			
		}catch(IOException e) {
			e.printStackTrace();
		}
		return image; 
	}
	public int getDetected(Entity user, Entity target[][], String targetName) {
		
		int index = 999;
		
		int nextWorldX = user.getLeftX();
		int nextWorldY = user.getTopY();
		
		switch(user.direction) {
		case "up": nextWorldY = user.getTopY()-user.speed; break;
		case "down": nextWorldY = user.getBottomY()+user.speed; break;
		case "left": nextWorldX = user.getLeftX()-user.speed;  break;
		case "right": nextWorldX = user.getRightX()+user.speed; break;
		}
		int col = nextWorldX / gp.tileSize;
		int row = nextWorldY / gp.tileSize;
		
		for(int i = 0; i < target[1].length; i++) {
			if(target[gp.currentMap][i] != null) {
				if(target[gp.currentMap][i].getCol() == col && 
						target[gp.currentMap][i].getRow() == row && 
						target[gp.currentMap][i].name.equals(targetName)) {
					
					index = i;
					break;
				}
			}
		}
		return index;
	}
}
