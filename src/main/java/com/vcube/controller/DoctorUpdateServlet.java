package com.vcube.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.vcube.Dao.DAO;
import com.vcube.model.ViewAppointment;


@WebServlet("/DoctorUpdateServlet")
public class DoctorUpdateServlet extends HttpServlet {

    // Load update page
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    HttpSession session = request.getSession(false);

	    if (session == null ||
	        !"DOCTOR".equalsIgnoreCase((String) session.getAttribute("role"))) {
	        response.sendRedirect("Loginservlet");
	        return;
	    }

	    String idParam = request.getParameter("id");
	    if (idParam == null) {
	        response.sendRedirect("ViewAppointmentServlet");
	        return;
	    }

	    int appointmentId = Integer.parseInt(idParam);
	    int doctorId = (int) session.getAttribute("userid");

	    DAO dao = new DAO();

	    // 🔐 security check
	    if (!dao.isAppointmentBelongsToDoctor(appointmentId, doctorId)) {
	        response.sendRedirect("ViewAppointmentServlet");
	        return;
	    }

	    // ✅ Correct method
	    ViewAppointment appointment = dao.getAppointmentById(appointmentId);

	    request.setAttribute("appointment", appointment);
	    request.getRequestDispatcher("doctor-update.jsp")
	           .forward(request, response);
	}
    // Update status
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            !"DOCTOR".equalsIgnoreCase((String) session.getAttribute("role"))) {
            response.sendRedirect("Loginservlet");
            return;
        }
try {
	

        int appointmentId = Integer.parseInt(request.getParameter("id"));
        String status = request.getParameter("status");
        int doctorId = (int) session.getAttribute("userid");

        DAO dao = new DAO();

        // 🔐 security check again
        if (!dao.isAppointmentBelongsToDoctor(appointmentId, doctorId)) {
            response.sendRedirect("ViewAppointmentServlet");
            return;
        }

        String currentStatus = dao.getAppointmentStatus(appointmentId);

        if ("CANCELLED".equalsIgnoreCase(currentStatus)) {

            request.setAttribute("error",
                    "Cancelled appointments cannot be updated.");

            request.setAttribute("appointment",
                    dao.getAppointmentById(appointmentId));

            request.getRequestDispatcher("doctor-update.jsp")
                   .forward(request, response);
            return;
        }
            boolean updated = dao.updateAppointmentStatus(appointmentId, status);

            if (updated) {
                response.sendRedirect("ViewAppointmentServlet");
            } else {
                request.setAttribute("error", "Update failed.");
                request.setAttribute("appointment",
                        dao.getAppointmentById(appointmentId));

                request.getRequestDispatcher("doctor-update.jsp")
                       .forward(request, response);
            }
        }

        catch(Exception e) {
            e.printStackTrace();
            response.sendRedirect("ViewAppointmentServlet");
        
    
    }
    }

}