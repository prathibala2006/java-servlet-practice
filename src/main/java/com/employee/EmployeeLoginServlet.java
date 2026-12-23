package com.employee;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/EmployeeLogin")
public class EmployeeLoginServlet  extends HttpServlet{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	/**
	 * 
	 */
	
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.setContentType("text/html;charset=UTF-8");
		
		String userName = req.getParameter("username");
		String password = req.getParameter("password");
		
		
		if ("admin".equals(userName) && "1234".equals(password)) {

		    req.getRequestDispatcher("/EmployeeDashboard")
		       .forward(req, resp);

		} else {

		    req.setAttribute("errorMessage",
		                     "Invalid username or password");

		    req.getRequestDispatcher("/EmployeeLoginError")
		       .forward(req, resp);
		}
		
	}
}
