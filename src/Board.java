import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.sql.Struct;

public class Board extends JPanel implements ActionListener , KeyListener {
    //board height and width
    int B_HEIGHT = 400 , B_WIDTH = 400;

    //dots in the board
    int MAX_DOT = 1600 , DOT_SIZE = 10 , DOTS;

    //board axis
    int[] x = new int[MAX_DOT];
    int[] y = new int[MAX_DOT];

    //position of apple
    int APPLE_X , APPLE_Y;

    //Images
    Image body , head , apple;

    //Timer
    Timer timer;
    int DELAY = 150;

    //Direction
    boolean leftDirection = true;
    boolean rightDirection = false;
    boolean upDirection = false;
    boolean downDirection = false;
    boolean inGame = true;


    //board constructor
    Board(){
        setPreferredSize(new Dimension(B_WIDTH , B_HEIGHT));
        setBackground(Color.BLACK);
        initGame();
        loadImage();
        setFocusable(true);
        addKeyListener(this);
    }

    //initialize game
    public void initGame(){
        DOTS = 3;
        //initialize snake position
        x[0] = 250;
        y[0] = 250;
        for(int i = 0 ; i < DOTS ; i++){
            x[i] = x[0]+DOT_SIZE*i;
            y[i] = y[0];
        }
        //initialize apple position
        locateApple();
        timer = new Timer(DELAY , this);
        timer.start();
    }

    //load images from source folder to image class
    public void loadImage(){
        ImageIcon bodyIcon = new ImageIcon("src/resources/dot.png");
        ImageIcon headIcon = new ImageIcon("src/resources/head.png");
        ImageIcon appleIcon = new ImageIcon("src/resources/apple.png");

        body = bodyIcon.getImage();
        head = headIcon.getImage();
        apple = appleIcon.getImage();

    }

    //draw images at apple and snake position
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        doDrawing(g);
    }

    //draw image
    public void doDrawing(Graphics g){

        if(inGame) {
            //drawing apple
            g.drawImage(apple, APPLE_X, APPLE_Y, this);

            //drawing snake
            for (int i = 0; i < DOTS; i++) {
                if (i == 0) {//it is the head
                    g.drawImage(head, x[0], y[0], this);
                } else { //it is the body
                    g.drawImage(body, x[i], y[i], this);
                }
            }
        }else {
            timer.stop();
            gameOver(g);
        }
    }
    //randomize apple location
    public void locateApple(){
        APPLE_X = ((int) (Math.random()*39))*DOT_SIZE;
        APPLE_Y = ((int) (Math.random() * 39))*DOT_SIZE;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent){
        repaint();
        if(inGame){
            checkApple();
            checkCollision();
            move();
        }
    }

    //Move snake
    public void move(){
        for(int i = DOTS-1 ; i > 0 ; i--){
            x[i] = x[i-1];
            y[i] = y[i-1];
        }

        if(leftDirection) x[0]-=DOT_SIZE;
        if(rightDirection) x[0]+=DOT_SIZE;
        if(upDirection) y[0]-=DOT_SIZE;
        if(downDirection) y[0]+=DOT_SIZE;


    }

    //eating case
    public void checkApple(){
        //eating case
        if(x[0]==APPLE_X && y[0]==APPLE_Y){
            DOTS++;
            locateApple();
        }
    }

    @Override
    public void keyPressed(KeyEvent e){
        int key = e.getKeyCode();

        if(upDirection || downDirection){
            if(key == KeyEvent.VK_LEFT){
                upDirection = false;
                downDirection = false;
                leftDirection = true;
            }
            if(key == KeyEvent.VK_RIGHT){
                upDirection = false;
                downDirection = false;
                rightDirection = true;
            }
        }else{
            if(key == KeyEvent.VK_UP){
                leftDirection = false;
                rightDirection = false;
                upDirection = true;
            }if(key == KeyEvent.VK_DOWN){
                leftDirection = false;
                rightDirection = false;
                downDirection = true;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e){};

    @Override
    public void keyTyped(KeyEvent e){};


    //check collision
    public void checkCollision(){
        //collision with body
        for(int i = 1 ; i < DOTS ; i++){
            if(i>3 && x[0]==x[i] && y[0]==y[i]) inGame = false;
        }

        //collision with border
        if(x[0]<0 || x[0]>=B_WIDTH || y[0]<0 && y[0]>=B_HEIGHT)inGame = false;
    }

    public void gameOver(Graphics g){
        String msg = "Game Over";
        int score = (DOTS-3)*10;
        String scoreMsg = "Score: "+score;
        Font small = new Font("Helvetica" ,Font.BOLD , 14);
        FontMetrics fontMetrics = getFontMetrics(small);

        g.setColor(Color.red);
        g.setFont(small);
        g.drawString(msg , (B_WIDTH-fontMetrics.stringWidth(msg))/2,B_HEIGHT/4);
        g.drawString(scoreMsg , (B_WIDTH-fontMetrics.stringWidth(scoreMsg))/2,3*(B_HEIGHT/4));
    }


}
