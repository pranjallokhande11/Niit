import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class DemoServlet extends HttpServlet
{
    public void doGet(HttpServletRequest req,
                      HttpServletResponse res)
            throws IOException
    {
        PrintWriter out = res.getWriter();

        out.println("GET Method Called");
    }

    public void doPost(HttpServletRequest req,
                       HttpServletResponse res)
            throws IOException
    {
        PrintWriter out = res.getWriter();

        out.println("POST Method Called");
    }
}