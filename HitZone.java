import greenfoot.*;

public class HitZone extends Actor {
    private Color zoneColor;
    
    public HitZone(Color color) {
        this.zoneColor = color;
        createImage();
    }
    
    private void createImage() {
        GreenfootImage img = new GreenfootImage(80, 45);
        
        // 3D shadow
        img.setColor(new Color(0, 0, 0, 120));
        img.fillRect(3, 5, 77, 40);
        
        // Gradient for 3D effect
        for (int y = 0; y < 40; y++) {
            float ratio = (float)y / 40;
            int alpha = (int)(180 - (ratio * 60));
            img.setColor(new Color(zoneColor.getRed(), zoneColor.getGreen(), zoneColor.getBlue(), alpha));
            img.fillRect(0, y, 80, 1);
        }
        
        // Top highlight
        img.setColor(new Color(255, 255, 255, 200));
        img.fillRect(5, 2, 70, 3);
        
        // Pixel borders
        img.setColor(new Color(255, 255, 255, 220));
        img.drawRect(0, 0, 79, 39);
        img.drawRect(1, 1, 77, 37);
        
        // Inner glow
        img.setColor(new Color(zoneColor.getRed(), zoneColor.getGreen(), zoneColor.getBlue(), 250));
        img.drawRect(2, 2, 75, 35);
        
        setImage(img);
    }
}