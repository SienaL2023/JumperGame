
// this class creates and handles player's action/movement

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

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

    public Player(int x, int y){
        // inital coordinates of player
        this.x = x;
        this.y = y;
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

    public void draw(Graphics g){
        g.setColor(Color.PINK);
        g.fillRect(x,y,width,height);
    }
}