import greenfoot.*;

public class GameOverHomeButton extends Actor {
    
    public GameOverHomeButton() {
        updateImage(false);
    }
    
    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            GameOverWorld world = (GameOverWorld) getWorld();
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
        int size = 70;
        GreenfootImage img = new GreenfootImage(size + 6, size + 6);
        
        // Shadow
        img.setColor(new Color(20, 0, 40));
        img.fillOval(4, 6, size, size);
        
        // Circle background
        Color bgColor = hover ? new Color(100, 255, 150) : new Color(80, 220, 130);
        img.setColor(bgColor);
        img.fillOval(0, 0, size, size);
        
        // Border
        img.setColor(Color.WHITE);
        img.drawOval(0, 0, size - 1, size - 1);
        img.drawOval(1, 1, size - 3, size - 3);
        
        // Draw house icon (pixel art)
        img.setColor(Color.WHITE);
        // Roof
        int centerX = size / 2;
        int centerY = size / 2;
        img.fillRect(centerX - 15, centerY - 10, 30, 3);
        img.fillRect(centerX - 12, centerY - 13, 24, 3);
        img.fillRect(centerX - 9, centerY - 16, 18, 3);
        img.fillRect(centerX - 6, centerY - 19, 12, 3);
        
        // House body
        img.fillRect(centerX - 12, centerY - 7, 24, 20);
        
        // Door
        img.setColor(bgColor);
        img.fillRect(centerX - 5, centerY + 3, 10, 10);
        
        setImage(img);
    }
}