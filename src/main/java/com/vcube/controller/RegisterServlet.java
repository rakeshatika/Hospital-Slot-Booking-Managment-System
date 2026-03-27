package com.vcube.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.vcube.Dao.DAO;
import com.vcube.model.registermodel;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String Username= request.getParameter("username");

		String password = request.getParameter("password");
		String email = request.getParameter("email");

		registermodel rm = new registermodel();
		rm.setUsername(Username);
		rm.setEmail(email);
		rm.setPassword(password);

		DAO dao = new DAO();

		boolean status = dao.insertstatement(rm);

		

		if (status) {
			RequestDispatcher rs=request.getRequestDispatcher("Login.jsp");
			rs.include(request, response);
		} else {
			RequestDispatcher rs=request.getRequestDispatcher("Register.jsp");
			rs.include(request, response);
		}
	}
}