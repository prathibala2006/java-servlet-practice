package com.employee.navigation;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/MainServlet")
public class MainServlet  extends HttpServlet{
	 /**
	 *
	 */
	private static final long serialVersionUID = 1L;

	 @Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

			resp.setContentType("text/html;charset=UTF-8");
			PrintWriter out = resp.getWriter();

			// Include Header

			RequestDispatcher rd =
			        req.getRequestDispatcher("/HeaderServlet");

			rd.include(req, resp);

			// main Content


			out.println("<h1>Welcome to Employee Management System</h1>");
			out.println("<p>Manage your employee information here.</p>");

			out.println("<h3>Available Operations</h3>");

			out.println("<ul>");
			out.println("<li>Register Employee</li>");
			out.println("<li>View Employee Details</li>");
			out.println("<li>Search Employee</li>");
			out.println("</ul>");



			 // include Footer


			RequestDispatcher rdFooter =
			        req.getRequestDispatcher("/FooterServlet");

			rdFooter.include(req, resp);



	}

}
