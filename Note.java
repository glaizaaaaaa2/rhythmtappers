import greenfoot.*;

public class Note extends Actor {
    private int speed;
    private boolean hit;
    
    public Note(int speed) {
        this.speed = speed;
        this.hit = false;
        createImage();
    }
    
    private void createImage() {
        GreenfootImage img = new GreenfootImage(70, 30);
        
        // 3D Shadow
        img.setColor(new Color(80, 40, 0));
        img.fillOval(4, 6, 66, 24);
        
        // Main note body with gradient
        for (int y = 0; y < 24; y++) {
            float ratio = (float)y / 24;
            int r = (int)(255 - (ratio * 55));
            int g = (int)(220 - (ratio * 70));
            int b = (int)(50 + (ratio * 20));
            img.setColor(new Color(r, g, b));
            img.fillOval(0, y, 66, 2);
        }
        
        // Top highlight
        img.setColor(new Color(255, 255, 150, 200));
        img.fillOval(8, 2, 40, 8);
        
        // Pixel borders for 8-bit style
        img.setColor(new Color(255, 200, 0));
        img.drawOval(0, 0, 65, 23);
        img.drawOval(1, 1, 63, 21);
        
        // Inner glow
        img.setColor(new Color(255, 255, 100, 150));
        img.drawOval(10, 6, 45, 11);
        
        setImage(img);
    }
    
    public void act() {
        // Check if game is paused
        GameWorld world = (GameWorld) getWorld();
        if (world != null && world.isPaused()) {
            return; // Don't move if paused
        }
        
        setLocation(getX(), getY() + speed);
        
        // Check if note is in hit zone
        int laneX = getX();
        String key = getKeyForLane(laneX);
        
        if (key != null && Greenfoot.isKeyDown(key) && !hit) {
            checkHit();
        }
        
        // Remove if hit (missed notes handled by GameWorld)
        if (hit && getWorld() != null) {
            getWorld().removeObject(this);
        }
    }
    
    private String getKeyForLane(int x) {
        if (x >= 30 && x <= 70) return "a";
        if (x >= 130 && x <= 170) return "s";
        if (x >= 230 && x <= 270) return "k";
        if (x >= 330 && x <= 370) return "l";
        return null;
    }
    
    private void checkHit() {
        int y = getY();
        GameWorld world = (GameWorld) getWorld();
        
        if (world == null) return; // Safety check
        
        if (y >= 530 && y <= 570) {
            // Perfect hit
            world.addScore("PERFECT");
            showFeedback("PERFECT!", Color.GREEN);
            hit = true;
        } else if (y >= 510 && y <= 590) {
            // Good hit
            world.addScore("GOOD");
            showFeedback("GOOD", Color.YELLOW);
            hit = true;
        }
    }
    
    private void showFeedback(String text, Color color) {
        Feedback fb = new Feedback(text, color);
        getWorld().addObject(fb, getX(), 500);
    }
}