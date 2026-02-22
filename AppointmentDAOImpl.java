package com.appointment.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.appointment.model.Appointment;
import com.appointment.util.DBConnection;

public class AppointmentDAOImpl implements AppointmentDAO {

    @Override
    public void addAppointment(Appointment appointment) {
        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO appointments(clientname, service, date, time) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, appointment.getClientname());
            ps.setString(2, appointment.getService());
            ps.setString(3, appointment.getDate());
            ps.setString(4, appointment.getTime());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Appointment> getAllAppointments() {

        List<Appointment> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM appointments";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Appointment ap = new Appointment(
                        rs.getInt("appointmentid"),
                        rs.getString("clientname"),
                        rs.getString("service"),
                        rs.getString("date"),
                        rs.getString("time"));

                list.add(ap);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public void deleteAppointment(int id) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "DELETE FROM appointments WHERE appointmentid=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}