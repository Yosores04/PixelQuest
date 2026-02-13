package com.tile.pixelquest;

import java.awt.Graphics2D;
import java.io.*;
import javax.imageio.ImageIO;
import com.main.pixelquest.GamePanel;
import com.main.pixelquest.UtilityTool;

public class TileManager {
	
	GamePanel gp;
	public Tile[] tile;
	public int mapTileNum [][][];
	
	public TileManager(GamePanel gp) {
		this.gp = gp;
		tile = new Tile[100];
		mapTileNum = new int [gp.maxMap] [gp.maxWorldCol] [gp.maxWorldRow];
		
		getTileImage(); // Calls the getTileImage method
		loadMap("/maps/forestfinal.txt", 0); // Map 1
		loadMap("/maps/lavafinal.txt", 1); // Map 2
		loadMap("/maps/icefinal.txt", 2); // Map 3
	}
	
	public void getTileImage() {
		
			// Map 1
			setUp(0, "Grass2", false);
			setUp(1, "Water2", true);
			setUp(2, "dirt", false);
			setUp(3, "dirtdown", false);
			setUp(4, "dirtup", false);
			setUp(5, "dirtleft", false);
			setUp(6, "dirtright", false);
			setUp(7, "Tree", true);
			setUp(8, "Tree2", true);
			setUp(9, "Tree3", true);
			setUp(10, "brick1", false);
			setUp(11, "brick2", true);
			setUp(12, "whitebrick", true);
			setUp(13, "whitebrick2", false);
			
			//Map 2
			setUp(14, "up", false);
			setUp(15, "down", false);
			setUp(16, "map2lava", false);
			setUp(17, "map2lavaplain", false);
			setUp(18, "map2rock", true);
			setUp(19, "map2dirtright", false);
			setUp(20, "map2dirt", false);
			setUp(21, "map2dirtleft", false);
			setUp(22, "map2rockydark", false);
			setUp(23, "map2dirtdark", false);
			setUp(24, "dirtcorner", false);
			setUp(25, "portal", false); 
			
			//Map 3
			setUp(26, "icedirt", false); 
			setUp(27, "snowdirt", false); 
			setUp(28, "icerock", true); 
			
	
	}
	
	public void setUp(int index, String imageName, boolean collision) {
		
		UtilityTool utool = new UtilityTool();
		
		try {
			tile[index] = new Tile();
			tile[index].image = ImageIO.read(getClass().getResourceAsStream("/tile/" + imageName + ".png"));
			tile[index].image = utool.scaledImage(tile[index].image, gp.tileSize, gp.tileSize);
			tile[index].collision = collision;
			
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
	
	public void loadMap(String filePath, int map) {
	
		try {
			InputStream is = getClass().getResourceAsStream(filePath); // Imports the text file
			BufferedReader br = new BufferedReader(new InputStreamReader(is)); // Reads the text file
			
			int col = 0;
			int row = 0;
			
			while(col < gp.maxWorldCol && row < gp.maxWorldRow) {
				
				String line = br.readLine(); // Reads a single line in the text file and put it into a string
				
				
				while(col < gp.maxWorldCol) {
					
					String numbers[] =  line.split(" ");
					 
					int num = Integer.parseInt(numbers[col]);
					
					mapTileNum[map][col][row] = num;
					col++; 
				}
				if(col == gp.maxWorldCol) {
					col = 0;
					row++;	
				}
			}
			br.close();
			
		}catch(Exception e) {
			
		}
	}
	
	public void draw(Graphics2D g2) {
		
		int worldCol = 0;
		int worldRow = 0;

		
		while(worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow) {
			
			int tileNum = mapTileNum[gp.currentMap][worldCol][worldRow];
			
			// Position in the map
			int worldX = worldCol * gp.tileSize; 
			int worldY = worldRow * gp.tileSize;
			
			
			// Where the tile will be drawn
			int screenX = worldX - gp.player.worldX + gp.player.screenX;
			int screenY = worldY - gp.player.worldY + gp.player.screenY;
			
			/* The if statement creates a boundary for the tiles that will be drawn, 
			 * making the game memory efficient and less trash memory */
			if(worldX + gp.tileSize > gp.player.worldX - gp.player.screenX &&
			   worldX - gp.tileSize < gp.player.worldX + gp.player.screenX &&
			   worldY + gp.tileSize > gp.player.worldY - gp.player.screenY &&
			   worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {
				
			g2.drawImage(tile[tileNum].image, screenX, screenY, null);
			}
			
			worldCol++;
	
			if(worldCol == gp.maxWorldCol) {
				worldCol = 0;
				worldRow++;

			}
		}
		
	}
}
