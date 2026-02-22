package com.appointment.model;

public class Appointment {

    private int appointmentid;
    private String clientname;
    private String service;
    private String date;
    private String time;

    public Appointment() {}

    public Appointment(String clientname, String service, String date, String time) {
        this.clientname = clientname;
        this.service = service;
        this.date = date;
        this.time = time;
    }

    public Appointment(int appointmentid, String clientname, String service, String date, String time) {
        this.appointmentid = appointmentid;
        this.clientname = clientname;
        this.service = service;
        this.date = date;
        this.time = time;
    }

    public int getAppointmentid() { return appointmentid; }
    public void setAppointmentid(int appointmentid) { this.appointmentid = appointmentid; }

    public String getClientname() { return clientname; }
    public void setClientname(String clientname) { this.clientname = clientname; }

    public String getService() { return service; }
    public void setService(String service) { this.service = service; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }
}




