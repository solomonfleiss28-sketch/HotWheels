import java.awt.*;
// defining all the contstructors that will be used later on//
public class ComputorTruck {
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
    double angle = 0;
    boolean isAlive = true;


    public ComputorTruck(){
        hitbox = new Rectangle(xpos, ypos,width,height);
// creating hitbox which will be utilized for when objects intersect

    }

    public ComputorTruck(int xposInput, int yposInput, double dxInput, double dyInput, int widthInput, int heightInput) {
        xpos = xposInput;
        ypos = yposInput;
        dx = dxInput;
        dy = dyInput;
        width = widthInput;
        height = heightInput;
        hitbox = new Rectangle(xpos, ypos, width, height);

    }
    // this sets Variables like the size and speed for the Tuna

    // establishing both how the Tuna will move and its perpetual motion so in this instance it will "bounce"
    public void move(){
        if(isAlive) {
            xpos = xpos + (int) dx;
            ypos = ypos + (int) dy;
            xpos = xpos + (int) dx;
            ypos = ypos + (int) dy;
        }



        //this should make it spin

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

        // the line below ensures the Tuna's hitbox is created and moves with the tuna
        hitbox= new Rectangle(xpos,ypos,width,height);


    }

    /*=
  public void move(char key) {
      if (key=='a') xpos-=speed;
      else if (key=='d') xpos+=speed;
      else if (key=='w') ypos+=speed;
      else if (key=='s') ypos-=speed;
  }
*/
    public static void main(String[] args) {}
}

