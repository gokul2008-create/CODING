import java.awt.*;
import java.awt.event.*;
public class List11 extends Frame implements KeyListener, MouseListener,
MouseMotionListener
{
int x = 1;
int x1, x2, y1, y2;
int i = 0, j = 0;
public List11()
{
addMouseListener(this);
addMouseMotionListener(this);
addKeyListener(this);
setSize(400, 400);
setVisible(true);
}
public void keyPressed(KeyEvent ke)
{
char ch = ke.getKeyChar();
if (ch == 'o')
{
x = 1;
}
if (ch == 'c')
{   
x = 2;
}
if (ch == 'r')
{
x = 3;
}

if (ch == 's')
{
x = 4;
}
repaint();
}
public void keyTyped(KeyEvent ke) {}
public void keyReleased(KeyEvent ke) {}
public void mouseClicked(MouseEvent e) {}
public void mousePressed(MouseEvent e) {
x1 = e.getX();
y1 = e.getY();
}
public void mouseReleased(MouseEvent e)
{
x2 = e.getX();
y2 = e.getY();
repaint();
}
public void mouseEntered(MouseEvent e) {}
public void mouseExited(MouseEvent e) {}
public void mouseMoved(MouseEvent e) {}
public void mouseDragged(MouseEvent e)
{
x2 = e.getX();
y2 = e.getY();
repaint();
}
public void paint(Graphics g)
{
g.drawString("Circle (c), Oval (o), Rectangle (r), Square (s)", 50, 50);
switch (x)
{
case 1:
g.drawOval(x1, y1, x2 - x1, y2 - y1);

break;
case 2:
g.drawOval(x1, y1, x2 - x1, y2 - y1);
break;
case 3:
g.drawRect(x1, y1, x2 - x1, y2 - y1);
break;
case 4:
g.drawRect(x1, y1, x2 - x1, y2 - y1);
break;
}
}
public static void main(String[] args)
{
List11 frame = new List11();
frame.addWindowListener(new WindowAdapter())
{
public void windowClosing(WindowEvent e)
{
System.exit(0);
}
}
}
}