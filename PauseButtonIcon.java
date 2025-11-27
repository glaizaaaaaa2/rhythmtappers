import greenfoot.*;

public class PauseButtonIcon extends Actor {
    
    public PauseButtonIcon() {
        updateImage(false);
    }
    
    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            GameWorld world = (GameWorld) getWorld();
            if (world != null) {
                world.pauseGame();
            }
        }
        
        if (Greenfoot.mouseMoved(this)) {
            updateImage(true);
        } else if (Greenfoot.mouseMoved(null)) {
            updateImage(false);
        }
    }
    
    private void updateImage(boolean hover) {
        GreenfootImage img = new GreenfootImage(50, 50);
        
        // Background
        if (hover) {
            img.setColor(new Color(255, 200, 100, 200));
        } else {
            img.setColor(new Color(150, 150, 150, 150));
        }
        img.fillOval(0, 0, 50, 50);
        
        // Border
        img.setColor(Color.WHITE);
        img.drawOval(0, 0, 49, 49);
        
        // Pause symbol (two vertical bars)
        img.setColor(Color.WHITE);
        img.fillRect(15, 12, 8, 26);
        img.fillRect(27, 12, 8, 26);
        
        setImage(img);
    }
}