import greenfoot.*;

public class Lane extends Actor {
    private Color laneColor;
    private String key;
    
    public Lane(Color color, String key) {
        this.laneColor = color;
        this.key = key;
        createImage();
    }
    
    private void createImage() {
        GreenfootImage img = new GreenfootImage(80, 500);
        
        // Gradient background for 3D effect
        for (int x = 0; x < 80; x++) {
            float ratio = (float)x / 80;
            int alpha = (int)(30 + (ratio * 40));
            img.setColor(new Color(laneColor.getRed(), laneColor.getGreen(), laneColor.getBlue(), alpha));
            img.fillRect(x, 0, 1, 500);
        }
        
        // Pixel borders
        img.setColor(new Color(laneColor.getRed(), laneColor.getGreen(), laneColor.getBlue(), 200));
        img.drawRect(0, 0, 79, 499);
        img.drawRect(1, 1, 77, 497);
        img.drawRect(2, 2, 75, 495);
        
        // Inner glow
        img.setColor(new Color(255, 255, 255, 40));
        img.fillRect(5, 5, 10, 490);
        
        // Draw key label with 3D effect
        img.setFont(new Font("Courier New",32));
        
        // Shadow
        img.setColor(new Color(0, 0, 0, 180));
        img.drawString(key, 26, 482);
        
        // Main text
        img.setColor(Color.WHITE);
        img.drawString(key, 24, 480);
        
        // Highlight
        img.setColor(new Color(255, 255, 255, 150));
        img.drawString(key, 23, 479);
        
        setImage(img);
    }
}