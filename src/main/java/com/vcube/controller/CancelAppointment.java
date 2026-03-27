package com.vcube.controller;

import java.io.IOException;

import com.vcube.Dao.DAOpatient;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/CancelAppointmentServlet")
public class CancelAppointment extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||!"Patient".equalsIgnoreCase((String) session.getAttribute("role"))) {
            response.sendRedirect("Loginservlet");
            return;
        }

        int appointmentId = Integer.parseInt(request.getParameter("id"));

        DAOpatient dao1 = new DAOpatient();
        dao1.cancelAppointment(appointmentId);

        response.sendRedirect("ViewMyAppointmentsServlet");
    }
}
