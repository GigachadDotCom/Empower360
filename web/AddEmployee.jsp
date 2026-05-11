<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Add Employee</title>
    </head>
    <body>
        <form action = 'AddEmployeeServlet' method = 'post'>
            emp_id: <input type = 'number' name = 'emp_id'> <br>
            name: <input type = 'text' name = 'name'> <br>
            age: <input type = 'number' name = 'age'> <br>
            gender: <input type = 'text' name = 'gender'> <br>
            email: <input type = 'text' name = 'email'> <br>
            phone: <input type = 'number' name = 'phone'> <br>
            address: <input type = 'text' name = 'address'> <br>
            join_date: <input type = 'date' name = 'join_date'> <br>
            dept_id: <input type = 'number' name = 'dept_id'> <br>
            department: <input type = 'text' name = 'department'> <br>
            designation: <input type = 'text' name = 'designation'> <br>
            salary: <input type = 'number' name = 'salary'> <br>
            <input type = 'submit'  value = 'Add'>
        </form>
    </body>
</html>
