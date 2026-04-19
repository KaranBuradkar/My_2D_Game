package src.ui.constants;

import src.utilz.GameConstant;

import java.awt.BasicStroke;

public interface GameStroke {
    BasicStroke BASIC_STROKE_Loading = new BasicStroke(GameConstant.SCALE);
    BasicStroke BASIC_STROKE_Normal = new BasicStroke(4f * GameConstant.TILE_SIZE / 100);
}
