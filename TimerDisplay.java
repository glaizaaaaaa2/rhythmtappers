import greenfoot.*;

public class TimerDisplay extends Actor {
    private String mode;
    
    public TimerDisplay(String mode) {
        this.mode = mode;
        updateImage(0);
    }
    
    public void update(int frames) {
        updateImage(frames);
    }
    
    private void updateImage(int frames) {
        int seconds = frames / 60;
        int minutes = seconds / 60;
        int secs = seconds % 60;
        
        String timeText = String.format("Time: %02d:%02d", minutes, secs);
        GreenfootImage img = new GreenfootImage(timeText, 20, Color.CYAN, new Color(0, 0, 0, 0));
        setImage(img);
    }
}
