package com.employee;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/EmployeeRegister")
public class EmployeeRegisterServlet extends HttpServlet{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest  request , HttpServletResponse response)
	throws ServletException , IOException{
		
		response.setContentType("text/html;charset=UTF-8");
		
		String id = request.getParameter("id");
		String name = request.getParameter("empName");
		String department = request.getParameter("dept");
		String salary = request.getParameter("salary");
		
		PrintWriter out =  response.getWriter();
		
		boolean isValid = true;
		
		
		
		
		// Validation for ID :
		
		
		if (id == null || id.trim().isEmpty()) {
		    out.println("<h2>Employee ID is required</h2>");
		    isValid = false;
		} else {
		    try {
		        int empId = Integer.parseInt(id.trim());

		        if (empId <= 0) {
		            out.println("<h2>Invalid ID</h2>");
		            isValid = false;
		        }

		    } catch (NumberFormatException e) {
		        out.println("<h2>Employee ID must be an integer</h2>");
		        isValid = false;
		    }
		}
		
		
		
		//Validation for name 
		
		if(name == null || name.trim().length() < 3) {
			out.println("<h2> Invalid name  </h2>");
			isValid = false ;
		}
		
		
		// Validation for Department 
		
		if(department == null || department.trim().isEmpty() ) {
			out.println("<h2> Invalid Department  </h2>");
			isValid = false ;
		}
		
		// Validation for Salary
		
		if (salary == null || salary.trim().isEmpty()) {
		    out.println("<h2>Salary is required</h2>");
		    isValid = false;
		} else {
		    try {
		        double empSalary = Double.parseDouble(salary.trim());

		        if (!Double.isFinite(empSalary) || empSalary <= 0) {
		            out.println("<h2>Invalid Salary</h2>");
		            isValid = false;
		        }

		    } catch (NumberFormatException e) {
		        out.println("<h2>Salary must be numeric</h2>");
		        isValid = false;
		    }
		}
		
		
		
		if(isValid) {
		out.println("<h2>Employee Registration Details</h2>");
		out.println("<p>Employee ID: " + id + "</p>");
		out.println("<p>Employee Name: " + name + "</p>");
		out.println("<p>Department: " + department + "</p>");
		out.println("<p>Salary: " + salary + "</p>");
		}
		if(!isValid) {
			out.println("<h2> Invalid Information ReEnter Information  </h2>");
		}
		
				
		
	}

}
