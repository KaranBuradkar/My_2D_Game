package src.ui;

import src.main.GamePanel;

import java.awt.*;

public class UI_PauseScreen extends AbstractUI{
    public UI_PauseScreen(GamePanel gp) {
        super(gp);
    }

    @Override
    protected void draw(Graphics2D g2) {
        drawPlayerLife();
        drawPauseScreen();
    }

    private void drawPauseScreen() {

        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 80f));
        String text = "PAUSED";
        int x = getXForCenteredText(text);
        int y = gp.screenHeight/2;

        g2.drawString(text, x, y);
    }
}
