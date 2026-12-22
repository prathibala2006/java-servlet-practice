package com.employee;

import java.io.IOException;
import java.io.PrintWriter;
import java.rmi.ServerException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/EmployeeSkillsPost")
public class EmployeeSkillsPostServlet  extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest request , HttpServletResponse response)
			throws ServletException , IOException{
		
		String[] skills = request.getParameterValues("skills");
		
		String empName = request.getParameter("empName");
		
		response.setContentType("text/html;charset=UTF-8");
		
		
		PrintWriter out = response.getWriter();
		
		
		if (empName == null || empName.trim().isEmpty()) {
			
		    out.println("<h2>Employee name is required</h2>");
		}
		
		
		if(skills == null || skills.length == 0) {
			
			out.println("<h2>Select Atlest one Skills </h2>");
			
		}
		else {
			for(String skill :skills) {
				out.println("<p3>" + skill +"</p3>");
			}
		}
	}
	

}
