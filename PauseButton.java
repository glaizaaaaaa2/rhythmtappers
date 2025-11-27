import greenfoot.*;

public class PauseButton extends Actor {
    private String action;
    
    public PauseButton(String action) {
        this.action = action;
        updateImage(false);
    }
    
    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            GameWorld world = (GameWorld) getWorld();
            
            if (action.equals("RESUME")) {
                world.resumeGame();
            } else if (action.equals("RESTART")) {
                world.stopMusic();
                world.restartGame();
            } 
             else if (action.equals("MAIN MENU")) {
                world.stopMusic();
                Greenfoot.setWorld(new MainMenu());
            } else if (action.equals("EXIT GAME")) {
                world.stopMusic();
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
        GreenfootImage img = new GreenfootImage(220, 50);
        
        if (hover) {
            img.setColor(new Color(255, 200, 100));
        } else {
            img.setColor(new Color(100, 150, 200));
        }
        img.fillRect(0, 0, 220, 50);
        
        img.setColor(Color.WHITE);
        img.drawRect(0, 0, 219, 49);
        
        img.setFont(new Font("Arial", 22));
        int textX = action.equals("RESUME") ? 50 : (action.equals("RESTART") ? 40 : (action.equals("MAIN MENU") ? 25 : 25));
        img.drawString(action, textX, 33);
        
        setImage(img);
    }
}