import greenfoot.*;

public class LevelCompleteButton extends Actor {
    private String action;
    private int score;
    private int level;
    private String gameMode;
    
    public LevelCompleteButton(String action, int score, int level, String gameMode) {
        this.action = action;
        this.score = score;
        this.level = level;
        this.gameMode = gameMode;
        updateImage(false);
    }
    
    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            // Stop level complete music
            LevelCompleteWorld world = (LevelCompleteWorld) getWorld();
            if (world != null) {
                world.stopMusic();
            }
            
            if (action.equals("CONTINUE")) {
                // Go to next level
                Greenfoot.setWorld(new GameWorld(gameMode, level + 1, score));
            } else if (action.equals("RESTART")) {
                // Restart from level 1
                Greenfoot.setWorld(new GameWorld(gameMode, 1));
            } else if (action.equals("QUIT")) {
                // Save score and go to main menu
                MainMenu.setHighScore(score);
                Greenfoot.setWorld(new MainMenu());
            }
        }
        
        if (Greenfoot.mouseMoved(this)) {
            updateImage(true);
        } else if (Greenfoot.mouseMoved(null)) {
            updateImage(false);
        }
    }
    
    private void updateImage(boolean hover) {
        int width = 240;
        int height = 55;
        GreenfootImage img = new GreenfootImage(width, height + 8);
        
        // 3D Shadow
        img.setColor(new Color(20, 0, 40));
        img.fillRect(4, 8, width - 4, height - 4);
        
        // Button colors based on action
        Color topColor, bottomColor;
        if (action.equals("CONTINUE")) {
            if (hover) {
                topColor = new Color(100, 255, 150);
                bottomColor = new Color(50, 200, 100);
            } else {
                topColor = new Color(80, 220, 130);
                bottomColor = new Color(30, 180, 80);
            }
        } else if (action.equals("RESTART")) {
            if (hover) {
                topColor = new Color(255, 200, 100);
                bottomColor = new Color(220, 140, 50);
            } else {
                topColor = new Color(230, 170, 80);
                bottomColor = new Color(190, 120, 30);
            }
        } else { // QUIT
            if (hover) {
                topColor = new Color(255, 120, 120);
                bottomColor = new Color(220, 50, 50);
            } else {
                topColor = new Color(230, 100, 100);
                bottomColor = new Color(190, 30, 30);
            }
        }
        
        // Gradient
        for (int y = 0; y < height - 4; y++) {
            float ratio = (float)y / (height - 4);
            int r = (int)(topColor.getRed() + (bottomColor.getRed() - topColor.getRed()) * ratio);
            int g = (int)(topColor.getGreen() + (bottomColor.getGreen() - topColor.getGreen()) * ratio);
            int b = (int)(topColor.getBlue() + (bottomColor.getBlue() - topColor.getBlue()) * ratio);
            img.setColor(new Color(r, g, b));
            img.fillRect(0, y, width - 4, 1);
        }
        
        // Borders
        img.setColor(Color.WHITE);
        img.drawRect(0, 0, width - 5, height - 5);
        img.drawRect(1, 1, width - 7, height - 7);
        
        // Top highlight
        img.setColor(new Color(255, 255, 255, 180));
        img.fillRect(4, 3, width - 16, 2);
        
        // Text
        img.setFont(new Font("Courier New", 24));
        int textX = action.equals("CONTINUE") ? 50 : (action.equals("RESTART") ? 60 : 85);
        
        // Shadow
        img.setColor(new Color(0, 0, 0, 200));
        img.drawString(action, textX + 2, height/2 + 10);
        
        // Main text
        img.setColor(Color.WHITE);
        img.drawString(action, textX, height/2 + 8);
        
        setImage(img);
    }
}