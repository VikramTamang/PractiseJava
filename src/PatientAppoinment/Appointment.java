package PatientAppoinment;

import java.util.Stack;

public class Appointment {
    protected int appointmentId;
    protected  int patientId;
    protected  int doctorId;
    protected int date;
    protected int timeSlot;
    protected String status;

    public Appointment( int appointmentId, int patientId, int doctorId, int date, int timeSlot, String status){
        this.appointmentId = appointmentId;
        this.doctorId = doctorId;
        this. patientId = patientId;
        this.date = date;
        this.timeSlot = timeSlot;
        this.status = status;
    }

    public int getAppointmentId(){
        return appointmentId;
    }

    public int getPatientId(){
        return patientId;
    }

    public int getDoctorId(){
     return doctorId;
    }

    public int getDate(){
        return date;
    }

    public int getTimeSlot(){
        return timeSlot;
    }

    public String getStatus(){
        return status;
    }

    @Override
    public String toString(){
        return String.format("Appointment Id:   |  Patient Id:  |  Doctor Id :  |  Date :  |  Time Slot:  |  Status:   ", appointmentId, patientId, doctorId, date, timeSlot, status);
    }
}
