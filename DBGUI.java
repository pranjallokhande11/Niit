import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class DBGUI extends JFrame implements ActionListener
{
    JButton b;

    DBGUI()
    {
        b = new JButton("Connect DB");

        b.setBounds(100,100,120,30);

        add(b);

        b.addActionListener(this);

        setSize(300,300);
        setLayout(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/test",
                            "root",
                            "root");

            JOptionPane.showMessageDialog(this,
                    "Database Connected");

            con.close();
        }

        catch(Exception ex)
        {
            System.out.println(ex);
        }
    }

    public static void main(String args[])
    {
        new DBGUI();
    }
}