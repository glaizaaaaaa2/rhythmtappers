import greenfoot.*;

public class MainMenu extends World {
    private static int highScore = 0;
    private int particleTimer = 0;
    private static GreenfootSound menuMusic;
    
    public MainMenu() {
        super(400, 600, 1);
        prepare();
        playMenuMusic();
    }
    
    public void act() {
        // Spawn particles continuously
        particleTimer++;
        if (particleTimer >= 20) {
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
        
        // 8-bit gradient background
        for (int y = 0; y < 600; y++) {
            int blue = 40 + (int)(y * 0.15);
            int purple = 20 + (int)(y * 0.1);
            bg.setColor(new Color(purple, 20, blue));
            bg.fillRect(0, y, 400, 1);
        }
        
        // Pixelated stars/dots
        bg.setColor(new Color(255, 255, 255, 150));
        for (int i = 0; i < 50; i++) {
            int x = Greenfoot.getRandomNumber(400);
            int y = Greenfoot.getRandomNumber(600);
            int size = Greenfoot.getRandomNumber(3) + 2;
            bg.fillRect(x, y, size, size);
        }
        
        // 8-bit style title with shadow
        bg.setFont(new Font("Courier New",50));
        
        // Shadow
        bg.setColor(new Color(100, 0, 150));
        bg.drawString("RHYTHM", 64, 84);
        bg.drawString("TAPPERS", 54, 144);
        
        // Main title - neon pink
        bg.setColor(new Color(255, 0, 180));
        bg.drawString("RHYTHM", 60, 80);
        
        // Cyan accent
        bg.setColor(new Color(0, 255, 255));
        bg.drawString("TAPPERS", 50, 140);
        
        // Pixel border effect
        bg.setColor(new Color(180, 0, 255, 200));
        for (int i = 0; i < 5; i++) {
            bg.drawRect(i * 10, i * 10, 400 - (i * 20), 600 - (i * 20));
        }
        
        // Add mode buttons with 3D effect
        addObject(new ModeButton3D("CAMPAIGN"), 200, 230);
        addObject(new ModeButton3D("ENDLESS"), 200, 310);
        addObject(new ModeButton3D("TIME ATTACK"), 200, 390);
        addObject(new ModeButton3D("HIGH SCORES"), 200, 470);
        addObject(new ModeButton3D("EXIT"), 200, 550);
    }
    
    public static void setHighScore(int score) {
        if (score > highScore) {
            highScore = score;
        }
    }
    
    public static int getHighScore() {
        return highScore;
    }
    
    private void playMenuMusic() {
        if (menuMusic == null) {
            menuMusic = new GreenfootSound("MainMenu.mp3");
        }
        if (!menuMusic.isPlaying()) {
            menuMusic.setVolume(60);
            menuMusic.playLoop();
        }
    }
    
    public static void stopMenuMusic() {
        if (menuMusic != null && menuMusic.isPlaying()) {
            menuMusic.stop();
        }
    }
    
    public void stopped() {
        stopMenuMusic();
    }
}