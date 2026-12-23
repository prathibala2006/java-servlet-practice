
package com.employee;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/EmployeeSuccess")
public class EmployeeSuccessServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        String id = req.getParameter("id");
        String name = req.getParameter("empName");
        String department = req.getParameter("dept");
        String salary = req.getParameter("salary");

        PrintWriter out = resp.getWriter();

        out.println("<html>");
        out.println("<head><title>Registration Success</title></head>");
        out.println("<body>");

        out.println("<h2>Employee Registration Successful!</h2>");
        out.println("<p>Employee ID: " + id + "</p>");
        out.println("<p>Employee Name: " + name + "</p>");
        out.println("<p>Department: " + department + "</p>");
        out.println("<p>Salary: " + salary + "</p>");

        out.println("</body>");
        out.println("</html>");
    }
}
