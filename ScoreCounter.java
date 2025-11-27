import greenfoot.*;

public class ScoreCounter extends Actor {
    private int score;
    
    public ScoreCounter(int initialScore) {
        this.score = initialScore;
        updateImage();
    }
    
    public void updateScore(int newScore) {
        this.score = newScore;
        updateImage();
    }
    
    private void updateImage() {
        String scoreStr = "" + score;
        int width = Math.max(150, scoreStr.length() * 25);
        GreenfootImage img = new GreenfootImage(width, 45);
        
        img.setColor(new Color(0, 0, 0, 0));
        img.fill();
        
        // Text with 3D effect
        img.setFont(new Font("Courier New", 32));
        
        int textX = (width / 2) - (scoreStr.length() * 10);
        
        // Triple shadow for depth
        img.setColor(new Color(50, 0, 80));
        img.drawString(scoreStr, textX + 3, 30);
        
        img.setColor(new Color(80, 0, 120));
        img.drawString(scoreStr, textX + 2, 29);
        
        // Main text - cyan
        img.setColor(Color.CYAN);
        img.drawString(scoreStr, textX, 27);
        
        // Highlight
        img.setColor(new Color(150, 255, 255, 200));
        img.drawString(scoreStr, textX - 1, 26);
        
        setImage(img);
    }
}