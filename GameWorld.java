import greenfoot.*;
import java.util.List;

public class GameWorld extends World {
    private String gameMode;
    private int level;
    private int score;
    private int lives;
    private int noteSpeed;
    private int perfectPoints;
    private int goodPoints;
    private ScoreDisplay scoreDisplay;
    private LevelDisplay levelDisplay;
    private TimerDisplay timerDisplay;
    private LivesDisplay livesDisplay;
    private int spawnTimer;
    private int levelTimer;
    private int modeTimer;
    private Lane[] lanes;
    private boolean isPaused;
    private PauseMenu pauseMenu;
    private GreenfootSound bgMusic;
    private boolean showingOptions;
    
    public GameWorld(String mode, int startLevel) {
        this(mode, startLevel, 0);
    }
    
    public GameWorld(String mode, int startLevel, int carryOverScore) {
        super(400, 600, 1);
        this.gameMode = mode;
        this.level = startLevel;
        this.score = carryOverScore;
        this.lives = 3;
        this.spawnTimer = 0;
        this.levelTimer = 0;
        this.modeTimer = 0;
        this.isPaused = false;
        this.showingOptions = false;
        
        // Initialize background music
        bgMusic = new GreenfootSound("GameWorld.mp3");
        
        prepare();
        updateLevelStats();
        playMusic();
    }
    
