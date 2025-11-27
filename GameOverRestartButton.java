import greenfoot.*;

public class GameOverRestartButton extends Actor {
    
    public GameOverRestartButton() {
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
        Color bgColor = hover ? new Color(255, 200, 100) : new Color(230, 170, 80);
        img.setColor(bgColor);
        img.fillOval(0, 0, size, size);
        
        // Border
        img.setColor(Color.WHITE);
        img.drawOval(0, 0, size - 1, size - 1);
        img.drawOval(1, 1, size - 3, size - 3);
        
        // Draw restart icon (circular arrow)
        img.setColor(Color.WHITE);
        int centerX = size / 2;
        int centerY = size / 2;
        
        // Circular arrow (approximated with rectangles)
        img.fillRect(centerX - 15, centerY - 15, 3, 15);
        img.fillRect(centerX - 15, centerY - 15, 15, 3);
        img.fillRect(centerX + 9, centerY - 15, 3, 15);
        img.fillRect(centerX - 3, centerY - 15, 15, 3);
        
        img.fillRect(centerX - 15, centerY + 9, 3, 6);
        img.fillRect(centerX - 15, centerY + 12, 15, 3);
        img.fillRect(centerX + 9, centerY, 3, 15);
        img.fillRect(centerX - 3, centerY + 12, 15, 3);
        
        // Arrow head
        img.fillRect(centerX + 9, centerY - 20, 6, 3);
        img.fillRect(centerX + 12, centerY - 17, 3, 3);
        
        setImage(img);
    }
}