package tr.edu.istiklal;

import  javax.swing.JButton;
import java.awt.*;

public class Buton extends JButton{

    private int row;
    private int col;
    private int count;
    private boolean mine;
    private boolean flag;

    public Buton(int row,int col){
        this.row=row;
        this.col=col;
        this.count=0;
        this.mine=false;
        this.flag=false;

        this.setFont(new Font("Arial", Font.BOLD, 22));
        this.setForeground(Color.BLACK);
        this.setFocusPainted(false);

        this.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        this.setVerticalAlignment(javax.swing.SwingConstants.CENTER);
        this.setMargin(new java.awt.Insets(0, 0, 0, 0));
        this.setIconTextGap(0);
    }

    public int getRow()
    {
        return row;
    }
    public int getCol()
    {
        return col;
    }
    public boolean isMine()
    {
        return mine;
    }
    public void setMine(boolean mine)
    {
        this.mine = mine;
    }
    public int getCount()
    {
        return count;
    }
    public void setCount(int count)
    {
        this.count = count;
    }
    public boolean isFlag()
    {
        return flag;
    }
    public void setFlag(boolean flag)
    {
        this.flag = flag;
    }
}
