package com.employee;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/EmployeeLoginError")
public class EmployeeLoginErrorServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        String message =
                (String) req.getAttribute("errorMessage");

        PrintWriter out = resp.getWriter();

        out.println("<h2>Login Failed!</h2>");
        out.println("<p>" + message + "</p>");
        out.println("<a href='employee-login.html'>Try Again</a>");
    }
}
