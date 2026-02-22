package com.appointment.servlet;

import java.io.IOException;
import com.appointment.dao.AppointmentDAO;
import com.appointment.dao.AppointmentDAOImpl;
import com.appointment.model.Appointment;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addAppointment")
public class AddAppointmentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Handles the FORM SUBMISSION from add.jsp
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Capture parameters from add.jsp [cite: 8]
        // Note: names "name", "doctor", "date", "time" must match the 'name' attribute in add.jsp
        String name = request.getParameter("name");
        String doctor = request.getParameter("doctor");
        String date = request.getParameter("date");
        String time = request.getParameter("time");

        // 2. Create Model object 
        // This uses the constructor: Appointment(String clientname, String service, String date, String time)
        Appointment appointment = new Appointment(name, doctor, date, time);

        // 3. Use the DAO to save to the database 
        AppointmentDAO dao = new AppointmentDAOImpl();
        
        try {
            dao.addAppointment(appointment);
            
            // 4. Redirect to the View Servlet URL pattern to see the list [cite: 7]
            response.sendRedirect("viewAppointments"); 
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }

    // Handles accidental page refreshes or direct URL access
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirect back to the entry form instead of showing a 405 error
        response.sendRedirect("add.jsp");
    }
}