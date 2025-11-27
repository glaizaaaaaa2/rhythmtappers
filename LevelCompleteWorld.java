import greenfoot.*;

public class LevelCompleteWorld extends World {
    private int currentScore;
    private int displayScore;
    private int currentLevel;
    private String gameMode;
    private int particleTimer = 0;
    private GreenfootSound levelCompleteMusic;
    private GreenfootSound scoreCountSound;
    private boolean isCountingScore;
    private ScoreCounter scoreCounter;
    
    public LevelCompleteWorld(int score, int level, String mode) {
        super(400, 600, 1);
        this.currentScore = score;
        this.displayScore = 0;
        this.currentLevel = level;
        this.gameMode = mode;
        this.isCountingScore = true;
        levelCompleteMusic = new GreenfootSound("LevelComplete.mp3");
        scoreCountSound = new GreenfootSound("ScoreCount.mp3");
        prepare();
        playLevelCompleteMusic();
        playScoreCountSound();
    }
    
    public void act() {
        // Spawn particles
        particleTimer++;
        if (particleTimer >= 20) {
            spawnParticle();
            particleTimer = 0;
        }
        
        // Animate score counting
        if (isCountingScore && displayScore < currentScore) {
            int increment = Math.max(1, (currentScore - displayScore) / 20);
            displayScore += increment;
            
            if (displayScore >= currentScore) {
                displayScore = currentScore;
                isCountingScore = false;
                scoreCountSound.stop();
            }
            
            if (scoreCounter != null) {
                scoreCounter.updateScore(displayScore);
            }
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
            int purple = 50 + (int)(y * 0.1);
            int blue = 30 + (int)(y * 0.12);
            bg.setColor(new Color(purple, 20, blue));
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
        
        // Scan lines
        bg.setColor(new Color(255, 255, 255, 15));
        for (int y = 0; y < 600; y += 4) {
            bg.fillRect(0, y, 400, 2);
        }
        
        // Large pixelated circle decoration
        bg.setColor(new Color(100, 255, 150, 80));
        bg.fillOval(100, 80, 200, 200);
        
        // Level Complete text with 8-bit style
        bg.setFont(new Font("Courier New",  50));
        
        // Shadow
        bg.setColor(new Color(80, 0, 100));
        bg.drawString("LEVEL", 104, 144);
        
        // Main text - yellow
        bg.setColor(new Color(255, 255, 0));
        bg.drawString("LEVEL", 100, 140);
        
        bg.setFont(new Font("Courier New",  45));
        // Shadow
        bg.setColor(new Color(80, 0, 100));
        bg.drawString("COMPLETE!", 52, 194);
        
        // Main text - cyan
        bg.setColor(new Color(0, 255, 200));
        bg.drawString("COMPLETE!", 48, 190);
        
        // Current level info
        String[] levelNames = {"", "Beginner", "Easy", "Medium", "Hard", "Impossible"};
        bg.setFont(new Font("Courier New",  26));
        bg.setColor(Color.WHITE);
        bg.drawString(levelNames[currentLevel] + " Done!", 85, 240);
        
        // Pixel box around score
        bg.setColor(new Color(255, 0, 255, 180));
        for (int i = 0; i < 3; i++) {
            bg.drawRect(60 + i * 3, 260 + i * 3, 280 - i * 6, 60 - i * 6);
        }
        
        // Score label
        bg.setFont(new Font("Courier New",  20));
        bg.setColor(new Color(200, 150, 255));
        bg.drawString("Current Score:", 120, 285);
        
        // Add animated score counter actor
        scoreCounter = new ScoreCounter(displayScore);
        addObject(scoreCounter, 200, 305);
        
        // Next level preview
        if (currentLevel < 5) {
            bg.setFont(new Font("Courier New",  18));
            bg.setColor(new Color(255, 100, 255));
            bg.drawString("Next: " + levelNames[currentLevel + 1], 130, 345);
        } else {
            bg.setFont(new Font("Courier New", 20));
            bg.setColor(Color.YELLOW);
            bg.drawString("ALL LEVELS COMPLETE!", 50, 345);
        }
        
        // Pixel border
        bg.setColor(new Color(255, 0, 255, 150));
        for (int i = 0; i < 4; i++) {
            bg.drawRect(i * 6, i * 6, 400 - (i * 12), 600 - (i * 12));
        }
        
        // Add buttons
        if (currentLevel < 5) {
            addObject(new LevelCompleteButton("CONTINUE", currentScore, currentLevel, gameMode), 200, 410);
        }
        addObject(new LevelCompleteButton("RESTART", currentScore, currentLevel, gameMode), 200, 480);
        addObject(new LevelCompleteButton("QUIT", currentScore, currentLevel, gameMode), 200, 550);
    }
    
    private void playLevelCompleteMusic() {
        levelCompleteMusic.setVolume(65);
        levelCompleteMusic.play();
    }
    
    private void playScoreCountSound() {
        scoreCountSound.setVolume(50);
        scoreCountSound.playLoop();
    }
    
    public void stopMusic() {
        if (levelCompleteMusic != null) {
            levelCompleteMusic.stop();
        }
        if (scoreCountSound != null) {
            scoreCountSound.stop();
        }
    }
    
    public void stopped() {
        stopMusic();
    }
}