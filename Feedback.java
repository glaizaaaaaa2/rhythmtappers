import greenfoot.*;

public class Feedback extends Actor {
    private int timer;
    
    public Feedback(String text, Color color) {
        timer = 0;
        GreenfootImage img = new GreenfootImage(text, 30, color, new Color(0, 0, 0, 0));
        setImage(img);
    }
    
    public void act() {
        timer++;
        setLocation(getX(), getY() - 2);
        
        GreenfootImage img = getImage();
        int transparency = 255 - (timer * 8);
        if (transparency < 0) transparency = 0;
        img.setTransparency(transparency);
        
        if (timer >= 30) {
            getWorld().removeObject(this);
        }
    }
}