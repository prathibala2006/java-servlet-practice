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

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		
		
		
		
		
		// Retrieve parameters   : 
		
		String id = request.getParameter("id");
		String name = request.getParameter("empName");
		String dept = request.getParameter("dept");
		String salary = request.getParameter("salary");
		
		// get PrintWriters  
				PrintWriter out = response.getWriter();
				
				
				

		boolean isValid = true;
		
		// ID validation
		if (id == null || id.trim().isEmpty()) {
		    out.println("Employee ID cannot be empty");
		    isValid = false;
		} else {
		    try {
		        int empId = Integer.parseInt(id);
		
		        if (empId <= 0) {
		            out.println("Employee ID must be positive");
		            isValid = false;
		        }
		
		    } catch (NumberFormatException e) {
		        out.println("Employee ID must be a valid integer");
		        isValid = false;
		    }
		}
		
		// Name validation
		if (name == null || name.trim().isEmpty()) {
		    out.println("Employee Name cannot be empty");
		    isValid = false;
		} else if (name.trim().length() < 3) {
		    out.println("Employee Name must contain at least 3 characters");
		    isValid = false;
		}
		
		// Department validation
		if (dept == null || dept.trim().isEmpty()) {
		    out.println("Department cannot be empty");
		    isValid = false;
		}
		
		// Salary validation
		if (salary == null || salary.trim().isEmpty()) {
		    out.println("Salary cannot be empty");
		    isValid = false;
		} else {
		    try {
		        double empSalary = Double.parseDouble(salary);
		
		        if (empSalary <= 0) {
		            out.println("Salary must be greater than zero");
		            isValid = false;
		        }
		
		    } catch (NumberFormatException e) {
		        out.println("Salary must be a valid number");
		        isValid = false;
		    }
		}
		


				
		
		
	
	     // display responses 
		
		if(isValid) {
		out.println("<html>");
	    out.println("<head><title>Employee Details</title></head>");
	    out.println("<body>");
	    
	    
	    out.println("<h1>Welcome " + name + "!</h1>");
		
	    out.println("<h3>Employee Details</h3>");
	    out.println("<p>Employee ID: " + id + "</p>");
	    out.println("<p>Employee Name: " + name + "</p>");
	    out.println("<p>Department: " + dept + "</p>");
	    out.println("<p>Employee Salary: " + salary + "</p>");
	    
	    out.println("</body>");
	    out.println("</html>");
		}
	
	}

}
