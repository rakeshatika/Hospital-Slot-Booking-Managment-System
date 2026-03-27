package com.vcube.controller;

import java.io.IOException;

import com.vcube.Dao.DAO;
import com.vcube.model.Loginmodel;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Loginservlet")
public class Loginservlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("Login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        Loginmodel lm = new Loginmodel();
        lm.setUsername(username);
        lm.setPassword(password);

        DAO dao = new DAO();
        
        String role = dao.selectstatement(lm);   
        
        if (role != null) {

            HttpSession session = request.getSession();
            session.setAttribute("userid", lm.getUserid());
            session.setAttribute("username", lm.getUsername());
            session.setAttribute("role", role);

            if ("DOCTOR".equalsIgnoreCase(role)) {
                response.sendRedirect("doctor-dashboard.jsp");
            } else if ("PATIENT".equalsIgnoreCase(role)) {
                response.sendRedirect("patient-dashboard.jsp");
            } else if ("ADMIN".equalsIgnoreCase(role)) {
                response.sendRedirect("admin-dashboard.jsp");
            }

        } else {
            response.sendRedirect("Login.jsp");
        }
    }
}