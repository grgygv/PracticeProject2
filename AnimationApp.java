package g;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AnimationApp extends JPanel implements ActionListener{
    // Координаты объекта
    int x = 0;
    int y = 100;
    // 
    Image img = new ImageIcon(getClass().getResource("5261053d229f480e04d9f188e76f835a.png")).getImage();
    
    // Таймер для анимации
    Timer timer = new Timer(10, this);

    public AnimationApp() {
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Рисуем картинку вместо красного квадрата
        g.drawImage(img, x, y, 50, 50, null);
        g.drawString("С Новым Годом!", x, y - 10);
    
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if (x > getWidth()) {
            x = -50;
        }
        x += 2;
        repaint();
    }

    public static void main(String[] args){
        JFrame frame = new JFrame("Новогодняя анимация");
        AnimationApp panel = new AnimationApp();
        frame.add(panel);
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}