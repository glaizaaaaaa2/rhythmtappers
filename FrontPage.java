import greenfoot.*;

public class FrontPage extends World {
    private PlayButton3D playButton;
    private int particleTimer = 0;
    private GreenfootSound frontMusic;
    
    public FrontPage() {
        super(400, 600, 1);
        frontMusic = new GreenfootSound("MainMenu.mp3");
        prepare();
        playFrontMusic();
    }
    
    public void act() {
        // Spawn particles continuously
        particleTimer++;
        if (particleTimer >= 18) {
            spawnParticle();
            particleTimer = 0;
        }
    }
    
    private void spawnParticle() {
        int x = Greenfoot.getRandomNumber(400);
        int y = Greenfoot.getRandomNumber(600);
        addObject(new MenuParticle(), x, y);
    }
    
    private void prepare() {
        GreenfootImage bg = getBackground();
        
        // 8-bit gradient background - vibrant purple/blue
        for (int y = 0; y < 600; y++) {
            int purple = 80 + (int)(y * 0.12);
            int blue = 30 + (int)(y * 0.15);
            bg.setColor(new Color(purple, 20, blue));
            bg.fillRect(0, y, 400, 1);
        }
        
        // Pixelated stars background
        bg.setColor(new Color(255, 255, 255, 120));
        for (int i = 0; i < 70; i++) {
            int x = Greenfoot.getRandomNumber(400);
            int y = Greenfoot.getRandomNumber(600);
            int size = Greenfoot.getRandomNumber(4) + 2;
            bg.fillRect(x, y, size, size);
        }
        
        // Large pixel art style title
        bg.setFont(new Font("Courier New", 70));
        
        // Triple shadow for depth
        bg.setColor(new Color(50, 0, 80));
        bg.drawString("RHYTHM", 56, 236);
        bg.setColor(new Color(80, 0, 120));
        bg.drawString("RHYTHM", 54, 234);
        bg.setColor(new Color(120, 0, 160));
        bg.drawString("RHYTHM", 52, 232);
        
        // Main title - hot pink
        bg.setColor(new Color(255, 0, 180));
        bg.drawString("RHYTHM", 50, 230);
        
        // Highlight effect
        bg.setColor(new Color(255, 150, 255, 150));
        bg.drawString("RHYTHM", 48, 228);
        
        // Second line shadows
        bg.setColor(new Color(50, 0, 80));
        bg.drawString("TAPPERS", 46, 316);
        bg.setColor(new Color(80, 0, 120));
        bg.drawString("TAPPERS", 44, 314);
        bg.setColor(new Color(120, 0, 160));
        bg.drawString("TAPPERS", 42, 312);
        
        // Second line - cyan
        bg.setColor(new Color(0, 255, 255));
        bg.drawString("TAPPERS", 40, 310);
        
        // Highlight
        bg.setColor(new Color(150, 255, 255, 150));
        bg.drawString("TAPPERS", 38, 308);
        
        // Decorative pixel boxes around title
        bg.setColor(new Color(255, 0, 255, 180));
        for (int i = 0; i < 3; i++) {
            bg.drawRect(20 + i * 5, 140 + i * 5, 360 - i * 10, 200 - i * 10);
        }
        
        // Animated scan lines effect
        bg.setColor(new Color(255, 255, 255, 20));
        for (int y = 0; y < 600; y += 4) {
            bg.fillRect(0, y, 400, 2);
        }
        
        // Corner pixel decorations
        drawPixelCorner(bg, 10, 10);
        drawPixelCorner(bg, 370, 10);
        drawPixelCorner(bg, 10, 570);
        drawPixelCorner(bg, 370, 570);
        
        // Subtitle
        bg.setFont(new Font("Courier New", 16));
        bg.setColor(new Color(200, 100, 255));
        bg.drawString("Press Any Key To Continue", 70, 380);
        
        // Add 3D play button
        playButton = new PlayButton3D();
        addObject(playButton, 200, 480);
        
    }
    
    private void drawPixelCorner(GreenfootImage bg, int x, int y) {
        bg.setColor(new Color(255, 0, 255));
        bg.fillRect(x, y, 20, 5);
        bg.fillRect(x, y, 5, 20);
        
        bg.setColor(new Color(0, 255, 255));
        bg.fillRect(x + 2, y + 2, 16, 3);
        bg.fillRect(x + 2, y + 2, 3, 16);
    }
    
    private void playFrontMusic() {
        frontMusic.setVolume(60);
        frontMusic.playLoop();
    }
    
    public void stopped() {
        if (frontMusic != null) {
            frontMusic.stop();
        }
    }
}