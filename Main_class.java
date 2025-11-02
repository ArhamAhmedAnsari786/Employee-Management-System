package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main_class extends JFrame implements ActionListener {
    JButton b1,b2,b3;
    Main_class(){

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/home.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1170,650, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(0,0,1120,630);
        add(img);

        JLabel heading = new JLabel("Employee Management System");
        heading.setBounds(340,155,400,40);
        heading.setFont(new Font("Raleway",Font.BOLD,25));
        img.add(heading);


        b1 = new JButton("ADD Employee");
        b1.setBounds(335,270,150,40);
        b1.setForeground(Color.WHITE);
        b1.setBackground(Color.BLACK);
        b1.addActionListener(this);
        img.add(b1);

        b2 = new JButton("View Employee");
        b2.setBounds(565,270,150,40);
        b2.setForeground(Color.WHITE);
        b2.setBackground(Color.BLACK);
        b2.addActionListener(this);
        img.add(b2);

        b3 = new JButton("Remove Employee");
        b3.setBounds(440,370,150,40);
        b3.setForeground(Color.WHITE);
        b3.setBackground(Color.BLACK);
        b3.addActionListener(this);
        img.add(b3);


        setSize(1120,630);
        setLocation(250,100);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==b1){
            new AddEmployee();
            setVisible(false);
        }else if (e.getSource()==b2){
            new View_Employee();
            setVisible(false);
        } else if (e.getSource()==b3) {
            new RemoveEmployee();
        }

    }

    public static void main(String[] args){
        new Main_class();
    }
}
