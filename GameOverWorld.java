import greenfoot.*;

public class GameOverWorld extends World {
    private int particleTimer = 0;
    private GreenfootSound gameOverMusic;
    
    public GameOverWorld(int finalScore, String mode) {
        super(400, 600, 1);
        gameOverMusic = new GreenfootSound("GameOver.mp3");
        prepare(finalScore, mode);
        playGameOverMusic();
    }
    
    public void act() {
        // Spawn particles
        particleTimer++;
        if (particleTimer >= 15) {
            spawnParticle();
            particleTimer = 0;
        }
    }
    
    private void spawnParticle() {
        int x = Greenfoot.getRandomNumber(400);
        int y = Greenfoot.getRandomNumber(600);
        addObject(new MenuParticle(), x, y);
    }
    
    private void prepare(int finalScore, String mode) {
        GreenfootImage bg = getBackground();
        
        // 8-bit gradient background
        for (int y = 0; y < 600; y++) {
            int purple = 60 - (int)(y * 0.08);
            int blue = 20 + (int)(y * 0.1);
            bg.setColor(new Color(purple, 10, blue));
            bg.fillRect(0, y, 400, 1);
        }
        
        // Pixelated stars
        bg.setColor(new Color(255, 255, 255, 100));
        for (int i = 0; i < 60; i++) {
            int x = Greenfoot.getRandomNumber(400);
            int y = Greenfoot.getRandomNumber(600);
            int size = Greenfoot.getRandomNumber(3) + 2;
            bg.fillRect(x, y, size, size);
        }
        
        // Game Over text with 8-bit style
        bg.setFont(new Font("Courier New", 60));
        
        // Shadow
        bg.setColor(new Color(80, 0, 100));
        bg.drawString("GAME", 104, 164);
        bg.drawString("OVER", 104, 234);
        
        // Main text - neon pink/purple
        bg.setColor(new Color(255, 0, 180));
        bg.drawString("GAME", 100, 160);
        bg.setColor(new Color(180, 0, 255));
        bg.drawString("OVER", 100, 230);
        
        // Pixel box around score
        bg.setColor(new Color(0, 255, 255));
        for (int i = 0; i < 3; i++) {
            bg.drawRect(60 + i, 270 + i, 280 - (i * 2), 80 - (i * 2));
        }
        
        // Score display
        bg.setFont(new Font("Courier New",  24));
        bg.setColor(new Color(100, 0, 150));
        bg.drawString("FINAL SCORE", 115, 302);
        
        bg.setColor(new Color(255, 0, 255));
        bg.drawString("FINAL SCORE", 113, 300);
        
        bg.setFont(new Font("Courier New",  40));
        String scoreStr = "" + finalScore;
        int scoreX = 200 - (scoreStr.length() * 12);
        
        bg.setColor(new Color(80, 0, 120));
        bg.drawString(scoreStr, scoreX + 2, 337);
        
        bg.setColor(new Color(0, 255, 255));
        bg.drawString(scoreStr, scoreX, 335);
        
        // Mode info
        bg.setFont(new Font("Courier New", 18));
        bg.setColor(new Color(200, 100, 255));
        bg.drawString("MODE: " + mode, 120, 380);
        
        // Pixel border
        bg.setColor(new Color(255, 0, 255, 150));
        for (int i = 0; i < 4; i++) {
            bg.drawRect(i * 8, i * 8, 400 - (i * 16), 600 - (i * 16));
        }
        
        // Add icon buttons
        addObject(new GameOverHomeButton(), 150, 480);
        addObject(new GameOverRestartButton(), 250, 480);
    }
    
    private void playGameOverMusic() {
        gameOverMusic.setVolume(65);
        gameOverMusic.play();
    }
    
    public void stopped() {
        if (gameOverMusic != null) {
            gameOverMusic.stop();
        }
    }
}