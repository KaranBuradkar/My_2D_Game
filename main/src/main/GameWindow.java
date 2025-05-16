package main.src.main;
import java.awt.Color;

import javax.swing.JFrame;

import main.src.inputs.KeyHandler;

public class GameWindow
{
    JFrame frame = new JFrame();
    
    public GameWindow() {
        // frame.setUndecorated(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        // frame.setSize(800, 800);
        frame.setResizable(false);
        frame.getContentPane().setBackground(Color.BLACK);
        frame.setVisible(true);

        KeyHandler keyH = new KeyHandler();
        frame.addKeyListener(keyH);

        GamePanel gp = new GamePanel(keyH);
        frame.add(gp);
        // gp.setupGame();
        gp.startGameThread();
        // gp.config.loadConfig();
    }
}