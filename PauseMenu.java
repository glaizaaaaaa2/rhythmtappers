import greenfoot.*;

public class PauseMenu extends Actor {
    private PauseButton resumeBtn;
    private PauseButton restartBtn;
    private PauseButton mainMenuBtn;
    private PauseButton exitBtn;
    
    public PauseMenu() {
        createImage();
    }
    
protected void addedToWorld(World world) {
    resumeBtn = new PauseButton("RESUME");
    world.addObject(resumeBtn, 200, 200);
    
    restartBtn = new PauseButton("RESTART");
    world.addObject(restartBtn, 200, 270);
    
    mainMenuBtn = new PauseButton("MAIN MENU");
    world.addObject(mainMenuBtn, 200, 340); // Changed from 410 to 340
    
    exitBtn = new PauseButton("EXIT GAME");
    world.addObject(exitBtn, 200, 410); // Changed from 480 to 410
}
    
    private void createImage() {
        GreenfootImage img = new GreenfootImage(300, 450);
        img.setColor(new Color(0, 0, 0, 200));
        img.fillRect(0, 0, 300, 450);
        
        img.setColor(Color.WHITE);
        img.drawRect(0, 0, 299, 449);
        img.drawRect(1, 1, 297, 447);
        
        img.setFont(new Font("Arial", 40));
        img.setColor(Color.YELLOW);
        img.drawString("PAUSED", 60, 80);
        
        img.setFont(new Font("Arial", 16));
        img.setColor(Color.WHITE);
        img.drawString("Press ESC or P to pause", 40, 120);
        
        setImage(img);
    }
}