package com.main.pixelquest;

import com.entity.pixelquest.NPC_Cryomancer;
import com.entity.pixelquest.NPC_Hunter;
import com.entity.pixelquest.NPC_OldMan;
import com.entity.pixelquest.NPC_Pyromancer;
import com.entity.pixelquest.NPC_Shaman;
import com.monster.pixelquest.MonsterBats;
import com.monster.pixelquest.MonsterFrostGuardian;
import com.monster.pixelquest.MonsterFrostShroom;
import com.monster.pixelquest.MonsterFrostSpectre;
import com.monster.pixelquest.MonsterGreenSlime;
import com.monster.pixelquest.MonsterGreenSnake;
import com.monster.pixelquest.MonsterLavaSpectre;
import com.monster.pixelquest.MonsterRedSlime;
import com.object.pixelquest.ObjectBookVerity;
import com.object.pixelquest.ObjectDoor;
import com.object.pixelquest.ObjectFrostBook;
import com.object.pixelquest.ObjectFrostChest;
import com.object.pixelquest.ObjectFrostDoor;
import com.object.pixelquest.ObjectGem;
import com.object.pixelquest.ObjectGoldenChest;
import com.object.pixelquest.ObjectGoldenShield;
import com.object.pixelquest.ObjectGoldenSword;
import com.object.pixelquest.ObjectHealthPotion;
import com.object.pixelquest.ObjectIronShield;
import com.object.pixelquest.ObjectIronSword;
import com.object.pixelquest.ObjectKey;
import com.object.pixelquest.ObjectManaPotion;
import com.object.pixelquest.ObjectWoodenChest;

public class AssetSetter {
	
	GamePanel gp;
	
	AssetSetter(GamePanel gp){
		this.gp = gp;
	}
	
