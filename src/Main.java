import java.awt.Color;
import javax.swing.*;
import java.awt.*;


public class Main {

    public static void main(String[] args) {



        //first frame
        JFrame frame1 = new JFrame("Do not look at this");
        frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame1.setSize(420, 420);
        frame1.getContentPane().setBackground(new Color(0x55C2AF));
        frame1.setLocationRelativeTo(null);
        frame1.setLayout(new GridBagLayout());

        JButton buttonFrame = new JButton("Touch me if you dare!");
        buttonFrame.setFont(new Font("Gill Sans Ultra Bold", Font.BOLD, 24));
        buttonFrame.setBackground(new Color(0xD91E18));
        buttonFrame.setForeground(Color.yellow);
        frame1.add(buttonFrame);

        frame1.setVisible(true);

        //second frame
        JFrame frame2 = new JFrame("Stop lookin at this");
        frame2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame2.setSize(600, 250);
        frame2.getContentPane().setBackground(new Color(0x4429C4));
        frame2.setLocationRelativeTo(null);
        frame2.setLayout(new GridBagLayout());

        //panel on the frame2
        JPanel panel2 = new JPanel(new BorderLayout());
        frame2.add(panel2);

        JLabel label = new JLabel("سلام", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 60));
        label.setForeground(Color.RED);


        JButton backToFrame1 = new JButton("This is how I say hello, go back if you don't like it!");
        backToFrame1.setFont(new Font("Goudy Old Style", Font.BOLD, 20));

        panel2.add(label, BorderLayout.NORTH);
        panel2.add(backToFrame1, BorderLayout.SOUTH);

        //Action
       buttonFrame.addActionListener(e -> {
           frame1.setVisible(false);
           frame2.setVisible(true);
       });

       backToFrame1.addActionListener(e -> {
           frame2.setVisible(false);
           frame1.setVisible(true);
       });

    }
}
