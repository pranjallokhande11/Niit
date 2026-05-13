import javax.swing.*;
import java.awt.event.*;

public class AdmissionForm extends JFrame implements ActionListener
{
    JLabel l1;
    JTextField t1;
    JButton b1;

    AdmissionForm()
    {
        l1 = new JLabel("Name");
        t1 = new JTextField();
        b1 = new JButton("Submit");

        l1.setBounds(50,50,100,30);
        t1.setBounds(150,50,100,30);
        b1.setBounds(100,100,100,30);

        add(l1);
        add(t1);
        add(b1);

        b1.addActionListener(this);

        setSize(300,300);
        setLayout(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        JOptionPane.showMessageDialog(this,
                "Form Submitted");
    }

    public static void main(String args[])
    {
        new AdmissionForm();
    }
}