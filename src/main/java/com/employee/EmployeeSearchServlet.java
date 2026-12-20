package com.employee;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/EmployeeSearch")
public class EmployeeSearchServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	
	@Override
	protected void doGet(HttpServletRequest request,
             HttpServletResponse response)
             throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		
		String id = request.getParameter("id");
		String dept = request.getParameter("dept");
		
		boolean falg = true ;
		 
		 
		if( (id == null || id.trim().isEmpty())) { 
			
			out.println("Employee Id is Requesred :");
			falg = false;
			
			
		}
		
		
		
		if(falg) {
			if(dept == null || dept.trim().isEmpty()) {
				out.println("Display: Searching in all departments");
			}
			else {
				out.println("Searching in department + " + dept);
			}
		}
		
	}
}
