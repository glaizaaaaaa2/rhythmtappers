import greenfoot.*;

public class LivesDisplay extends Actor {
    private int lives;
    
    public LivesDisplay(int lives) {
        this.lives = lives;
        updateImage();
    }
    
    public void updateLives(int newLives) {
        lives = newLives;
        updateImage();
    }
    
    private void updateImage() {
        GreenfootImage img = new GreenfootImage(120, 35);
        img.setColor(new Color(0, 0, 0, 0));
        img.fill();
        
        // Draw 3 hearts (full or empty based on lives)
        for (int i = 0; i < 3; i++) {
            int x = i * 40;
            boolean isFilled = i < lives;
            drawHeart(img, x, 0, isFilled);
        }
        
        setImage(img);
    }
    
    private void drawHeart(GreenfootImage img, int x, int y, boolean filled) {
        // 8-bit pixelated heart
        int[][] heartShape = {
            {0, 1, 1, 0, 1, 1, 0},
            {1, 1, 1, 1, 1, 1, 1},
            {1, 1, 1, 1, 1, 1, 1},
            {1, 1, 1, 1, 1, 1, 1},
            {0, 1, 1, 1, 1, 1, 0},
            {0, 0, 1, 1, 1, 0, 0},
            {0, 0, 0, 1, 0, 0, 0}
        };
        
        int pixelSize = 4;
        
        for (int row = 0; row < heartShape.length; row++) {
            for (int col = 0; col < heartShape[row].length; col++) {
                if (heartShape[row][col] == 1) {
                    int px = x + col * pixelSize;
                    int py = y + row * pixelSize;
                    
                    if (filled) {
                        // Shadow
                        img.setColor(new Color(100, 0, 50));
                        img.fillRect(px + 1, py + 1, pixelSize, pixelSize);
                        
                        // Main heart - red gradient
                        if (row < 3) {
                            img.setColor(new Color(255, 50, 100));
                        } else {
                            img.setColor(new Color(220, 0, 50));
                        }
                        img.fillRect(px, py, pixelSize, pixelSize);
                        
                        // Highlight on top
                        if (row < 2 && col > 1 && col < 5) {
                            img.setColor(new Color(255, 150, 180, 200));
                            img.fillRect(px, py, pixelSize - 1, pixelSize - 1);
                        }
                        
                        // Border
                        img.setColor(new Color(180, 0, 40));
                        img.drawRect(px, py, pixelSize - 1, pixelSize - 1);
                    } else {
                        // Empty heart - gray outline
                        img.setColor(new Color(80, 80, 80));
                        img.fillRect(px, py, pixelSize, pixelSize);
                        
                        img.setColor(new Color(50, 50, 50));
                        img.drawRect(px, py, pixelSize - 1, pixelSize - 1);
                    }
                }
            }
        }
    }
}