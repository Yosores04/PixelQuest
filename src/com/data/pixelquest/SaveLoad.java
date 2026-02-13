package com.data.pixelquest;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import com.entity.pixelquest.Entity;
import com.main.pixelquest.GamePanel;
import com.object.pixelquest.ObjectGoldenChest;
import com.object.pixelquest.ObjectGoldenShield;
import com.object.pixelquest.ObjectGoldenSword;
import com.object.pixelquest.ObjectHealthPotion;
import com.object.pixelquest.ObjectIronShield;
import com.object.pixelquest.ObjectIronSword;
import com.object.pixelquest.ObjectKey;
import com.object.pixelquest.ObjectManaPotion;
import com.object.pixelquest.ObjectShieldWood;
import com.object.pixelquest.ObjectSwordNormal;
import com.object.pixelquest.ObjectWoodenChest;

public class SaveLoad {
	
	GamePanel gp;
	
	public SaveLoad(GamePanel gp) {
		this.gp = gp;
		
	}
	public Entity getObject(String itemName) {
		
		Entity obj = null;
		
		switch(itemName) {
		case "Default Sword": obj = new ObjectSwordNormal(gp); break;
		case "Wooden Shield": obj = new ObjectShieldWood(gp); break;
		case "Blue Potion": obj = new ObjectManaPotion(gp); break;
		case "Red Potion": obj = new ObjectHealthPotion(gp); break;
		case "Key": obj = new ObjectKey(gp); break;
		case "Golden Sword": obj = new ObjectGoldenSword(gp); break;
		case "Golden Shield": obj = new ObjectGoldenShield(gp); break;
		case "Axe": obj = new ObjectIronSword(gp); break;
		case "Iron Shield": obj = new ObjectIronShield(gp); break;
		case "Golden Chest": obj = new ObjectGoldenChest(gp); break;
		case "Wooden Chest": obj = new ObjectWoodenChest(gp); break;
		}
		return obj;
	}
	public void save() {
		
		try {
			ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(new File("save.dat")));
			
			DataBase ds = new DataBase();
			
			// Player Stats
			ds.level = gp.player.level;
			ds.maxLife = gp.player.maxLife;
			ds.life = gp.player.life;
			ds.maxMana = gp.player.maxMana;
			ds.mana = gp.player.mana;
			ds.strength = gp.player.strength;
			ds.dexterity = gp.player.dexterity;
			ds.exp = gp.player.exp;
			ds.nextLevelExp = gp.player.nextLevelExp;
			ds.coin = gp.player.coin;
			
			// Player Inventory
			for(int i = 0; i < gp.player.inventory.size(); i++) {
				ds.itemName.add(gp.player.inventory.get(i).name);
			}
			
			// Player Equipment
			ds.currentWeaponSlot = gp.player.getCurrentWeaponSlot();
			ds.currentShieldSlot = gp.player.getCurrentShieldSlot();
			
			// Objects on Map
			ds.mapObjectNames = new String [gp.maxMap][gp.obj[1].length];
			ds.mapObjectWorldX  = new int [gp.maxMap][gp.obj[1].length];
			ds.mapObjectWorldY = new int [gp.maxMap][gp.obj[1].length];
			ds.mapObjectLootNames = new String [gp.maxMap][gp.obj[1].length];
			ds.mapObjectOpened = new boolean [gp.maxMap][gp.obj[1].length];
			
			for(int mapNum = 0; mapNum < gp.maxMap; mapNum++) {
				for(int i = 0; i < gp.obj[1].length; i++) {
					if(gp.obj[mapNum][i] == null) {
						ds.mapObjectNames[mapNum][i] = "NA";
					}
					else {
						ds.mapObjectNames[mapNum][i] = gp.obj[mapNum][i].name;
						ds.mapObjectWorldX[mapNum][i] = gp.obj[mapNum][i].worldX;
						ds.mapObjectWorldY[mapNum][i] = gp.obj[mapNum][i].worldY;
						if(gp.obj[mapNum][i].loot != null) {
							ds.mapObjectLootNames[mapNum][i] = gp.obj[mapNum][i].loot.name;
						}
						ds.mapObjectOpened[mapNum][i] = gp.obj[mapNum][i].open;
					}
				}
			}
			
			// Write the data 
			oos.writeObject(ds);
			
		}catch(Exception e) {
			System.out.println("Save Exception!");
		}

	}
	public void load() {
		
		try {
			ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File("save.dat")));
			
			DataBase ds = (DataBase)ois.readObject();
			
			// Player Stats
			gp.player.level = ds.level;
			gp.player.maxLife = ds.maxLife;
			gp.player.life = ds.life;
			gp.player.maxMana = ds.maxMana;
			gp.player.mana = ds.mana;
			gp.player.strength = ds.strength;
			gp.player.dexterity = ds.dexterity;
			gp.player.exp = ds.exp;
			gp.player.nextLevelExp = ds.nextLevelExp;
			gp.player.coin = ds.coin;
			
			// Player Inventory
			gp.player.inventory.clear();
			for(int i = 0; i < ds.itemName.size(); i++) {
				gp.player.inventory.add(getObject(ds.itemName.get(i)));
			}
			
			// Player Equipment
			gp.player.currentWeapon = gp.player.inventory.get(ds.currentWeaponSlot);
			gp.player.currentShield = gp.player.inventory.get(ds.currentShieldSlot);
			gp.player.getAttack();
			gp.player.getDefense();
			gp.player.getPlayerAttackImage();
			
			// Objects on Map
			for(int mapNum = 0; mapNum < gp.maxMap; mapNum++) {
				for(int i = 0; i < gp.obj[1].length; i++) {
					if(ds.mapObjectNames[mapNum][i].equals("NA")) {
						gp.obj[mapNum][i] = null;
					}
					else {
						gp.obj[mapNum][i] = getObject(ds.mapObjectNames[mapNum][i]);
						gp.obj[mapNum][i].worldX = ds.mapObjectWorldX[mapNum][i];
						gp.obj[mapNum][i].worldY = ds.mapObjectWorldY[mapNum][i];
						if(ds.mapObjectLootNames[mapNum][i] != null) {
							gp.obj[mapNum][i].loot = getObject(ds.mapObjectLootNames[mapNum][i]);
						}
						gp.obj[mapNum][i].open = ds.mapObjectOpened[mapNum][i];
						if(gp.obj[mapNum][i].open == true) {
							gp.obj[mapNum][i].right1 = gp.obj[mapNum][i].image2;
						}
					}
				}
			}
			
		}catch(Exception e) {
			System.out.println("Load Exception!");
		}
	}
}
