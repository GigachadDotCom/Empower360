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

@WebServlet(urlPatterns = {"/AddEmployeeServlet"})
public class AddEmployeeServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        try (Connection con = DBUtil.getConnection()) {
            String query = "INSERT INTO employee VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, Integer.parseInt(request.getParameter("emp_id")));
            ps.setString(2, request.getParameter("name"));
            ps.setInt(3, Integer.parseInt(request.getParameter("age")));
            ps.setString(4, request.getParameter("gender"));
            ps.setString(5, request.getParameter("email"));
            ps.setInt(6, Integer.parseInt(request.getParameter("phone")));
            ps.setString(7, request.getParameter("address"));
            ps.setString(8, request.getParameter("join_date"));
            ps.setInt(9, Integer.parseInt(request.getParameter("dept_id")));
            ps.setString(10, request.getParameter("department"));
            ps.setString(11, request.getParameter("designation"));
            ps.setInt(12, Integer.parseInt(request.getParameter("salary")));
            int i = ps.executeUpdate();
            if (i == 1) {
                session.setAttribute("flashMessage", "Employee Added.");
                session.setAttribute("nextUrl", "DashboardServlet");
                response.sendRedirect("redirection.jsp");
            } else {out.println(i);}
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
            
        }
    }

}
