import greenfoot.*;

public class HighScoreWorld extends World {
    private int particleTimer = 0;
    
    public HighScoreWorld() {
        super(400, 600, 1);
        prepare();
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
            int purple = 45 + (int)(y * 0.1);
            int blue = 35 + (int)(y * 0.13);
            bg.setColor(new Color(purple, 20, blue));
            bg.fillRect(0, y, 400, 1);
        }
        
        // Pixelated stars
        bg.setColor(new Color(255, 255, 255, 120));
        for (int i = 0; i < 70; i++) {
            int x = Greenfoot.getRandomNumber(400);
            int y = Greenfoot.getRandomNumber(600);
            int size = Greenfoot.getRandomNumber(3) + 2;
            bg.fillRect(x, y, size, size);
        }
        
        // Scan lines for CRT effect
        bg.setColor(new Color(255, 255, 255, 15));
        for (int y = 0; y < 600; y += 4) {
            bg.fillRect(0, y, 400, 2);
        }
        
        // Decorative pixel circles
        bg.setColor(new Color(255, 200, 100, 100));
        bg.fillOval(250, 50, 180, 180);
        bg.setColor(new Color(100, 150, 255, 100));
        bg.fillOval(20, 350, 200, 200);
        
        // Title with 8-bit style
        bg.setFont(new Font("Courier New",  55));
        
        // Shadow
        bg.setColor(new Color(80, 0, 100));
        bg.drawString("HIGH", 114, 134);
        
        // Main text - white
        bg.setColor(Color.WHITE);
        bg.drawString("HIGH", 110, 130);
        
        bg.setFont(new Font("Courier New", 55));
        // Shadow
        bg.setColor(new Color(80, 80, 0));
        bg.drawString("SCORES", 84, 194);
        
        // Main text - yellow
        bg.setColor(new Color(255, 255, 0));
        bg.drawString("SCORES", 80, 190);
        
        // Pixel box around score display
        bg.setColor(new Color(0, 255, 255, 200));
        for (int i = 0; i < 4; i++) {
            bg.drawRect(50 + i * 3, 240 + i * 3, 300 - i * 6, 140 - i * 6);
        }
        
        // Inner glow
        bg.setColor(new Color(180, 0, 255, 80));
        bg.fillRect(60, 250, 280, 120);
        
        // "Best Score" label
        bg.setFont(new Font("Courier New", 28));
        bg.setColor(new Color(80, 0, 120));
        bg.drawString("Best Score:", 102, 292);
        
        bg.setColor(new Color(0, 255, 200));
        bg.drawString("Best Score:", 100, 290);
        
        // Display high score with 3D effect
        bg.setFont(new Font("Courier New", 60));
        int highScore = MainMenu.getHighScore();
        String scoreText = "" + highScore;
        int scoreX = 200 - (scoreText.length() * 18);
        
        // Triple shadow for extreme depth
        bg.setColor(new Color(50, 0, 80));
        bg.drawString(scoreText, scoreX + 4, 356);
        bg.setColor(new Color(80, 80, 0));
        bg.drawString(scoreText, scoreX + 2, 354);
        
        // Main score - yellow
        bg.setColor(Color.YELLOW);
        bg.drawString(scoreText, scoreX, 352);
        
        // Highlight
        bg.setColor(new Color(255, 255, 200, 150));
        bg.drawString(scoreText, scoreX - 1, 351);
        
        // Pixel border frame
        bg.setColor(new Color(255, 0, 255, 180));
        for (int i = 0; i < 4; i++) {
            bg.drawRect(i * 6, i * 6, 400 - (i * 12), 600 - (i * 12));
        }
        
        // Corner decorations
        drawPixelCorner(bg, 10, 10);
        drawPixelCorner(bg, 360, 10);
        drawPixelCorner(bg, 10, 560);
        drawPixelCorner(bg, 360, 560);
        
        // Add back button
        addObject(new ReturnButton3D(), 200, 490);
    }
    
    private void drawPixelCorner(GreenfootImage bg, int x, int y) {
        bg.setColor(new Color(255, 0, 255));
        bg.fillRect(x, y, 20, 5);
        bg.fillRect(x, y, 5, 20);
        
        bg.setColor(new Color(0, 255, 255));
        bg.fillRect(x + 2, y + 2, 16, 3);
        bg.fillRect(x + 2, y + 2, 3, 16);
    }
}