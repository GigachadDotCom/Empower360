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

@WebServlet(urlPatterns = {"/editemployee2"})
public class editemployee2 extends HttpServlet {


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        try{
            Connection con = DBUtil.getConnection();
            int i = 0;
            if ("employee".equals(session.getAttribute("type"))) {
                String query = "UPDATE employee SET gender = ?, email = ?, phone = ?, address = ?";
                PreparedStatement pr = con.prepareStatement(query);
                pr.setString(1, request.getParameter("gender"));
                pr.setString(2, request.getParameter("email"));
                pr.setInt(3, Integer.parseInt(request.getParameter("phone")));
                pr.setString(4, request.getParameter("address"));
                i = pr.executeUpdate();
            }
            else if ("HR".equals(session.getAttribute("type"))) {
                String query = "UPDATE employee SET name = ?, age = ?, gender = ?, email = ?, phone = ?, address = ?, join_date = ?, dept_id = ?, department = ?, designation = ?, salary = ? where emp_id = ?";
                PreparedStatement pr = con.prepareStatement(query);
                pr.setString(1, request.getParameter("name"));
                pr.setInt(2, Integer.parseInt(request.getParameter("age")));
                pr.setString(3, request.getParameter("gender"));
                pr.setString(4, request.getParameter("email"));
                pr.setInt(5, Integer.parseInt(request.getParameter("phone")));
                pr.setString(6, request.getParameter("address"));
                pr.setString(7, request.getParameter("join_date"));
                pr.setInt(8, Integer.parseInt(request.getParameter("dept_id")));
                pr.setString(9, request.getParameter("department"));
                pr.setString(10, request.getParameter("designation"));
                pr.setInt(11, Integer.parseInt(request.getParameter("salary")));
                pr.setInt(12, Integer.parseInt(request.getParameter("emp_id")));
                i = pr.executeUpdate();
            }
            if (i >= 0) {
                session.setAttribute("flashMessage", "Employee details updated.");
                session.setAttribute("nextUrl", "DashboardServlet");
                response.sendRedirect("redirection.jsp");
            }
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
