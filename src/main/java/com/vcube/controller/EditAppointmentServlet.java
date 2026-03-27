package com.vcube.controller;

import java.io.IOException;
import java.sql.Date;
import java.sql.Time;

import com.vcube.Dao.DAO;
import com.vcube.Dao.DAOpatient;
import com.vcube.model.ViewAppointment;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;



	@WebServlet("/UpdateAppointmentServlet")
	public class EditAppointmentServlet extends HttpServlet {

	    @Override
	    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        int id = Integer.parseInt(request.getParameter("id"));

	        DAO dao = new DAO();
	        ViewAppointment a=(ViewAppointment) dao.getAppointmentsByDoctorId(id);

	        request.setAttribute("appointment",a);
	        request.getRequestDispatcher("editappointment.jsp")
	               .forward(request, response);
	    }

	    @Override
	    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        int id=Integer.parseInt(request.getParameter("id"));
	        Date date=Date.valueOf(request.getParameter("date"));
	        Time time=Time.valueOf(request.getParameter("time") + ":00");

	        
	        response.sendRedirect("ViewMyAppointmentsServlet");
	    }
	}
