import greenfoot.*;

public class BackToFrontButton extends Actor {
    
    public BackToFrontButton() {
        updateImage(false);
    }
    
    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            Greenfoot.setWorld(new FrontPage());
        }
        
        if (Greenfoot.mouseMoved(this)) {
            updateImage(true);
        } else if (Greenfoot.mouseMoved(null)) {
            updateImage(false);
        }
    }
    
    private void updateImage(boolean hover) {
        int width = 180;
        int height = 55;
        GreenfootImage img = new GreenfootImage(width, height + 8);
        
        // 3D Shadow
        img.setColor(new Color(20, 0, 40));
        img.fillRect(4, 8, width - 4, height - 4);
        
        // Gradient button
        Color topColor, bottomColor;
        if (hover) {
            topColor = new Color(255, 150, 100);
            bottomColor = new Color(220, 80, 50);
        } else {
            topColor = new Color(230, 130, 80);
            bottomColor = new Color(190, 60, 30);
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
        img.setColor(new Color(255, 100, 50));
        img.drawRect(0, 0, width - 5, height - 5);
        img.drawRect(1, 1, width - 7, height - 7);
        
        // Highlight
        img.setColor(new Color(255, 200, 150, 200));
        img.fillRect(4, 3, width - 16, 2);
        
        // Text
        img.setFont(new Font("Courier New", 22));
        img.setColor(new Color(80, 0, 0));
        img.drawString("< BACK", 40, height/2 + 10);
        
        img.setColor(Color.WHITE);
        img.drawString("< BACK", 38, height/2 + 8);
        
        setImage(img);
    }
}