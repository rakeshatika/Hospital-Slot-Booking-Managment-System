package com.vcube.controller;

import java.io.IOException;
import java.sql.Date;
import java.sql.Time;

import com.vcube.Dao.DAO;
import com.vcube.model.ViewAppointment;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateAppointment")
public class UpdateAppointment extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int appointmentId = Integer.parseInt(request.getParameter("id"));

        DAO dao = new DAO();
        ViewAppointment appointment = dao.getAppointmentById(appointmentId);

        if (appointment == null) {
            response.sendRedirect("ViewMyAppointmentsServlet");
            return;
        }

        request.setAttribute("appointment", appointment);
        request.getRequestDispatcher("Updateappointment.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int appointmentId = Integer.parseInt(request.getParameter("id"));
            Date date = Date.valueOf(request.getParameter("date"));
            Time time = Time.valueOf(request.getParameter("time") + ":00");

            DAO dao = new DAO();

            // ✅ correct method
            int doctorId = dao.getDoctorIdByAppointmentId(appointmentId);

            if (doctorId <= 0) {
                response.sendRedirect("ViewMyAppointmentsServlet");
                return;
            }

            // ✅ availability check
            if (!dao.isDoctorAvailable(doctorId, time)) {

                Time[] range = dao.getDoctorAvailableTime(doctorId);

                request.setAttribute("error", "time");
                request.setAttribute("from", range[0].toString().substring(0, 5));
                request.setAttribute("to", range[1].toString().substring(0, 5));

                request.setAttribute("appointment",
                        dao.getAppointmentById(appointmentId));

                request.getRequestDispatcher("Updateappointment.jsp")
                       .forward(request, response);
                return;
            }

            boolean updated = dao.updateAppointment(appointmentId, date, time);

            if (updated) {
                response.sendRedirect("ViewMyAppointmentsServlet");
            } else {
                request.setAttribute("error", "Update failed");
                request.setAttribute("appointment",
                        dao.getAppointmentById(appointmentId));

                request.getRequestDispatcher("Updateappointment.jsp")
                       .forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("ViewMyAppointmentsServlet");
        }
    }
}