
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import javax.swing.ImageIcon;

public class Enemy {
    // create enemies that spawns at random from above and falls downward
    // create attributes for enemy
    // create relevant methods
    // create constructor method
    int x,y; // placement

    int width = 40;
    int height = 40;
    double dy = 2;  // velocity, will change between grav and jS
    // double gravity = .6; // may tweak

    private Image sprite;
   
    public Enemy(int x, int y){
        // inital coordinates of enemy
        this.x = x;
        this.y = y;

        // give the sprite a file
        sprite = new ImageIcon("assets/enemy.png").getImage();
    }

    public void update(){
        y += dy;
    }

    public Rectangle getBounds(){
        return new Rectangle(x, y, width, height);
    }

    public void draw(Graphics g){
        // g.setColor(Color.BLACK);
        // g.fillRect(x,y,width,height);
        g.drawImage(sprite, x, y, width, height, null);
    }
}
