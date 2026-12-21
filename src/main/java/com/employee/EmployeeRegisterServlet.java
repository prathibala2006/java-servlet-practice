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
		
	

		out.println("<h2>Employee Registration Details</h2>");
		out.println("<p>Employee ID: " + id + "</p>");
		out.println("<p>Employee Name: " + name + "</p>");
		out.println("<p>Department: " + department + "</p>");
		out.println("<p>Salary: " + salary + "</p>");
		
				
		
	}

}
