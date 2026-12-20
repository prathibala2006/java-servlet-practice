package com.employee;

import java.io.IOException;
import java.io.PrintWriter;
import java.rmi.ServerException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/EmployeeSkills")

public class EmployeeSkillsServlet extends HttpServlet {
	
	/**
	 * 
	 */
	
	
	private static final long serialVersionUID = 1L;
	
	
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServerException, IOException{
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		
		String emp_name = request.getParameter("empName");
		String[] skills = request.getParameterValues("skills");
		
		out.println("<html>");
		out.println("<body>");
		
		if(emp_name == null || emp_name.trim().isEmpty()) {
			out.println("<h3>Employee is name required</h3>");
		}else if(skills == null || skills.length == 0) {
			out.println("<h3>Please selecct at least one Skills</h3>");
		}
		else {
			out.println("<h1> Welcome"+ emp_name +"!</h1>");
			out.println("<h3>Your Skills</h3>");
			for(String skill : skills) {
				out.println("<pr>" + skill+ "</pr>");
			}
		}
		
		
	}

}
