import greenfoot.*;

public class ModeButton3D extends Actor {
    private String mode;
    
    public ModeButton3D(String mode) {
        this.mode = mode;
        updateImage(false);
    }
    
    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            // Stop menu music before starting game
            MainMenu.stopMenuMusic();
            
            if (mode.equals("CAMPAIGN")) {
                Greenfoot.setWorld(new GameWorld("CAMPAIGN", 1));
            } else if (mode.equals("ENDLESS")) {
                Greenfoot.setWorld(new GameWorld("ENDLESS", 1));
            } else if (mode.equals("TIME ATTACK")) {
                Greenfoot.setWorld(new GameWorld("TIME ATTACK", 1));
            } else if (mode.equals("HIGH SCORES")) {
                Greenfoot.setWorld(new HighScoreWorld());
            } else if (mode.equals("EXIT")) {
                Greenfoot.setWorld(new FrontPage());
            }
        }
        
        if (Greenfoot.mouseMoved(this)) {
            updateImage(true);
        } else if (Greenfoot.mouseMoved(null)) {
            updateImage(false);
        }
    }
    
    private void updateImage(boolean hover) {
        int width = mode.equals("TIME ATTACK") ? 260 : 240;
        int height = 60;
        GreenfootImage img = new GreenfootImage(width, height + 8);
        
        // 3D Shadow/depth
        img.setColor(new Color(20, 0, 40));
        img.fillRect(4, 8, width - 4, height - 4);
        
        // Main button color - vibrant gradient effect
        Color topColor, bottomColor;
        if (hover) {
            topColor = new Color(255, 100, 255);
            bottomColor = new Color(180, 0, 255);
        } else {
            topColor = new Color(200, 50, 220);
            bottomColor = new Color(120, 0, 200);
        }
        
        // Create gradient
        for (int y = 0; y < height - 4; y++) {
            float ratio = (float)y / (height - 4);
            int r = (int)(topColor.getRed() + (bottomColor.getRed() - topColor.getRed()) * ratio);
            int g = (int)(topColor.getGreen() + (bottomColor.getGreen() - topColor.getGreen()) * ratio);
            int b = (int)(topColor.getBlue() + (bottomColor.getBlue() - topColor.getBlue()) * ratio);
            img.setColor(new Color(r, g, b));
            img.fillRect(0, y, width - 4, 1);
        }
        
        // Pixel borders for 8-bit look
        img.setColor(new Color(255, 0, 255));
        img.drawRect(0, 0, width - 5, height - 5);
        img.drawRect(1, 1, width - 7, height - 7);
        
        // Highlight on top
        img.setColor(new Color(255, 150, 255, 200));
        img.drawRect(2, 2, width - 9, 2);
        
        // Text with pixelated font style
        img.setFont(new Font("Courier New", 22));
        
        // Text shadow
        img.setColor(new Color(50, 0, 80));
        int textX = mode.equals("EXIT") ? (width/2 - 35) : (mode.equals("HIGH SCORES") ? 25 : (mode.equals("TIME ATTACK") ? 30 : 45));
        img.drawString(mode, textX + 2, height/2 + 10);
        
        // Main text - cyan
        img.setColor(new Color(0, 255, 255));
        img.drawString(mode, textX, height/2 + 8);
        
        setImage(img);
    }
}