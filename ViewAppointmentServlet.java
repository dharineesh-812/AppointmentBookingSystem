package com.appointment.servlet;

import java.io.IOException;
import java.util.List;
import com.appointment.dao.AppointmentDAO;
import com.appointment.dao.AppointmentDAOImpl;
import com.appointment.model.Appointment;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/viewAppointments")
public class ViewAppointmentServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        AppointmentDAO dao = new AppointmentDAOImpl();
        List<Appointment> list = dao.getAllAppointments(); // Correctly fetches data 

        request.setAttribute("appointments", list);
        // Forward to your existing view.jsp 
        request.getRequestDispatcher("view.jsp").forward(request, response);
    }
}