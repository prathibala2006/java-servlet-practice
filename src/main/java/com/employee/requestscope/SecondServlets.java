package com.employee.requestscope;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/SecondServlets")
public class SecondServlets  extends HttpServlet {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


		resp.setContentType("text/html;charset=UTF-8");


		String employeeName = (String) req.getAttribute("employeeName");

		PrintWriter  out = resp.getWriter();

		    out.println("<html>");
	        out.println("<body>");

	        out.println("<h2>Employee Details</h2>");
	        out.println("<p>Employee Name: " + employeeName + "</p>");

	        out.println("</body>");
	        out.println("</html>");

	}

}
