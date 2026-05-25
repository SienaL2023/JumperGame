
// this creates and handles platforms for thing to jump on

import java.awt.Color;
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
    boolean explosive = false;
    int jumpCount = 0;

    // platform speed
    int dx = 0;
    private int fireFrame = 0;

    public Platform(int x, int y){
        this.x = x;
        this.y = y;
        sprite = new ImageIcon("assets/platforms.png").getImage();

        Random rand = new Random();
        // randomize chances to be a moving platform
        if(rand.nextInt(100) < 20){  // 20% chance of being moving platform
            dx = 2;  // starts moving
        }

        // random explosive platforms that disappear after two landings
        if(rand.nextInt(100) < 20){  // 20% chance to be explosive
            explosive = true;
        }
    }

    public Rectangle getBounds(){
        return new Rectangle(x,y, width, height);
    }

    // updating x movement of random platforms
    public void update(){
        x += dx;
        fireFrame = (fireFrame + 1) % 20;
        
        // bounce off wall
        if(x < 0 || x + width > 400){
            dx = -dx;
        }
    }

    public void draw(Graphics g){
        g.drawImage(sprite, x, y, width, height, null);
        if(explosive){
            Color old = g.getColor();
            g.setColor(new Color(255, 140, 0, 180));
            g.fillRect(x, y, width, height);
            g.setColor(Color.RED);
            g.drawRect(x, y, width, height);

            int flameHeight = 12 + (fireFrame % 4);
            int flicker = (fireFrame % 3) * 2;
            int[][] flames = {
                {x + 8, y, x + 14, y - flameHeight - flicker, x + 20, y},
                {x + 18, y, x + 24, y - flameHeight + flicker, x + 32, y},
                {x + 34, y, x + 40, y - flameHeight - flicker, x + 46, y}
            };

            g.setColor(new Color(255, 220, 120, 210));
            for(int i = 0; i < flames.length; i++){
                g.fillPolygon(new int[] {flames[i][0], flames[i][2], flames[i][4]}, new int[] {flames[i][1], flames[i][3], flames[i][5]}, 3);
            }

            g.setColor(new Color(255, 120, 0, 200));
            g.fillRect(x + 4, y + 2, width - 8, 4);
            g.setColor(new Color(255, 60, 0, 220));
            g.drawLine(x + 4, y + 2, x + width - 4, y + 2);
            g.setColor(old);
        }
    }

    public boolean landOn(){
        if(!explosive) return false;
        jumpCount++;
        return jumpCount >= 2;
    }
}
