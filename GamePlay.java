import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class GamePlay extends JPanel implements ActionListener, KeyListener {
    private boolean play=false;
    private int score=0;

//    private int totalBricks=21;

    private Timer timer;
//    private int delay=8;

    private int playerX=310;

    private int ballposX=120;
    private int ballposY=350;
    private int ballXdir=-1;
    private int ballYdir=-2;
    private Bricks bricks;

    public GamePlay() {
        bricks=new Bricks(3,7,8);
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        timer=new Timer(bricks.delay,this);
        timer.start();
    }

    public void paint(Graphics g) {
        g.setColor(Color.black);
        g.fillRect(1,1,692,592);

        bricks.draw((Graphics2D) g);

        g.setColor(Color.yellow);
        g.fillRect(0,0,3,592);
        g.fillRect(0,0,692,3);
        g.fillRect(692,0,3,592);

        g.setColor(Color.white);
        g.setFont(new Font("Times New Roman",Font.BOLD,25));
        g.drawString("Score: "+score,580,30);

        g.setColor(Color.green);
        g.fillRect(playerX,550,100,8);

        g.setColor(Color.yellow);
        g.fillOval(ballposX,ballposY,20,20);

        if(bricks.totalBricks<=0){
            play=false;
            ballXdir=0;
            ballYdir=0;
            g.setColor(Color.red);
            g.setFont(new Font("Times New Roman",Font.BOLD,30));
            g.drawString("You WON",270,300);
            g.setFont(new Font("Times New Roman",Font.BOLD,20));
            g.drawString("Press ENTER to Next Level",230,350);
        }

        if(ballposY>=570){
            play=false;
            ballXdir=0;
            ballYdir=0;
            g.setColor(Color.red);
            g.setFont(new Font("Times New Roman",Font.BOLD,30));
            g.drawString("Game Over",280,300);
            g.setFont(new Font("Times New Roman",Font.BOLD,20));
            g.drawString("Press SPACE to Restart",250,350);
        }

        g.dispose();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        timer.start();

        if(new Rectangle(ballposX, ballposY, 20,20).intersects(new Rectangle(playerX,550,100,8))){
            ballYdir=-ballYdir;
        }

        A: for(int i=0;i<bricks.bricks.length;i++){
            for(int j=0;j<bricks.bricks[0].length;j++){
                if(bricks.bricks[i][j]>0){
                    int width=bricks.width;
                    int height=bricks.height;
                    int brickX=j*width+80;
                    int brickY=i*height+50;

                    Rectangle brickRect=new Rectangle(brickX,brickY,width,height);
                    Rectangle ballRect =new Rectangle(ballposX,ballposY,20,20);

                    if(ballRect.intersects(brickRect)){
                        bricks.setBrickValue(0,i,j);
                        bricks.totalBricks--;
                        score+=5;

                        if(ballposX+19 <= brickRect.x || ballposX+1 >= brickRect.x+brickRect.width){
                            ballXdir=-ballXdir;
                        }
                        else{
                            ballYdir=-ballYdir;
                        }

                        break A;
                    }
                }
            }
        }

        if(play){
            ballposX+=ballXdir;;
            ballposY+=ballYdir;
            if(ballposX<=0){
                ballXdir=-ballXdir;
            }
            if(ballposY<=0){
                ballYdir=-ballYdir;
            }
            if(ballposX>=670){
                ballXdir=-ballXdir;
            }
        }

        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode()==KeyEvent.VK_RIGHT){
            if(playerX>=600){
                playerX=600;
            }
            else{
                moveRight();
            }
        }
        if(e.getKeyCode()==KeyEvent.VK_LEFT){
            if(playerX<=0){
                playerX=0;
            }
            else{
                moveLeft();
            }
        }
        if(e.getKeyCode()==KeyEvent.VK_SPACE){
            if(!play){
                play=true;
                playerX=310;
                ballposX=120;
                ballposY=350;
                ballXdir=-1;
                ballYdir=-2;
                score=0;
//                map.totalBricks=21;
                bricks=new Bricks(3,7,8);
                repaint();
            }
        }
        if(e.getKeyCode()==KeyEvent.VK_ENTER){
            if(!play){
                play=true;
                playerX=310;
                ballposX=120;
                ballposY=350;
                ballXdir=-1;
                ballYdir=-2;
                score=0;
//                totalBricks=21;
                bricks=new Bricks(4,8,2);
                repaint();
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    public void moveRight(){
        play=true;
        playerX+=20;
    }

    public void moveLeft(){
        play=true;
        playerX-=20;
    }
}
