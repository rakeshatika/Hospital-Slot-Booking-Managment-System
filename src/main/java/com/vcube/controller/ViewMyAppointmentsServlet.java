package com.vcube.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

import com.vcube.Dao.DAO;
import com.vcube.Dao.DAOpatient;
import com.vcube.model.ViewAppointment;

@WebServlet("/ViewMyAppointmentsServlet")
public class ViewMyAppointmentsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // security check
        if (session == null ||!"PATIENT".equalsIgnoreCase((String) session.getAttribute("role"))) {
            response.sendRedirect("Loginservlet");
            return;
        }

        int patientid = (int) session.getAttribute("userid");
        System.out.println(patientid);
        DAOpatient dao1 =new  DAOpatient();
        List<ViewAppointment> appointments =
                dao1.getAppointmentsByPatient(patientid);

        request.setAttribute("appointments", appointments);
        request.getRequestDispatcher("Viewappointmentpatient.jsp")
               .forward(request, response);
    }
}
