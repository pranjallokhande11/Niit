import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class RegisterServlet extends HttpServlet
{
    public void doPost(HttpServletRequest req,
                       HttpServletResponse res)
            throws IOException
    {
        try
        {
            String name = req.getParameter("name");

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(
                            "jdbc:mysql://localhost:3306/test",
                            "root",
                            "root");

            PreparedStatement ps =
                    con.prepareStatement(
                            "insert into student(name) values(?)");

            ps.setString(1,name);

            ps.executeUpdate();

            PrintWriter out = res.getWriter();

            out.println("Registration Successful");

            con.close();
        }

        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}