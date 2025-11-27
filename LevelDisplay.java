import greenfoot.*;

public class LevelDisplay extends Actor {
    private String mode;
    private int level;
    
    public LevelDisplay(String mode, int level) {
        this.mode = mode;
        this.level = level;
        updateImage();
    }
    
    public void updateLevel(int newLevel) {
        level = newLevel;
        updateImage();
    }
    
    private void updateImage() {
        String text = mode;
        if (mode.equals("CAMPAIGN")) {
            String[] levelNames = {"", "Beginner", "Easy", "Medium", "Hard", "Impossible"};
            text += " - " + levelNames[level];
        }
        GreenfootImage img = new GreenfootImage(text, 22, new Color(255, 200, 100), new Color(0, 0, 0, 0));
        setImage(img);
    }
}