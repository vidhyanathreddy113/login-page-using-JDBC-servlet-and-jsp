package com.Servlets;

import java.awt.Color;
import java.awt.Font;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.ConnectException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/first","root","mysql");
			
			String nString = request.getParameter("userName");
			String pString = request.getParameter("pass");
			
//			PreparedStatement pStatement = con.prepareStatement("select uName from users where uName=? and password=?");
//			pStatement.setString(1,	nString);
//			pStatement.setString(2,	pString);
//			ResultSet rSet = pStatement.executeQuery();			
		
			
			Statement statement = con.createStatement();
			
			ResultSet rSet = statement.executeQuery("select * from users where uName='"+nString+"' and password='"+pString+"'");
			
			if(rSet.next()) {
				RequestDispatcher rDispatcher = request.getRequestDispatcher("welcome.jsp");
				rDispatcher.forward(request, response);
			}
			else {
				PrintWriter pWriter = response.getWriter();
				pWriter.print("<font color=red size=18> LoginFailed!! <br>");
				pWriter.print("<a href=login.jsp>Try agin</a>");
			}
		
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			
	}

}
