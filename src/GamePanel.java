import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;


// class that handles the entire game logic/panel
public class GamePanel extends JPanel implements ActionListener, KeyListener{
    private Timer timer;
    private Player player;
    private ArrayList<Platform> platforms;


    private final int PANEL_WIDTH = 400;
    private final int PANEL_HEIGHT = 600;
    public GamePanel(){
        setFocusable(true);
        addKeyListener(this);
        player = new Player(PANEL_WIDTH/2 - 20, PANEL_HEIGHT - 100); // sets the player
        platforms = new ArrayList<>();
        initPlatforms(); 
        timer = new Timer(15, this);
    }

    public void startGame(){
        timer.start();
    }

    private void initPlatforms(){
        // create ten random platforms to spawn on screen
        //first platform must be directly under the player
        // yk the limits r 400 (x) by 600 (y)
        // yk where the player is
        // platforms can be from 0-340 (x) and 0-590 (y)
        // incremental height for the platforms to span
        // 10 dif y ranges
        // for loop, change y by 59 and have random choose num between that
        Random rand = new Random();
        //int num = rand.nextInt(600);// gives u random num from 0-600
        
        platforms.add(new Platform(player.x -10, player.y +player.height + 10));
        int increment = (PANEL_HEIGHT)/10;
        int y1 = 0;
        int y2 = increment;
        for (int i = 0; i < 11; i++) {
            int numY = rand.nextInt(y1, y2);
            y1 += increment;
            y2 += increment;
            int numX = rand.nextInt(PANEL_WIDTH - 60);
            platforms.add(new Platform(numX,numY));
        }

    }

    private void checkPlatformCollision(){
        // everytime player collides with platform
        // perform a jump
        if(player.dy > 0){
            for(Platform p :platforms){
                if (player.getBounds().intersects(p.getBounds())){
                player.jump();
                }
            }
        }
        
        
    }
    private void updatePlatforms(){
        // scroll platform downward indefinitely
        // scroll platform downward IF player is above half of screen
        // create new platforms while removing old platforms
        // remove off-screen paltforms and add new ones while maintaing 10 platforms at all times

        // PART 1:
        // check player x/y
            // get player.y --> determines when to start scrolling
        // move platform based on players change in y
            // platform.y --> for loop

        // PART 2:
        // check for platform's positions relative to PANEL_HEIGHT
            // platforms.removeIf(p -> p.y > PANEL_HEIGHT)
                // removes all platforms that are off screen
        // while loop add platforms until arraylist is 10

        // PART 1:

        Random rand = new Random();
        if(player.y < PANEL_HEIGHT/2){
            int dy = PANEL_HEIGHT/2 - player.y;
            player.y = PANEL_HEIGHT/2;
            
            for(Platform p:platforms){
                p.y += dy;
            }
        // PART 2:
            // removes all platforms that are off screen
            platforms.removeIf(p -> p.y > PANEL_HEIGHT);
            while(platforms.size() < 10){
                int x = rand.nextInt(340);

                platforms.add(new Platform(x, 60));
                
            }

        }

        
    }











    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        setBackground(Color.WHITE);

        player.draw(g);

        // platforms:
        g.setColor(Color.GREEN);
        for(Platform p:platforms){
            p.draw(g);
        }
    }


    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_LEFT) player.left = true;
        if(e.getKeyCode() == KeyEvent.VK_RIGHT) player.right = true;
        // for testing purposes
        //if(e.getKeyCode() == KeyEvent.VK_SPACE) player.jump();
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_LEFT) player.left = false;
        if(e.getKeyCode() == KeyEvent.VK_RIGHT) player.right = false;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        player.update();
        checkPlatformCollision();
        updatePlatforms();
        repaint();
    }
    
    @Override
    public void keyTyped(KeyEvent e) {}
}
