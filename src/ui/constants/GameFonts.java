package src.ui.constants;

import src.utilz.GameConstant;

import java.awt.Font;

public interface GameFonts {
    Font arial_bold_title = new Font("arial", Font.BOLD, (GameConstant.TILE_SIZE * 6) / GameConstant.SCALE);
    Font FONT_ARIAL_Loading = new Font("arial", Font.BOLD, (int) ((GameConstant.TILE_SIZE * 4.3f) / GameConstant.SCALE));
    Font FONT_ARIAL_Option = new Font("arial", Font.BOLD, (GameConstant.TILE_SIZE * 2) / GameConstant.SCALE);
    Font ARIAL_30 = new Font("arial", Font.BOLD, GameConstant.TILE_SIZE * 2 / 3);
    Font ARIAL_PLAIN_NORMAL = new Font("arial", Font.PLAIN, GameConstant.TILE_SIZE / 5);
}
