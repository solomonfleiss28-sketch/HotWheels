import java.awt.*;
// estabilsh all of the UserTrucks's constuctors
public class UserTruck {
    Image aliveImage;
    Image deadImage;
    int xpos;
    int ypos;
    int speed;
    double dx;
    double dy;
    int width;
    int height;
    String name;
    Rectangle hitbox;
    boolean isAlive = true;
    boolean up=false;
    boolean down=false;
    boolean left=false;
    boolean right=false;
    int lives = 5;



    public UserTruck(){
        hitbox = new Rectangle(xpos, ypos,width,height);
        // creates hitbox which is crucial for when objects intersect//

    }

    public UserTruck(int xposInput, int yposInput, double dxInput,
                     double dyInput, int widthInput, int heightInput) {
        xpos = xposInput;
        ypos = yposInput;
        dx = dxInput;
        dy = dyInput;
        width = widthInput;
        height = heightInput;
        hitbox = new Rectangle(xpos, ypos, width, height);
        // helps define and utilize variables like size and speed
    }
    // establishes how the object moves so in this instance how it "wraps"
    public void move(){
       // xpos = xpos + (int)dx;
      //  ypos = ypos + (int)dy;
    //    xpos=xpos+(int)dx;
    //    ypos=ypos+(int)dy;
        if(isAlive) {
            if (up) {
                ypos = ypos - (int) dy;
                System.out.println(ypos + dy);

            }
            if (down) {
                ypos = ypos + (int) dy;

            }
            if (left) {
                xpos = xpos - (int) dx;

            }
            if (right) {
                xpos = xpos + (int) dx;
            }
        }


        if (xpos>=1000){
            xpos-=1000;

        } else if (xpos<1) {
            xpos+=1000;
        }
        if (ypos>700){
            ypos-=700;

        } else if (ypos<1) {
            ypos+=700;
        }
        hitbox= new Rectangle(xpos,ypos,width,height);
        //maintains a hitbox for the JellyFish after each movement



    }

    public static void main(String[] args) {}
}

