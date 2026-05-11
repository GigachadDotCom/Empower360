import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(urlPatterns = {"/UserLoginServlet"})
public class UserLoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String Username = request.getParameter("Username");
        String Password = request.getParameter("Password");
        PrintWriter out = response.getWriter();
        response.setContentType("text/html");
        try (Connection con = DBUtil.getConnection()) {
        PreparedStatement ps = con.prepareStatement("SELECT emp_id, type FROM Users WHERE username = ? AND password = ?");
        ps.setString(1, Username);
        ps.setString(2, Password);
        ResultSet rs = ps.executeQuery();
        
        if (!rs.next()) {
            response.sendRedirect("index.html?error=1");
            return;
        }
        
        HttpSession session = request.getSession();
        session.setAttribute("Username", Username);
        session.setAttribute("emp_id", rs.getInt("emp_id"));
        session.setAttribute("type", rs.getString("type"));
        
        response.sendRedirect("DashboardServlet");
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