	public void setObject() {
		int mapNum = 0;
		int i = 0;
		gp.obj[mapNum][i] = new ObjectManaPotion(gp);
		gp.obj[mapNum][i].worldX = 43 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 48 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectManaPotion(gp);
		gp.obj[mapNum][i].worldX = 48 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 1 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectWoodenChest(gp);
		gp.obj[mapNum][i].setLoot(new ObjectKey(gp));
		gp.obj[mapNum][i].worldX = 42 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 48 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectHealthPotion(gp);
		gp.obj[mapNum][i].worldX = 33 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 3 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectBookVerity(gp);
		gp.obj[mapNum][i].worldX = 21 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 8 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectWoodenChest(gp);
		gp.obj[mapNum][i].setLoot(new ObjectKey(gp));
		gp.obj[mapNum][i].worldX = 11 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 3 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectBookVerity(gp);
		gp.obj[mapNum][i].worldX = 46 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 14 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectKey(gp);
		gp.obj[mapNum][i].worldX = 2 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 47 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectManaPotion(gp);
		gp.obj[mapNum][i].worldX = 7 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 47 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectHealthPotion(gp);
		gp.obj[mapNum][i].worldX = 14 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 45 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectHealthPotion(gp);
		gp.obj[mapNum][i].worldX = 19 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 37 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectManaPotion(gp);
		gp.obj[mapNum][i].worldX = 15 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 39 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectIronSword(gp);
		gp.obj[mapNum][i].worldX = 26 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 20 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectWoodenChest(gp);
		gp.obj[mapNum][i].setLoot(new ObjectIronShield(gp));
		gp.obj[mapNum][i].worldX = 30 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 44 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectDoor(gp);
		gp.obj[mapNum][i].worldX = 11 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 6 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectDoor(gp);
		gp.obj[mapNum][i].worldX = 46 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 10 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectDoor(gp);
		gp.obj[mapNum][i].worldX = 35 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 32 * gp.tileSize;
		i++;
		
		mapNum = 1;
		
		gp.obj[mapNum][i] = new ObjectDoor(gp);
		gp.obj[mapNum][i].worldX = 47 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 27 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectGoldenChest(gp);
		gp.obj[mapNum][i].setLoot(new ObjectGoldenShield(gp));
		gp.obj[mapNum][i].worldX = 9 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 15 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectGoldenChest(gp);
		gp.obj[mapNum][i].setLoot(new ObjectGoldenSword(gp));
		gp.obj[mapNum][i].worldX = 5 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 48 * gp.tileSize;
		i++;
		
		mapNum = 2;
		gp.obj[mapNum][i] = new ObjectFrostChest(gp);
		gp.obj[mapNum][i].setLoot(new ObjectGem(gp));
		gp.obj[mapNum][i].worldX = 31 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 1 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectFrostChest(gp);
		gp.obj[mapNum][i].setLoot(new ObjectGem(gp));
		gp.obj[mapNum][i].worldX = 31 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 1 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectWoodenChest(gp);
		gp.obj[mapNum][i].setLoot(new ObjectHealthPotion(gp));
		gp.obj[mapNum][i].worldX = 46 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 48 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectWoodenChest(gp);
		gp.obj[mapNum][i].setLoot(new ObjectHealthPotion(gp));
		gp.obj[mapNum][i].worldX = 35 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 48 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectFrostChest(gp);
		gp.obj[mapNum][i].setLoot(new ObjectFrostBook(gp));
		gp.obj[mapNum][i].worldX = 32 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 1 * gp.tileSize;
		i++;
		
		gp.obj[mapNum][i] = new ObjectFrostDoor(gp);
		gp.obj[mapNum][i].worldX = 35 * gp.tileSize;
		gp.obj[mapNum][i].worldY = 2 * gp.tileSize;
		i++;
	}
	public void setNPC() {
		int mapNum = 0;
		int i = 0;
		gp.npc[mapNum][i] = new NPC_OldMan(gp);
		gp.npc[mapNum][i].worldX = 24 * gp.tileSize;
		gp.npc[mapNum][i].worldY = 23 * gp.tileSize;
		i++;
		
		gp.npc[mapNum][i] = new NPC_Hunter(gp);
		gp.npc[mapNum][i].worldX = 22 * gp.tileSize;
		gp.npc[mapNum][i].worldY = 41 * gp.tileSize;
		i++;
		
		gp.npc[mapNum][i] = new NPC_Shaman(gp);
		gp.npc[mapNum][i].worldX = 37 * gp.tileSize;
		gp.npc[mapNum][i].worldY = 11 * gp.tileSize;
		i++;
		
		mapNum = 1;
		gp.npc[mapNum][i] = new NPC_Pyromancer(gp);
		gp.npc[mapNum][i].worldX = 10 * gp.tileSize;
		gp.npc[mapNum][i].worldY = 26 * gp.tileSize;
		i++;
		
		mapNum = 2;
		gp.npc[mapNum][i] = new NPC_Cryomancer(gp);
		gp.npc[mapNum][i].worldX = 10 * gp.tileSize;
		gp.npc[mapNum][i].worldY = 25 * gp.tileSize;
		i++;
	}
	public void setMonster() {
		
		int mapNum = 0;
		int i = 0;
		gp.mob[mapNum][i] = new MonsterGreenSlime(gp);
		gp.mob[mapNum][i].worldX = 41 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 29 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterGreenSlime(gp);
		gp.mob[mapNum][i].worldX = 41 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 47 * gp.tileSize;
		i++;
		gp.mob[mapNum][i] = new MonsterGreenSlime(gp);
		gp.mob[mapNum][i].worldX = 41 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 19 * gp.tileSize;
		i++;
		gp.mob[mapNum][i] = new MonsterGreenSnake(gp);
		gp.mob[mapNum][i].worldX = 45 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 27 * gp.tileSize;
		i++;
		gp.mob[mapNum][i] = new MonsterGreenSnake(gp);
		gp.mob[mapNum][i].worldX = 37 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 22 * gp.tileSize;
		i++;
		gp.mob[mapNum][i] = new MonsterGreenSnake(gp);
		gp.mob[mapNum][i].worldX = 35 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 18 * gp.tileSize;
		i++;
		gp.mob[mapNum][i] = new MonsterGreenSlime(gp);
		gp.mob[mapNum][i].worldX = 27 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 19 * gp.tileSize;
		i++;
		gp.mob[mapNum][i] = new MonsterGreenSlime(gp);
		gp.mob[mapNum][i].worldX = 28 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 20 * gp.tileSize;
		i++;
		gp.mob[mapNum][i] = new MonsterGreenSnake(gp);
		gp.mob[mapNum][i].worldX = 29 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 47 * gp.tileSize;
		i++;
		gp.mob[mapNum][i] = new MonsterGreenSnake(gp);
		gp.mob[mapNum][i].worldX = 30 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 45 * gp.tileSize;
		i++;
		gp.mob[mapNum][i] = new MonsterGreenSlime(gp);
		gp.mob[mapNum][i].worldX = 35 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 46 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterBats(gp);
		gp.mob[mapNum][i].worldX = 42 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 31 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterBats(gp);
		gp.mob[mapNum][i].worldX = 44 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 27 * gp.tileSize;
		i++;
		gp.mob[mapNum][i] = new MonsterGreenSnake(gp);
		gp.mob[mapNum][i].worldX = 40 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 27 * gp.tileSize;
		i++;
		gp.mob[mapNum][i] = new MonsterGreenSlime(gp);
		gp.mob[mapNum][i].worldX = 31 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 27 * gp.tileSize;
		i++;
		gp.mob[mapNum][i] = new MonsterGreenSlime(gp);
		gp.mob[mapNum][i].worldX = 43 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 27 * gp.tileSize;
		i++;
		gp.mob[mapNum][i] = new MonsterBats(gp);
		gp.mob[mapNum][i].worldX = 40 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 44 * gp.tileSize;
		i++;
		gp.mob[mapNum][i] = new MonsterBats(gp);
		gp.mob[mapNum][i].worldX = 37 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 45 * gp.tileSize;
		i++;
		gp.mob[mapNum][i] = new MonsterBats(gp);
		gp.mob[mapNum][i].worldX = 39 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 46 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterGreenSlime(gp);
		gp.mob[mapNum][i].worldX = 15 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 38 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterGreenSlime(gp);
		gp.mob[mapNum][i].worldX = 2 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 45 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterGreenSlime(gp);
		gp.mob[mapNum][i].worldX = 7 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 44 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterGreenSlime(gp);
		gp.mob[mapNum][i].worldX = 15 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 38 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterGreenSlime(gp);
		gp.mob[mapNum][i].worldX = 19 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 36 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterGreenSlime(gp);
		gp.mob[mapNum][i].worldX = 5 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 41 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterGreenSlime(gp);
		gp.mob[mapNum][i].worldX = 6 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 47 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterGreenSnake(gp);
		gp.mob[mapNum][i].worldX = 25 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 8 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterBats(gp);
		gp.mob[mapNum][i].worldX = 27 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 8 * gp.tileSize;
		i++;
		
		
		mapNum = 1;
		
		gp.mob[mapNum][i] = new MonsterRedSlime(gp);
		gp.mob[mapNum][i].worldX = 34 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 27 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterRedSlime(gp);
		gp.mob[mapNum][i].worldX = 35 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 27 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterRedSlime(gp);
		gp.mob[mapNum][i].worldX = 37 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 27 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterRedSlime(gp);
		gp.mob[mapNum][i].worldX = 39 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 26 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterLavaSpectre(gp);
		gp.mob[mapNum][i].worldX = 42 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 26 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterLavaSpectre(gp);
		gp.mob[mapNum][i].worldX = 43 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 27 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterLavaSpectre(gp);
		gp.mob[mapNum][i].worldX = 44 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 26 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterLavaSpectre(gp);
		gp.mob[mapNum][i].worldX = 5 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 43 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterLavaSpectre(gp);
		gp.mob[mapNum][i].worldX = 9 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 10 * gp.tileSize;
		i++;
		
		mapNum = 2;
		gp.mob[mapNum][i] = new MonsterFrostGuardian(gp);
		gp.mob[mapNum][i].worldX = 45 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 26 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterFrostShroom(gp);
		gp.mob[mapNum][i].worldX = 39 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 30 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterFrostSpectre(gp);
		gp.mob[mapNum][i].worldX = 37 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 23 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterFrostSpectre(gp);
		gp.mob[mapNum][i].worldX = 42 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 47 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterFrostSpectre(gp);
		gp.mob[mapNum][i].worldX = 44 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 47 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterFrostShroom(gp);
		gp.mob[mapNum][i].worldX = 37 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 2 * gp.tileSize;
		i++;
		
		gp.mob[mapNum][i] = new MonsterFrostSpectre(gp);
		gp.mob[mapNum][i].worldX = 34 * gp.tileSize;
		gp.mob[mapNum][i].worldY = 2 * gp.tileSize;
		i++;
	}
}
