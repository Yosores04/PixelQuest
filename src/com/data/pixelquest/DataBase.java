package com.data.pixelquest;

import java.io.Serializable;
import java.util.ArrayList;

public class DataBase implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	// Player Stats
	public int maxLife;
	public int life;
	public int maxMana;
	public int mana;
	public int level;
	public int strength;
	public int dexterity;
	public int exp;
	public int nextLevelExp;
	public int coin;
	
	// Inventory
	ArrayList <String> itemName = new ArrayList<>();
	int currentWeaponSlot;
	int currentShieldSlot;
	
	// Objects on the Map
	String mapObjectNames [][];
	int mapObjectWorldX [][];
	int mapObjectWorldY [][];
	String mapObjectLootNames [][];
	boolean mapObjectOpened [][];
}