    private void prepare() {
        GreenfootImage bg = getBackground();
        
        // 8-bit gradient background
        for (int y = 0; y < 600; y++) {
            int purple = 30 + (int)(y * 0.08);
            int blue = 40 + (int)(y * 0.12);
            bg.setColor(new Color(purple, 15, blue));
            bg.fillRect(0, y, 400, 1);
        }
        
        // Pixelated stars
        bg.setColor(new Color(255, 255, 255, 80));
        for (int i = 0; i < 40; i++) {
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
        
        // Create 4 lanes
        lanes = new Lane[4];
        Color[] colors = {
            new Color(255, 100, 100),
            new Color(100, 255, 100),
            new Color(100, 150, 255),
            new Color(255, 255, 100)
        };
        
        String[] keys = {"A", "S", "K", "L"};
        
        for (int i = 0; i < 4; i++) {
            int x = 50 + (i * 100);
            lanes[i] = new Lane(colors[i], keys[i]);
            addObject(lanes[i], x, 300);
            
            // Add hit zone
            HitZone hz = new HitZone(colors[i]);
            addObject(hz, x, 550);
        }
        
        // Pixel border frame
        bg.setColor(new Color(180, 0, 255, 150));
        for (int i = 0; i < 3; i++) {
            bg.drawRect(i * 5, i * 5, 400 - (i * 10), 600 - (i * 10));
        }
        
        // Add UI
        scoreDisplay = new ScoreDisplay();
        addObject(scoreDisplay, 70, 30);
        
        levelDisplay = new LevelDisplay(gameMode, level);
        addObject(levelDisplay, 200, 60);
        
        timerDisplay = new TimerDisplay(gameMode);
        addObject(timerDisplay, 200, 90);
        
        livesDisplay = new LivesDisplay(lives);
        addObject(livesDisplay, 350, 30);
        
        // Add pause button
        PauseButtonIcon pauseBtn = new PauseButtonIcon();
        addObject(pauseBtn, 370, 580);
    }
    
    public void act() {
        // Check for pause key
        if (Greenfoot.isKeyDown("escape") || Greenfoot.isKeyDown("p")) {
            if (!isPaused) {
                togglePause();
            }
        }
        
        if (isPaused) return;
        
        spawnTimer++;
        levelTimer++;
        modeTimer++;
        
        // Spawn notes
        if (spawnTimer >= 60 - (noteSpeed * 3)) {
            spawnRandomNote();
            spawnTimer = 0;
        }
        
        // Update timer display
        timerDisplay.update(levelTimer);
        
        // Check level progression for Campaign
        if (gameMode.equals("CAMPAIGN") && levelTimer >= 2000) {
            if (level < 5) {
                
                levelComplete();
            } else {
               
                gameOver();
            }
        }
        
        // Endless mode speed increase every 30 seconds
        if (gameMode.equals("ENDLESS") && modeTimer % 1800 == 0 && modeTimer > 0) {
            noteSpeed += 2;
        }
        
        // Time Attack mode speed increase every 20 seconds
        if (gameMode.equals("TIME ATTACK")) {
            if (modeTimer % 1200 == 0 && modeTimer > 0) {
                noteSpeed += 2;
            }
            if (modeTimer >= 3600) {
                gameOver();
            }
        }
        
        // Check for missed notes
        checkMissedNotes();
    }
    
    private void checkMissedNotes() {
        List<Note> notes = getObjects(Note.class);
        for (Note note : notes) {
            if (note.getY() > 590) {
                loseLife();
                removeObject(note);
            }
        }
    }
    
    private void spawnRandomNote() {
        int laneIndex = Greenfoot.getRandomNumber(4);
        int x = 50 + (laneIndex * 100);
        Note note = new Note(noteSpeed);
        addObject(note, x, 50);
    }
    
    private void updateLevelStats() {
        switch (level) {
            case 1:
                noteSpeed = 3;
                perfectPoints = 100;
                goodPoints = 50;
                break;
            case 2:
                noteSpeed = 4;
                perfectPoints = 125;
                goodPoints = 60;
                break;
            case 3:
                noteSpeed = 5;
                perfectPoints = 150;
                goodPoints = 75;
                break;
            case 4:
                noteSpeed = 88;
                perfectPoints = 200;
                goodPoints = 100;
                break;
            case 5:
                noteSpeed = 10;
                perfectPoints = 250;
                goodPoints = 125;
                break;
        }
    }
    
    public void addScore(String hitType) {
        if (hitType.equals("PERFECT")) {
            score += perfectPoints;
        } else if (hitType.equals("GOOD")) {
            score += goodPoints;
        }
        scoreDisplay.updateScore(score);
    }
    
    public void loseLife() {
        lives--;
        livesDisplay.updateLives(lives);
        
        if (lives <= 0) {
            gameOver();
        }
    }
    
    public boolean isPaused() {
        return isPaused;
    }
    
    public int getScore() {
        return score;
    }
    
    public void togglePause() {
        if (!isPaused) {
            isPaused = true;
            pauseMenu = new PauseMenu();
            addObject(pauseMenu, 200, 300);
            bgMusic.pause();
        }
    }
    
    public void pauseGame() {
        togglePause();
    }
    
    public void resumeGame() {
        isPaused = false;
        if (pauseMenu != null) {
            removeObject(pauseMenu);
            pauseMenu = null;
        }
        // Remove all pause buttons
        removeObjects(getObjects(PauseButton.class));
        bgMusic.play();
    }
    
    public void restartGame() {
        stopMusic();
        Greenfoot.setWorld(new GameWorld(gameMode, 1));
    }
    
    private void levelComplete() {
        stopMusic();
        Greenfoot.setWorld(new LevelCompleteWorld(score, level, gameMode));
    }
    
    private void gameOver() {
        stopMusic();
        MainMenu.setHighScore(score);
        Greenfoot.setWorld(new GameOverWorld(score, gameMode));
    }
    
    private void playMusic() {
        bgMusic.setVolume(70);
        // Speed up music by 20% for each level after level 1
        int speedIncrease = (level - 1) * 20;
        // Rate: 100 = normal, 120 = 20% faster, etc.
        // Note: Greenfoot may not support playback rate on all systems
        bgMusic.playLoop();
    }
    
    public void stopMusic() {
        if (bgMusic != null) {
            bgMusic.stop();
        }
    }
    
    public void showOptions() {
        showingOptions = true;
        // Remove pause menu
        if (pauseMenu != null) {
            removeObject(pauseMenu);
        }
        removeObjects(getObjects(PauseButton.class));
        
    }
    
    public GreenfootSound getBgMusic() {
        return bgMusic;
    }
    
    public void stopped() {
        stopMusic();
    }
}