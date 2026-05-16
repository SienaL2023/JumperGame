
// this creates and handles platforms for thing to jump on

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.util.Random;
import javax.swing.ImageIcon;

public class Platform {
    int x;
    int y;
    int width = 60;
    int height = 10;

    private Image sprite;

    // platform speed
    int dx = 0;

    public Platform(int x, int y){
        this.x = x;
        this.y = y;
        sprite = new ImageIcon("assets/platforms.png").getImage();

        // randomize chances to be a moving platform
        if(new Random().nextInt(100) < 20){  // 20% chance of being moving platform
            dx = 2;  // starts moving
        }
    }

    public Rectangle getBounds(){
        return new Rectangle(x,y, width, height);
    }

    // updating x movement of random platforms
    public void update(){
        x += dx;
        
        // bounce off wall
        if(x < 0 || x + width > 400){
            dx = -dx;
        }
    }

    public void draw(Graphics g){
        // g.fillRect(x,y,width,height);
        g.drawImage(sprite, x, y, width, height, null);
        
    }
}
