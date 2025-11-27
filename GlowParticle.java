import greenfoot.*;

public class GlowParticle extends Actor {
    private int life = 30;
    private int maxLife = 30;
    
    public GlowParticle() {
        setImage(new GreenfootImage(4, 4));
        GreenfootImage img = getImage();
        img.setColor(new Color(255, 200, 255, 150)); // Softer pink color
        img.fill();
    }
    
    public void act() {
        life--;
        if (life <= 0) {
            getWorld().removeObject(this);
            return;
        }
        
        // Fade out with safe alpha values
        int alpha = (int)((life / (float)maxLife) * 150);
        alpha = Math.max(0, Math.min(255, alpha)); // Clamp alpha
        
        GreenfootImage img = getImage();
        img.clear();
        img.setColor(new Color(255, 200, 255, alpha)); // Softer pink color
        img.fill();
        
        // Float upward
        setLocation(getX(), getY() - 1);
    }
}