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


@WebServlet(urlPatterns = {"/editEmployee"})
public class editEmployee extends HttpServlet {
@Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int emp_id = Integer.parseInt(request.getParameter("emp_id"));
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        try {
            Connection con = DBUtil.getConnection();
            String query = "select * from employee where emp_id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, emp_id);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                out.println("<h3>Employee not found</h3>");
                return;
            }
            HttpSession session = request.getSession();
            if ("employee".equals(session.getAttribute("type"))) {
                out.println("<form action = 'editemployee2' method = 'post'>");
                out.println("email: <input type = 'text' value = " + rs.getString("email") + " name = 'email'> <br>");
                out.println("phone: <input type = 'number' value = " + rs.getString("phone") + " name = 'phone'> <br>");
                out.println("address: <input type = 'text' value = " + rs.getString("address") + " name = 'address'> <br>");
                out.println("gender: <input type = 'text' value = " + rs.getString("gender") + " name = 'gender'> <br>");
                out.println("<input type = 'submit' value = 'Update'>");
                out.println("</form>");
            }
            else if ("HR".equals(session.getAttribute("type"))) {
                out.println("<form action = 'editemployee2' method = 'post'>");
                out.println("emp_id: <input type = 'number' value = " + rs.getString("emp_id") + " name = 'emp_id'> <br>");
                out.println("name: <input type = 'text' value = " + rs.getString("name") + " name = 'name'> <br>");
                out.println("age: <input type = 'number' value = " + rs.getString("age") + " name = 'age'>");
                out.println("gender: <input type = 'text' value = " + rs.getString("gender") + " name = 'gender'> <br>");
                out.println("email: <input type = 'text' value = " + rs.getString("email") + " name = 'email'> <br>");
                out.println("phone: <input type = 'number' value = " + rs.getString("phone") + " name = 'phone'> <br>");
                out.println("address: <input type = 'text' value = " + rs.getString("address") + " name = 'address'> <br>");
                out.println("join_date: <input type = 'text' value = " + rs.getString("join_date") + " name = 'join_date'> <br>");
                out.println("dept_id: <input type = 'number' value = " + rs.getString("dept_id") + " name = 'dept_id'> <br>");
                out.println("department: <input type = 'text' value = " + rs.getString("department") + " name = 'department'> <br>");
                out.println("designation: <input type = 'text' value = " + rs.getString("designation") + " name = 'designation'> <br>");
                out.println("salary: <input type = 'number' value = " + rs.getString("salary") + " name = 'salary'> <br>");
                out.println("<input type = 'submit' value = 'Update'>");
                out.println("</form>");
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}

