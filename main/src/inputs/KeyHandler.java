package main.src.inputs;

import java.awt.event.*;

import main.src.main.GamePanel;
import main.src.utilz.Constants;

public class KeyHandler implements KeyListener
{
    public boolean upPressed, downPressed, leftPressed, rightPressed, enterPressed, shootKeyPressed; 
    public boolean showDebugText = false;
    GamePanel gp;

    public void setValue(GamePanel gp) {
        this.gp = gp;
    }

    @Override
    public void keyPressed(KeyEvent e) 
    {
        int code = e.getKeyCode();

        // TITLE STATE
        if(gp.gameState == Constants.titleState) {
            titleState(code);
        }
        // PLAY STATE
        else if(gp.gameState == Constants.playState) {
            playState(code);
        }
        // PAUSE STATE
        else if(gp.gameState == Constants.pauseState) {
            pauseState(code);
        }
        // DIALOGUE STATE
        else if(gp.gameState == Constants.dialogueState){
            dialogueState(code);
        }
        else if(gp.gameState == Constants.characterState) {
            characterState(code);
        }
        // OPTION SATATE
        else if(gp.gameState == Constants.optionState) {
            optionState(code);
        }
    }

    private void optionState(int code) {
        if(code == KeyEvent.VK_O) {
            gp.gameState = Constants.playState;
            gp.playSE(gp.se.tiktik);
        }
        else if(code == KeyEvent.VK_ENTER) {
            enterPressed = true;
        }

        int maxCommandNum = 0;

        switch (gp.ui.subState) {
            case 0: maxCommandNum = 4; break;
            case 1: maxCommandNum = 0; break;
            case 2: maxCommandNum = 1; break;
        }

        if(code == KeyEvent.VK_W) {
            gp.ui.commandNum--;
            if(gp.ui.commandNum < 0) {
                gp.ui.commandNum = maxCommandNum;
                gp.playSE(gp.music.tiktik); // TIK TIK SOUNDS
            }
        }
        else if(code == KeyEvent.VK_S) {
            gp.ui.commandNum++;
            if(gp.ui.commandNum > maxCommandNum) {
                gp.ui.commandNum = 0;
                gp.playSE(gp.music.tiktik); // TIK TIK SOUNDS
            }
        }

        if(code == KeyEvent.VK_A) {
            // MUSIC
            if(gp.ui.subState == 0) {
                if(gp.ui.commandNum == 0 && gp.music.getVolumeScale() > 0) {
                    gp.music.setVolumeScale(gp.music.getVolumeScale()-1);
                    gp.music.checkVolume();
                    gp.playSE(gp.music.tiktik); // TIK TIK SOUNDS
                }

                if(gp.ui.commandNum == 1 && gp.se.getVolumeScale() > 0) {
                    gp.se.setVolumeScale(gp.se.getVolumeScale()-1);
                    gp.playSE(gp.music.tiktik); // TIK TIK SOUNDS
                }
            }
        }
        if(code == KeyEvent.VK_D) {
            gp.playSE(gp.se.Attack);
            // MUSIC
            if(gp.ui.subState == 0) {
                if(gp.ui.commandNum == 0 && gp.music.getVolumeScale() < 5) {
                    gp.music.setVolumeScale(gp.music.getVolumeScale()+1);
                    gp.music.checkVolume();
                    gp.playSE(gp.music.tiktik); // TIK TIK SOUNDS
                }

                // SE
                if(gp.ui.commandNum == 1 && gp.se.getVolumeScale() < 5) {
                    gp.se.setVolumeScale(gp.se.getVolumeScale()+1);
                    gp.playSE(gp.music.tiktik); // TIK TIK SOUNDS
                }
            }
        }
    }

    private void titleState(int code) {

        if(code == KeyEvent.VK_W){
            gp.ui.commandNum--;
            if(gp.ui.commandNum < 0) {
                gp.ui.commandNum = 2;
            }
            gp.playSE(gp.music.tiktik); // TIK TIK SOUNDS
        }
        else if(code == KeyEvent.VK_S){
            gp.ui.commandNum++;
            if(gp.ui.commandNum > 2) {
                gp.ui.commandNum = 0;
            }
            gp.playSE(gp.music.tiktik); // TIK TIK SOUNDS
        }
        if(code == KeyEvent.VK_ENTER) {
            gp.playSE(gp.music.tiktik); // TIK TIK SOUNDS
            gp.playMusic(gp.music.melody); // TIK TIK SOUNDS

            if(gp.ui.commandNum == 0) {
                gp.gameState = Constants.playState;
            }
            else if(gp.ui.commandNum == 1) {
                // ADD LATER
            }
            else if(gp.ui.commandNum == 2) {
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
        

        // DEBUG...
        if(code == KeyEvent.VK_T) {
            if(showDebugText == false) {
                showDebugText = true;
            } else if(showDebugText == true) {
                showDebugText = false;
            }
        }
        if(code == KeyEvent.VK_R) {
            gp.tileM.loadMap(gp.tileM.defaultMap, gp.currentMapNum);
        }
        if(code == KeyEvent.VK_E) {
            System.exit(0);
        }


        // changing states..
        if(code == KeyEvent.VK_O) {
            gp.gameState = Constants.optionState;
        }
        if(code == KeyEvent.VK_C) {
            gp.gameState = Constants.characterState;
        }
        if(code == KeyEvent.VK_P){
            gp.gameState = Constants.pauseState;
        }
    }

    private void pauseState(int code) {
        if(code == KeyEvent.VK_P){
            gp.gameState = Constants.playState;
            gp.playSE(gp.music.tiktik); // TIK TIK SOUNDS        
        }
    }

    private void dialogueState(int code) {
        if(code == KeyEvent.VK_ENTER) {
            gp.gameState = Constants.playState;
            gp.playSE(gp.music.tiktik); // TIK TIK SOUNDS        
        }
    }
    
    private void characterState(int code) {
        if(code == KeyEvent.VK_C) {
            gp.gameState = Constants.playState;
        }

        // INVENTORY
        else if(code == KeyEvent.VK_W) {
            if(gp.ui.slotRow != 0) {
                gp.ui.slotRow--;
            }
        }    
        else if(code == KeyEvent.VK_S) {
            if(gp.ui.slotRow != 3) {
                gp.ui.slotRow++;
            }
        }
        else if(code == KeyEvent.VK_A) {
            if(gp.ui.slotCol != 0) {
                gp.ui.slotCol--;
            }
        }
        else if(code == KeyEvent.VK_D) {
            if(gp.ui.slotCol != 4) {
                gp.ui.slotCol++;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) 
    {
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
