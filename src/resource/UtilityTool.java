package src.resource;

import src.utilz.CustomLogging;

import javax.imageio.ImageIO;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public final class UtilityTool {

    private final CustomLogging log = CustomLogging.instance(this.getClass().getName());
    private static UtilityTool utilityTool = null;

    private UtilityTool() {}

    public static UtilityTool instance() {
        if (utilityTool != null) return utilityTool;

        utilityTool = new UtilityTool();
        return utilityTool;
    }

    public BufferedImage scaleImage(BufferedImage original, int width, int height) {

        BufferedImage scaledImage = new BufferedImage(width, height, original.getType());
        Graphics2D g2 = scaledImage.createGraphics();
        g2.drawImage(original, 0, 0, width, height, null);
        g2.dispose();

        return scaledImage;
    }

    public BufferedImage partImage(BufferedImage original, int x1, int y1, int xWidth, int yHeight, int width, int height) {

        if (original == null) {
            log.warn("Empty image passed");
            return null;
        }

        BufferedImage imagePart = original.getSubimage(x1, y1, xWidth, yHeight);
        return scaleImage(imagePart, width, height);
    }

    public BufferedImage setUp(String imagePath, int width, int height) {
        BufferedImage image = readImage(imagePath);
        if (image != null) image = this.scaleImage(image, width, height);
        return image;
    }

    public BufferedImage setUp(String imagePath, int x1, int y1, int xWidth, int yHeight, int width, int height) {
        BufferedImage image = readImage(imagePath);
        if (image != null) {
            image = image.getSubimage(x1, y1, xWidth, yHeight);
            image = this.scaleImage(image, width, height);
        }
        return image;
    }

    public BufferedImage readImage(String imagePath) {
        if (imagePath.isBlank()) {
            log.warn("Image path is blank");
            return null;
        }

        BufferedImage image = null;
        try(InputStream imageStream = getClass().getResourceAsStream(imagePath+".png")){
            if (imageStream == null) {
                log.warn("Sprite image not found at " + imagePath+".png");
            }
            else {
                image = ImageIO.read(imageStream);
            }
        } catch (IOException e) {
            log.error("error to read resource at " + imagePath+".png");
            log.error(e.getMessage());
        }
        return image;
    }

    public BufferedImage[] readSpriteSheet(String sheetPath, int oriWidth, int oriHeight, int entityWidth, int entityHeight) {
        BufferedImage sheet = this.readImage(sheetPath);

        if (sheet == null) {
            log.error("Sprite sheet not found for "+sheetPath+".png");
            return null;
        }
        int col = sheet.getWidth() / oriWidth;
        int row = sheet.getHeight() / oriHeight;

        BufferedImage[] sprits = new BufferedImage[col * row];
        int pointer = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                sprits[pointer++] = this.partImage(
                        sheet,
                        j * oriWidth, i * oriHeight,
                        oriWidth, oriHeight,
                        entityWidth, entityHeight
                );
            }
        }
        return sprits;
    }
}
