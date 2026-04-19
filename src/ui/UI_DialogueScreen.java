package src.ui;

import src.main.GamePanel;

import java.awt.*;

public class UI_DialogueScreen extends AbstractUI {

    public UI_DialogueScreen(GamePanel gp) {
        super(gp);
    }

    @Override
    protected void draw(Graphics2D g2) {
        drawPlayerLife();
        drawDialogueScreen();
    }
}
