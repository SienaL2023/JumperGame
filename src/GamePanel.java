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
    private Enemy enemy;
    private ArrayList<Platform> platforms;
    private ArrayList<Enemy> enemies;
    private ArrayList<Bullet> bullets = new ArrayList<>();
    private boolean gameOver = false;
    private int yTraveled = 0;
    private int score = 0;



    private final int PANEL_WIDTH = 400;
    private final int PANEL_HEIGHT = 600;
    private Image backgroundImage = new ImageIcon("assets/background.png").getImage();

    public GamePanel(){
        setFocusable(true);
        addKeyListener(this);
        player = new Player(PANEL_WIDTH/2 - 20, PANEL_HEIGHT - 100); // sets the player
        platforms = new ArrayList<>();
        enemies = new ArrayList<>();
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
            // int numY = rand.nextInt(y1, y2);
            // y1 += increment;
            // y2 += increment;
            int y = PANEL_HEIGHT - i * 60;
            int x = rand.nextInt(PANEL_WIDTH - 60);
            platforms.add(new Platform(x,y));
        }

    }

    private void checkPlatformCollision(){
        // everytime player lands on a platform, perform a jump
        if(player.dy > 0){
            for(int i = 0; i < platforms.size(); i++){
                Platform p = platforms.get(i);
                if (player.getBounds().intersects(p.getBounds()) && player.y + player.height - player.dy <= p.y + 10){
                    player.jump();
                    if(p.landOn()){
                        platforms.remove(i);
                    }
                    break;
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
            // yTraveled += PANEL_HEIGHT/2;
            // change in player position
            int dy = PANEL_HEIGHT/2 - player.y;
            player.y = PANEL_HEIGHT/2;
            yTraveled += dy;  // keeps track of distance traveled for score
            //System.out.println(yTraveled);
            for(Platform p:platforms){
                p.y += dy;
            }
        // PART 2:
            // removes all platforms that are off screen
            platforms.removeIf(p -> p.y > PANEL_HEIGHT);
            // whenever there are less then 10 platforms add more panels
            while(platforms.size() < 10){
                int x = rand.nextInt(PANEL_WIDTH-60);

                int y = rand.nextInt(50);
                platforms.add(new Platform(x, y));
                
            }

            // occaionaslly spawn enemies
            int willEnemyShow = rand.nextInt(100);
            if(willEnemyShow < 3){
                int x = rand.nextInt(PANEL_WIDTH-40);
                enemies.add(new Enemy(x,-20));
            }
        }

        
    }


    private void updateEnemies(){
        for(Enemy en:enemies){
            en.update();
        }

        enemies.removeIf(en -> en.y > PANEL_HEIGHT);
    }

    private void checkEnemyCollision(){
        // check for collisions,, and update win/lose logic
        for(Enemy en: enemies){
            if(player.getBounds().intersects(en.getBounds())){
                gameOver = true;
            }
        }
    }

    private void checkBulletEnemyCollision(){
        for(int j =  0; j < bullets.size() - 1; j++){
            for(int i = 0; i < enemies.size() - 1; i++){
                if(enemies.get(i).getBounds().intersects(bullets.get(j).getBounds())){
                    enemies.remove(i);
                    bullets.remove(j);
                    break;
                }
            }
                
        }
    }

    private void checkFallOffScreen(){
        // Simple check if game is over
        if(player.y > PANEL_HEIGHT){
            gameOver = true;
        }
        // if lost -> gameOver = true;

    }

    private void updateScore(){
        score = yTraveled;
    }





    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        // setBackground(Color.WHITE);

        // draw background
        g.drawImage(backgroundImage, 0, 0, PANEL_WIDTH, PANEL_HEIGHT, null);

        player.draw(g);

        // platforms:
        // g.setColor(Color.GRAY);
        for(Platform p:platforms){
            p.draw(g);
        }

        // draw Game Over
        if(gameOver){
            g.setFont(new Font("Arial", Font.BOLD, 42));
            g.setColor(Color.RED);
            g.drawString("GAME OVER", 80, PANEL_HEIGHT/2);
        }

        // draw enemy
        g.setColor(Color.RED);
        for(Enemy e: enemies){
            e.draw(g);
        }

        // draw bullet
        for(Bullet b: bullets){
            b.draw(g);
        }

        // draw score
        g.setFont(new Font("Arial", Font.BOLD,15));
        g.setColor(Color.BLACK);
        g.drawString("Score:" + score, 0, 20);
    }


    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_LEFT) player.left = true;
        if(e.getKeyCode() == KeyEvent.VK_RIGHT) player.right = true;
        if(e.getKeyCode() == KeyEvent.VK_SPACE){
            bullets.add( new Bullet(player.x + player.width/2 ,player.y)); // x and y of position of player
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_LEFT) player.left = false;
        if(e.getKeyCode() == KeyEvent.VK_RIGHT) player.right = false;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        if(!gameOver){
            player.update();
            for(Platform p: platforms){
                p.update();  // goes through the array and updates each platform but like random
            }

            for (Bullet b : bullets){
                b.update();
            }
            checkPlatformCollision();
            updatePlatforms();
            checkBulletEnemyCollision();
            updateEnemies();
            checkFallOffScreen();
            checkEnemyCollision();
            updateScore();
            


            repaint();
        }
        
    }
    
    @Override
    public void keyTyped(KeyEvent e) {}
}
