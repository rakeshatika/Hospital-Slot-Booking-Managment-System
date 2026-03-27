package com.vcube.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import com.vcube.Dao.DAO;
import com.vcube.model.ViewAppointment;

	@WebServlet("/ViewAppointmentServlet")
	public class ViewAppointmentServlet extends HttpServlet {

	    @Override
	    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        HttpSession session = request.getSession(false);

	        if (session == null || session.getAttribute("userid") == null) {
	            // redirect to login servlet, NOT jsp
	            response.sendRedirect("Loginservlet");
	            return;
	        }

	     
	       int doctorId = (int) session.getAttribute("userid");
	        DAO dao = new DAO();
	        List<ViewAppointment> appointments =
	                dao.getAppointmentsByDoctorId(doctorId);

	        request.setAttribute("appointments", appointments);
	        request.getRequestDispatcher("Viewappointments.jsp")
	               .forward(request, response);
	    }
	}
