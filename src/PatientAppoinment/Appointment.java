package PatientAppoinment;

import java.util.Stack;

public class Appointment {
    protected String appointmentId;
    protected  String patientId;
    protected  String doctorId;
    protected String date;
    protected String timeSlot;
    protected String status;

    public Appointment( String appointmentId, String patientId, String doctorId, String date, String timeSlot, String status){
        this.appointmentId = appointmentId;
        this.doctorId = doctorId;
        this. patientId = patientId;
        this.date = date;
        this.timeSlot = timeSlot;
        this.status = status;
    }

    public String getAppointmentId(){
        return appointmentId;
    }

    public String getPatientId(){
        return patientId;
    }

    public String getDoctorId(){
     return doctorId;
    }

    public String getDate(){
        return date;
    }

    public String getTimeSlot(){
        return timeSlot;
    }

    public String getStatus(){
        return status;
    }

    @Override
    public String toString(){
        return String.format("Appointment Id:  " +appointmentId+ " | Patient Id: "+patientId+ " | Doctor Id :  "+doctorId+" | Date :  "+date+" | Time Slot:  "+timeSlot+" | Status:   " +status);
    }

    public void setStatus(String newStatus){
        this.status = newStatus;
    }
}
