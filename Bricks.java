import java.awt.*;

public class Bricks {

    int bricks[][];
    int width,height;
    int totalBricks;
    public int delay;

    public  Bricks(int row,int col,int del) {
        bricks = new int[row][col];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                bricks[i][j]=1;
            }
        }
        width=540/col;
        height=120/row;
        delay=del;
        totalBricks=row*col;
    }

    public void draw(Graphics2D g){
        for(int i=0;i<bricks.length;i++){
            for(int j=0;j<bricks[i].length;j++){
                if(bricks[i][j]>0){
                    g.setColor(Color.white);
                    g.fillRect(j*width+80,i*height+50,width,height);

                    g.setStroke(new BasicStroke(3));
                    g.setColor(Color.black);
                    g.drawRect(j*width+80,i*height+50,width,height);
                }
            }
        }
    }

    public void setBrickValue(int value,int row,int col){
        bricks[row][col]=value;
    }
}
