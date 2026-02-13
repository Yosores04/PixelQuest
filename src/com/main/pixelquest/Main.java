package com.main.pixelquest;

import javax.swing.*;

public class Main {
	public static GamePanel gamePanel = new GamePanel();
	public static JFrame frame = new JFrame();
	
	
	public static void main(String[] args) {
			
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setResizable(false);
		frame.setTitle("PixelQuest");
		
		frame.add(gamePanel);
		
		frame.pack();
		
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		
		gamePanel.setUpGame();
		gamePanel.startGameThread();
	}

}
