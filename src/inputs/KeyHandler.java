package src.inputs;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import src.main.GamePanel;
import src.system.SoundManager;

public class KeyHandler implements KeyListener
{
    public boolean upPressed, downPressed, leftPressed, rightPressed, enterPressed, shootKeyPressed; 
    GamePanel gp;

    public void setValue(GamePanel gp) {
        this.gp = gp;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        if (e.isControlDown() && KeyEvent.VK_E == code) {
            System.exit(0);
        }

        // TITLE STATE
        if(gp.isTitleState()) {
            titleState(code);
        }
        // PLAY STATE
        else if(gp.isPlayState()) {
            playState(code);
        }
        // PAUSE STATE
        else if(gp.isPauseState()) {
            pauseState(code);
        }
        // DIALOGUE STATE
        else if(gp.isDialogueState()){
            dialogueState(code);
        }
        else if(gp.isCharacterState()) {
            characterState(code);
        }
        // OPTION STATE
        else if(gp.isOptionState()) {
            optionState(code);
        }
    }

    private void optionState(int code) {
        if(code == KeyEvent.VK_O) {
            gp.setPlayState();
            gp.playSE(gp.se.tikTik);
        }
        else if(code == KeyEvent.VK_ENTER) {
            enterPressed = true;
        }

        int maxCommandNum;

        switch (gp.ui.getSubState()) {
            case 0 -> maxCommandNum = 4;
            case 2 -> maxCommandNum = 1;
            default -> maxCommandNum = 0;
        }

        if(code == KeyEvent.VK_W) {
            gp.ui.commandNumDecrement(maxCommandNum);
        }
        else if(code == KeyEvent.VK_S) {
            gp.ui.commandNumIncrement(maxCommandNum);
        }

        if(code == KeyEvent.VK_A) {
            // MUSIC
            if(gp.ui.getSubState() == 0) {
                if(gp.ui.getCommandNum() == 0 && gp.music.getVolumeScale() > 0) {
                    gp.music.setVolumeScale(gp.music.getVolumeScale()-1);
                    gp.music.checkVolume();
                    gp.playSE(gp.music.tikTik); // TIK TIK SOUNDS
                }

                if(gp.ui.getCommandNum() == 1 && gp.se.getVolumeScale() > 0) {
                    gp.se.setVolumeScale(gp.se.getVolumeScale()-1);
                    gp.playSE(gp.music.tikTik); // TIK TIK SOUNDS
                }
            }
        }
        if(code == KeyEvent.VK_D) {
            gp.playSE(gp.se.Attack);
            // MUSIC
            if(gp.ui.getSubState() == 0) {
                if(gp.ui.getCommandNum() == 0 && gp.music.getVolumeScale() < 5) {
                    gp.music.setVolumeScale(gp.music.getVolumeScale()+1);
                    gp.music.checkVolume();
                    gp.playSE(SoundManager.tikTik); // TIK TIK SOUNDS
                }

                // SE
                if(gp.ui.getCommandNum() == 1 && gp.se.getVolumeScale() < 5) {
                    gp.se.setVolumeScale(gp.se.getVolumeScale()+1);
                    gp.playSE(gp.music.tikTik); // TIK TIK SOUNDS
                }
            }
        }
    }

    private void titleState(int code) {

        if(code == KeyEvent.VK_W){
            gp.ui.commandNumDecrement(2);
            gp.playSE(gp.music.tikTik); // TIK TIK SOUNDS
        }
        else if(code == KeyEvent.VK_S){
            gp.ui.commandNumIncrement(2);
            gp.playSE(gp.music.tikTik); // TIK TIK SOUNDS
        }
        if(code == KeyEvent.VK_ENTER) {
            gp.playSE(gp.music.tikTik); // TIK TIK SOUNDS
            gp.playMusic(gp.music.melody); // TIK TIK SOUNDS

            if(gp.ui.getCommandNum() == 0) {
                gp.setPlayState();
            }
            else if(gp.ui.getCommandNum() == 1) {
                // ADD LATER
            }
            else if(gp.ui.getCommandNum() == 2) {
                System.exit(0);
            }
        }
    }
  
    private void playState(int code) {
        if(code == KeyEvent.VK_D){
            rightPressed = true;
        }
        else if(code == KeyEvent.VK_A){
            leftPressed = true;
        }
        else if(code == KeyEvent.VK_S){
            downPressed = true;
        }
        else if(code == KeyEvent.VK_W){
            upPressed = true;
        }
        if(code == KeyEvent.VK_ENTER){
            enterPressed = true;
            gp.playSE(gp.se.swardAttack); // SWARD ATTACKING
        }
        if(code == KeyEvent.VK_F){
            shootKeyPressed = true;
        }

        // DEBUG
        if(code == KeyEvent.VK_T) {
            gp.ui.toggleDebugText();
        }
        if(code == KeyEvent.VK_G) {
            gp.toggleDebug();
        }
        if(code == KeyEvent.VK_H) {
            gp.player.life = gp.player.maxLife;
        }


        // changing states
        if(code == KeyEvent.VK_O) {
            gp.setOptionState();
        }
        if(code == KeyEvent.VK_C) {
            gp.setCharacterState();
        }
        if(code == KeyEvent.VK_P){
            gp.setPauseState();
        }
    }

    private void pauseState(int code) {
        if(code == KeyEvent.VK_P){
            gp.setPlayState();
            gp.playSE(gp.music.tikTik); // TIK TIK SOUNDS
        }
    }

    private void dialogueState(int code) {
        if(code == KeyEvent.VK_ENTER) {
            gp.setPlayState();
            gp.playSE(gp.music.tikTik); // TIK TIK SOUNDS
        }
    }
    
    private void characterState(int code) {
        if(code == KeyEvent.VK_C) {
            gp.setPlayState();
        }

        // INVENTORY
        else if(code == KeyEvent.VK_W) {
            if(gp.ui.getSlotRow() != 0) {
                gp.ui.setSlotRow(gp.ui.getSlotRow() - 1);
            }
        }    
        else if(code == KeyEvent.VK_S) {
            if(gp.ui.getSlotRow() != 3) {
                gp.ui.setSlotRow(gp.ui.getSlotRow() + 1);
            }
        }
        else if(code == KeyEvent.VK_A) {
            if(gp.ui.getSlotCol() != 0) {
                gp.ui.setSlotCol(gp.ui.getSlotCol() - 1);
            }
        }
        else if(code == KeyEvent.VK_D) {
            if(gp.ui.getSlotCol() != 4) {
                gp.ui.setSlotCol(gp.ui.getSlotCol() + 1);
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if(code == KeyEvent.VK_D){
            rightPressed = false;
        }
        if(code == KeyEvent.VK_A){
            leftPressed = false;
        }
        if(code == KeyEvent.VK_S){
            downPressed = false;
        }
        if(code == KeyEvent.VK_W){
            upPressed = false;
        }
        if(code == KeyEvent.VK_F){
            shootKeyPressed = false;
        }
    }





    // NOT USED
    @Override
    public void keyTyped(KeyEvent e) {}
}
