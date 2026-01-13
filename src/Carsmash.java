//vvvvvvvvvvvvvvvvvvvvvvvvvvvvvv DON'T CHANGE! vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv
// Graphics Libraries
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferStrategy;
//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
public class Carsmash implements Runnable, KeyListener {

    //Sets the width and height of the program window
    final int WIDTH = 1000;
    final int HEIGHT = 700;
    int duration = 0;


    //Variable Definition Section
    //You can set their initial values too
    // Like Mario mario = new Mario(); //
    UserTruck UserTruck;
    ComputorTruck ComputorTruck;
    Image Realbackground;
    Image InitialBackround;

    // Initialize your variables  and construct your program objects here.
    public Carsmash() { // BasicGameApp constructor
        setUpGraphics();

        //variable and objects
        // sets position, size, and speed of objects//
        // sets Background//
        UserTruck = new UserTruck(500, 350, 2.4, 2, 90, 120);
        UserTruck.name = "Solomon's Truck";
        InitialBackround = Toolkit.getDefaultToolkit().getImage("InitialBackround.png");
        Realbackground = Toolkit.getDefaultToolkit().getImage("RealBackround.jpg");
        UserTruck.aliveImage = Toolkit.getDefaultToolkit().getImage("AliveUserTruck.png");
        UserTruck.deadImage = Toolkit.getDefaultToolkit().getImage("DeadUserTruck.png");

        ComputorTruck = new ComputorTruck(40, 20, 12, 12, 120, 90);
        ComputorTruck.name = "Computors's Big Truck";
        ComputorTruck.aliveImage = Toolkit.getDefaultToolkit().getImage("ComputorTruck.png");
//


    }
    // end BasicGameApp constructor

    public void moveThings() {
        //call the move() code for each object ensures objects move -
        UserTruck.move();
        ComputorTruck.move();

    }

    public void checkCollisions() {
        // creates if statemtn that if the hitbox of user hits ComputorTruck then they will bounce off eachother
        if (UserTruck.hitbox.intersects(ComputorTruck.hitbox)) {
            ComputorTruck.dx = -ComputorTruck.dx;
            ComputorTruck.dy = -ComputorTruck.dy;
            ComputorTruck.move();
            ComputorTruck.move();
            ComputorTruck.move();
            ComputorTruck.move();
            ComputorTruck.move();



            if(UserTruck.isAlive) {
                UserTruck.lives = UserTruck.lives - 1;
                if (UserTruck.lives <= 0) {
                    UserTruck.isAlive = false;
                    ComputorTruck.isAlive = false;
                }

            }


        }

    }

    //Paints things on the screen using bufferStrategy
    private void render() {
        Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
        g.clearRect(0, 0, WIDTH, HEIGHT);


        if(duration<1000){
            g.drawImage(InitialBackround,0,0,WIDTH,HEIGHT, null);
            System.out.println("INITIAL!!!");

        }
        else {
            g.drawImage(Realbackground,0,0,WIDTH,HEIGHT, null);

        }
        if (duration < 1000) {
            g.dispose();
            bufferStrategy.show();
            return;
        }
        //draw the images
        // Signature: drawImage(Image img, int x, int y, int width, int height, ImageObserver observer)
        // pruints the images on the screen and also spesifices the alive and dead image for the Jellyfish//


            if (UserTruck.isAlive) {
                // System.out.println("Picture");
                g.drawImage(UserTruck.aliveImage, UserTruck.xpos, UserTruck.ypos, UserTruck.width, UserTruck.height, null);
            } else {
                g.drawImage(UserTruck.deadImage, UserTruck.xpos, UserTruck.ypos, UserTruck.width, UserTruck.height, null);

            }


            g.drawImage(ComputorTruck.aliveImage, ComputorTruck.xpos, ComputorTruck.ypos, ComputorTruck.width, ComputorTruck.height, null);

// lifes bar
        g.setColor(Color.blue);
        g.drawRect(20,20,100,20);
        g.setColor(Color.red);
        g.fillRect(20,20,UserTruck.lives*20,20);

        if (UserTruck.lives==0){
            Font largeFont = new Font("SansSerif", Font.BOLD, 200);
            g.setFont(largeFont);
             g.drawString("You Lose",15,350);



        }

        // Keep the code below at the end of render()
        g.dispose();
        bufferStrategy.show();
    }

        //XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
//vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv DON'T CHANGE! vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv
    //Declare the variables needed for the graphics
    public JFrame frame;
    public Canvas canvas;
    public JPanel panel;
    public BufferStrategy bufferStrategy;

    // PSVM: This is the code that runs first and automatically
    public static void main(String[] args) {
        Carsmash ex = new Carsmash();   //creates a new instance of the game
        new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method
    }

    // main thread
    // this is the code that plays the game after you set things up
    public void run() {
        //for the moment we will loop things forever.
        while (true) {
            if(duration>1000) {
                moveThings();  //move all the game objects
                checkCollisions();
            }
                render();  // paint the graphics
                pause(10); // sleep for 10 ms

        }
    }

    //Pauses or sleeps the computer for the amount specified in milliseconds
    public void pause(int time) {
        duration+=time;
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
        }
    }

    private Image getImage(String filename) {
        return Toolkit.getDefaultToolkit().getImage(filename);
    }

    //Graphics setup method
    private void setUpGraphics() {
        frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.

        panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
        panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
        panel.setLayout(null);   //set the layout

        // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
        // and trap input events (Mouse and Keyboard events)
        canvas = new Canvas();
        canvas.setBounds(0, 0, WIDTH, HEIGHT);
        canvas.setIgnoreRepaint(true);
        canvas.addKeyListener(this);

        panel.add(canvas);  // adds the canvas to the panel.

        // frame operations
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
        frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
        frame.setResizable(false);   //makes it so the frame cannot be resized
        frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!

        // sets up things so the screen displays images nicely.
        canvas.createBufferStrategy(2);
        bufferStrategy = canvas.getBufferStrategy();
        canvas.requestFocus();
        System.out.println("DONE graphic setup");
    }

    @Override
    public void keyTyped(KeyEvent e) {
        //we won't use this
    }

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println(e.getKeyCode());
        int key = e.getKeyCode();

        if (key == 38) {
            UserTruck.up = true;
        } else if (key == 37) {
            UserTruck.left = true;
        } else if (key == 40) {
            UserTruck.down = true;
        } else if (key == 39) {
            UserTruck.right = true;
        }


    }




    @Override
    public void keyReleased(KeyEvent e) {
        System.out.println(e.getKeyCode());
        int key = e.getKeyCode();
        if (key == 38) {
            UserTruck.up = false;
        } else if (key == 37) {
            UserTruck.left = false;
        } else if (key == 40) {
            UserTruck.down = false;
        } else if (key == 39) {
            UserTruck.right = false;
        }

    }}
//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
//XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
