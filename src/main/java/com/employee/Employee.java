
package com.employee;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Employee")
public class Employee extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        // Retrieve parameters
        String id = request.getParameter("id");
        String name = request.getParameter("empName");
        String dept = request.getParameter("dept");
        String salary = request.getParameter("salary");

        boolean isValid = true;

        // Start HTML response
        out.println("<html>");
        out.println("<head><title>Employee Details</title></head>");
        out.println("<body>");

        out.println("<h2>Employee Validation</h2>");

        // ID validation
        if (id == null || id.trim().isEmpty()) {

            out.println("<p>Employee ID cannot be empty</p>");
            isValid = false;

        } else {
            try {
                int empId = Integer.parseInt(id.trim());

                if (empId <= 0) {
                    out.println("<p>Employee ID must be positive</p>");
                    isValid = false;
                }

            } catch (NumberFormatException e) {
                out.println("<p>Employee ID must be a valid integer</p>");
                isValid = false;
            }
        }

        // Name validation
        if (name == null || name.trim().isEmpty()) {

            out.println("<p>Employee Name cannot be empty</p>");
            isValid = false;

        } else if (name.trim().length() < 3) {

            out.println("<p>Employee Name must contain at least 3 characters</p>");
            isValid = false;
        }

        // Department validation
        if (dept == null || dept.trim().isEmpty()) {

            out.println("<p>Department cannot be empty</p>");
            isValid = false;
        }

        // Salary validation
        if (salary == null || salary.trim().isEmpty()) {

            out.println("<p>Salary cannot be empty</p>");
            isValid = false;

        } else {
            try {
                double empSalary = Double.parseDouble(salary.trim());

                if (!Double.isFinite(empSalary) || empSalary <= 0) {
                    out.println("<p>Salary must be a valid positive number</p>");
                    isValid = false;
                }

            } catch (NumberFormatException e) {
                out.println("<p>Salary must be a valid number</p>");
                isValid = false;
            }
        }

        // Display employee details only if valid
        if (isValid) {

            out.println("<h1>Welcome " + escapeHtml(name.trim()) + "!</h1>");

            out.println("<h3>Employee Details</h3>");
            out.println("<p>Employee ID: " + id + "</p>");
            out.println("<p>Employee Name: " + escapeHtml(name.trim()) + "</p>");
            out.println("<p>Department: " + escapeHtml(dept.trim()) + "</p>");
            out.println("<p>Employee Salary: " + salary + "</p>");
        }

        out.println("</body>");
        out.println("</html>");
    }

    // Escape user-provided text before displaying it in HTML
    private String escapeHtml(String value) {
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#x27;");
    }
}
