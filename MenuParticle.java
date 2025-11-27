import greenfoot.*;

public class MenuParticle extends Actor {
    private int life;
    private int speedX;
    private int speedY;
    private Color color;
    
    public MenuParticle() {
        life = Greenfoot.getRandomNumber(100) + 100;
        speedX = Greenfoot.getRandomNumber(3) - 1;
        speedY = Greenfoot.getRandomNumber(2) + 1;
        
        // Random color from purple/pink/blue palette
        int choice = Greenfoot.getRandomNumber(4);
        if (choice == 0) {
            color = new Color(255, 0, 255); // Magenta
        } else if (choice == 1) {
            color = new Color(180, 0, 255); // Purple
        } else if (choice == 2) {
            color = new Color(0, 200, 255); // Cyan
        } else {
            color = new Color(255, 100, 200); // Pink
        }
        
        createImage();
    }
    
    private void createImage() {
        int size = Greenfoot.getRandomNumber(4) + 3;
        GreenfootImage img = new GreenfootImage(size, size);
        img.setColor(color);
        img.fillRect(0, 0, size, size);
        setImage(img);
    }
    
    public void act() {
        setLocation(getX() + speedX, getY() + speedY);
        life--;
        
        // Fade out
        if (life < 50) {
            GreenfootImage img = getImage();
            img.setTransparency(life * 5);
        }
        
        // Remove when dead or out of bounds
        if (life <= 0 || getY() > 610) {
            getWorld().removeObject(this);
        }
    }
}