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


@WebServlet(urlPatterns = {"/DashboardServlet"})
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        String type = (String) session.getAttribute("type");
        int emp_id = (int) session.getAttribute("emp_id");
        PrintWriter out = response.getWriter();
        response.setContentType("text/html");
        try {
            Connection con = DBUtil.getConnection();
            Statement stmt = con.createStatement();
            if ("HR".equals(type)) {
                ResultSet rs2 = stmt.executeQuery("select * from employee");
            
                    out.println("<table>");
                    out.println("<tr>");
                    out.println("<th>emp_id</th>");
                    out.println("<th>name</th>");
                    out.println("<th>age</th>");
                    out.println("<th>gender</th>");
                    out.println("<th>email</th>");
                    out.println("<th>phone</th>");
                    out.println("<th>address</th>");
                    out.println("<th>join_date</th>");
                    out.println("<th>dept_id</th>");
                    out.println("<th>department</th>");
                    out.println("<th>designation</th>");
                    out.println("<th>salary</th>");
                    out.println("<th>action</th>");
                    out.println("</tr>");
                
                boolean any = false;
                while (rs2.next()) {
                    any = true;
                    out.println("<tr>");
                    out.println("<td>" + rs2.getInt("emp_id") + "</td>");
                    out.println("<td>" + rs2.getString("name") + "</td>");
                    out.println("<td>" + rs2.getInt("age") + "</td>");
                    out.println("<td>" + rs2.getString("gender") + "</td>");
                    out.println("<td>" + rs2.getString("email") + "</td>");
                    out.println("<td>" + rs2.getInt("phone") + "</td>");
                    out.println("<td>" + rs2.getString("address") + "</td>");
                    out.println("<td>" + rs2.getString("join_date") + "</td>");
                    out.println("<td>" + rs2.getInt("dept_id") + "</td>");
                    out.println("<td>" + rs2.getString("department") + "</td>");
                    out.println("<td>" + rs2.getString("designation") + "</td>");
                    out.println("<td>" + rs2.getInt("salary") + "</td>");
                    out.println("<td><a href = 'editEmployee?emp_id=" + rs2.getInt("emp_id") + "'> Edit </a> | <a href = 'deleteEmployee?emp_id=" + rs2.getInt("emp_id") + "' onclick='return confirm(\"Are you sure?\")'> Delete </a></td>");
                    out.println("</tr>");
                }
                out.println("</table>");
                if (!any) out.println("<p>No employees yet.</p>");
                out.println("<a href='AddEmployee.jsp'> <input type = 'button' value = 'Add Employee'> </a>");
            }
            else if("employee".equals(type)) {
                PreparedStatement ps1 = con.prepareStatement("select * from employee where emp_id = ?");
                ps1.setInt(1, emp_id);
                ResultSet rs3 = ps1.executeQuery();
                if (rs3.next()) {
                    out.println("<table>");
                    out.println("<tr>");
                    out.println("<th>emp_id</th>");
                    out.println("<th>name</th>");
                    out.println("<th>age</th>");
                    out.println("<th>gender</th>");
                    out.println("<th>email</th>");
                    out.println("<th>phone</th>");
                    out.println("<th>address</th>");
                    out.println("<th>join_date</th>");
                    out.println("<th>dept_id</th>");
                    out.println("<th>department</th>");
                    out.println("<th>designation</th>");
                    out.println("<th>salary</th>");
                    out.println("<th>action</th>");
                    out.println("</tr>");
                    
                    out.println("<tr>");
                    out.println("<td>" + rs3.getInt("emp_id") + "</td>");
                    out.println("<td>" + rs3.getString("name") + "</td>");
                    out.println("<td>" + rs3.getInt("age") + "</td>");
                    out.println("<td>" + rs3.getString("gender") + "</td>");
                    out.println("<td>" + rs3.getString("email") + "</td>");
                    out.println("<td>" + rs3.getInt("phone") + "</td>");
                    out.println("<td>" + rs3.getString("address") + "</td>");
                    out.println("<td>" + rs3.getString("join_date") + "</td>");
                    out.println("<td>" + rs3.getInt("dept_id") + "</td>");
                    out.println("<td>" + rs3.getString("department") + "</td>");
                    out.println("<td>" + rs3.getString("designation") + "</td>");
                    out.println("<td>" + rs3.getInt("salary") + "</td>");
                    out.println("<td>" + rs3.getInt("phone") + "</td>");
                    out.println("<td><a href = 'editEmployee?emp_id=" + rs3.getInt("emp_id") + "'> Edit </a></td>");
                    out.println("</tr>");
                    out.println("</table>");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }

}
