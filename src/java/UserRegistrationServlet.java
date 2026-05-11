import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(urlPatterns = {"/UserRegistrationServlet"})
public class UserRegistrationServlet extends HttpServlet {


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        PrintWriter out = response.getWriter();
        response.setContentType("text/html");
        String Username = request.getParameter("Username");
        String Password = request.getParameter("Password");
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps = con.prepareStatement("INSERT INTO Users (Username, Password) VALUES (?,?)");
            ps.setString(1, Username);
            ps.setString(2, Password);
            int rowsaffected = ps.executeUpdate();
            if (rowsaffected == 1){
                session.setAttribute("flashMessage", "Registration successful! Please log in.");
                session.setAttribute("nextUrl", "index.html");
                response.sendRedirect("redirection.jsp");
            }
            else{
                out.println(rowsaffected);
            }
            
        } catch(Exception e){
            e.printStackTrace();
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
