import greenfoot.*;

public class ScoreDisplay extends Actor {
    private int score;
    
    public ScoreDisplay() {
        score = 0;
        updateImage();
    }
    
    public void updateScore(int newScore) {
        score = newScore;
        updateImage();
    }
    
    private void updateImage() {
        GreenfootImage img = new GreenfootImage("Score: " + score, 28, Color.WHITE, new Color(0, 0, 0, 0));
        setImage(img);
    }
}