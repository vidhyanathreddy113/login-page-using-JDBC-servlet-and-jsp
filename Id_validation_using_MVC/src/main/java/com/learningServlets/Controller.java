package com.learningServlets;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Controller
 */
@WebServlet("/controller")
public class Controller extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String nameString = request.getParameter("name");
		int Id = Integer.parseInt(request.getParameter("id"));
		
		Model mod = new Model(nameString, Id);
		request.setAttribute("model", mod);
		
		if(Id > 0 ) {
			RequestDispatcher rDispatcher = request.getRequestDispatcher("view.jsp");
			rDispatcher.forward(request, response);
		}
		else {
			RequestDispatcher rDispatcher = request.getRequestDispatcher("ErrorPage.jsp");
			rDispatcher.forward(request, response);
		}
	}

}
