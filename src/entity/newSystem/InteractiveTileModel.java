package src.entity.newSystem;

import java.awt.Color;
import java.awt.image.BufferedImage;

public record InteractiveTileModel (
        BufferedImage sprite,
        Color particleColor,
        int particleSize,
        int particleSpeed,
        int particleMaxLife) {

}
