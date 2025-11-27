import greenfoot.*;

public class PlayButton3D extends Actor {
    
    public PlayButton3D() {
        updateImage(false);
    }
    
    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            // Stop front page music
            FrontPage world = (FrontPage) getWorld();
            if (world != null) {
                world.stopped();
            }
            Greenfoot.setWorld(new MainMenu());
        }
        
        if (Greenfoot.mouseMoved(this)) {
            updateImage(true);
        } else if (Greenfoot.mouseMoved(null)) {
            updateImage(false);
        }
    }
    
    private void updateImage(boolean hover) {
        int width = 240;
        int height = 80;
        GreenfootImage img = new GreenfootImage(width, height + 10);
        
        // 3D Shadow - deeper for more dramatic effect
        img.setColor(new Color(20, 0, 40));
        img.fillRect(6, 10, width - 6, height - 6);
        
        // Main button with gradient
        Color topColor, bottomColor;
        if (hover) {
            topColor = new Color(255, 100, 255);
            bottomColor = new Color(200, 0, 255);
        } else {
            topColor = new Color(220, 50, 255);
            bottomColor = new Color(150, 0, 220);
        }
        
        // Create vibrant gradient
        for (int y = 0; y < height - 6; y++) {
            float ratio = (float)y / (height - 6);
            int r = (int)(topColor.getRed() + (bottomColor.getRed() - topColor.getRed()) * ratio);
            int g = (int)(topColor.getGreen() + (bottomColor.getGreen() - topColor.getGreen()) * ratio);
            int b = (int)(topColor.getBlue() + (bottomColor.getBlue() - topColor.getBlue()) * ratio);
            img.setColor(new Color(r, g, b));
            img.fillRect(0, y, width - 6, 1);
        }
        
        // Multiple pixel borders for depth
        img.setColor(new Color(255, 0, 255));
        img.drawRect(0, 0, width - 7, height - 7);
        img.drawRect(1, 1, width - 9, height - 9);
        img.drawRect(2, 2, width - 11, height - 11);
        
        // Top highlight
        img.setColor(new Color(255, 200, 255, 220));
        img.fillRect(4, 4, width - 18, 3);
        
        // Corner pixels for 8-bit style
        img.setColor(new Color(0, 255, 255));
        img.fillRect(3, 3, 8, 8);
        img.fillRect(width - 17, 3, 8, 8);
        
        // Text with shadow
        img.setFont(new Font("Courier New",48));
        
        // Triple shadow for extreme depth
        img.setColor(new Color(50, 0, 80));
        img.drawString("PLAY", 67, height/2 + 20);
        img.setColor(new Color(80, 0, 120));
        img.drawString("PLAY", 65, height/2 + 18);
        
        // Main text - cyan
        img.setColor(new Color(0, 255, 255));
        img.drawString("PLAY", 63, height/2 + 16);
        
        // Highlight
        img.setColor(new Color(200, 255, 255, 150));
        img.drawString("PLAY", 61, height/2 + 14);
        
        setImage(img);
    }
}