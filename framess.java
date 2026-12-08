import javax.swing.*;
class framess {
  public static void main(String args[]){
    JFrame f=new JFrame("Hello");
    JButton b=new JButton("Click me");
    b.setBounds(100,100,120,50);
    f.add(b);
    f.setSize(300,300);
    f.setLayout(null);
    f.setVisible(true);
    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  }
}