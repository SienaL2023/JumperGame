
// this class creates and handles player's action/movement

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import javax.swing.ImageIcon;

public class Player {
    // x,y coordinates (placement of player on screen)
    // size of player (find offset)
        // 0,0 --> if enemy is at 39,39 then collision
        // size -> 40,40
    // jumping motion
    // gravity
    // speed

    int x,y; // placement

    int width = 40;
    int height = 40;
    double dy = 0;  // velocity, will change between grav and jS
    double gravity = .6; // may tweak
    double jumpStrength = -11; // may tweak
    int speed = 5; // controls x
    boolean left = false;
    boolean right = false; // moving left or right

    // dif sprites
    private Image leftPlayer;
    private Image rightPlayer;
    private Image frontPlayer;
    // private Image currentPlayer;


    public Player(int x, int y){
        // inital coordinates of player
        this.x = x;
        this.y = y;
        // assiging files
        leftPlayer = new ImageIcon("assets/bunny-left.png").getImage();
        rightPlayer = new ImageIcon("assets/bunny-right.png").getImage();
        frontPlayer = new ImageIcon("assets/bunny-puca.png").getImage();
    }

    public void update(){
        // controls dx dy of player and updates placement
        // add in horz displacement code

        if(left){
            x -= speed;
        }

        if(right){
            x += speed;
        }
        x = Math.max(0, Math.min(400 - width, x)); // limits itsself between the two walls


        y += dy;
        dy += gravity;
    }
    public void jump(){
        dy = jumpStrength;
    }

    public Rectangle getBounds(){
        return new Rectangle(x, y, width, height);
    }

    public Image spriteChanger(){
        if(dy < 0)  // if jumping -> dy will be negative
            return frontPlayer; // jumping player
        if(left)
            return leftPlayer;
        if(right)
            return rightPlayer;
        else
            return leftPlayer; // this is idle bc there no idle bunny
    }

    public void draw(Graphics g){
        // g.setColor(Color.PINK);
        // g.fillRect(x,y,width,height);
        g.drawImage(spriteChanger(), x, y, width, height, null);
    }
}