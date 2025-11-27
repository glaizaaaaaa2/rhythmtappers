import greenfoot.*;

public class ReturnButton3D extends Actor {
    
    public ReturnButton3D() {
        updateImage(false);
    }
    
    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            // Stop any background music that might be playing
            World currentWorld = getWorld();
            if (currentWorld != null) {
                currentWorld.stopped();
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
        int height = 60;
        GreenfootImage img = new GreenfootImage(width, height + 8);
        
        // 3D Shadow
        img.setColor(new Color(20, 0, 40));
        img.fillRect(4, 8, width - 4, height - 4);
        
        // Gradient button
        Color topColor, bottomColor;
        if (hover) {
            topColor = new Color(100, 255, 200);
            bottomColor = new Color(0, 200, 150);
        } else {
            topColor = new Color(80, 220, 180);
            bottomColor = new Color(0, 150, 120);
        }
        
        for (int y = 0; y < height - 4; y++) {
            float ratio = (float)y / (height - 4);
            int r = (int)(topColor.getRed() + (bottomColor.getRed() - topColor.getRed()) * ratio);
            int g = (int)(topColor.getGreen() + (bottomColor.getGreen() - topColor.getGreen()) * ratio);
            int b = (int)(topColor.getBlue() + (bottomColor.getBlue() - topColor.getBlue()) * ratio);
            img.setColor(new Color(r, g, b));
            img.fillRect(0, y, width - 4, 1);
        }
        
        // Borders
        img.setColor(new Color(0, 255, 200));
        img.drawRect(0, 0, width - 5, height - 5);
        img.drawRect(1, 1, width - 7, height - 7);
        
        // Highlight
        img.setColor(new Color(150, 255, 220, 200));
        img.drawRect(2, 2, width - 9, 2);
        
        // Text
        img.setFont(new Font("Courier New",24));
        img.setColor(new Color(0, 50, 40));
        img.drawString("MAIN MENU", 42, height/2 + 10);
        
        img.setColor(Color.WHITE);
        img.drawString("MAIN MENU", 40, height/2 + 8);
        
        setImage(img);
    }
}