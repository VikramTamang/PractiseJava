package PatientAppoinment;
import javax.print.Doc;
import java.util.ArrayList;
import java.util.HashMap;

public class AppointmentManager {

    protected HashMap<Integer, Patient> patients;
    protected HashMap<Integer, Doctor> doctors;
    protected HashMap<Integer, Appointment> appointments;

    protected ArrayList<Appointment> appointmentsList;

    protected int appointmentCounter = 1;

    public AppointmentManager() {
        patients = new HashMap<>();
        doctors = new HashMap<>();
        appointments = new HashMap<>();
        appointmentsList = new ArrayList<>();
    }

    //Patients
    public void addPatient(int id, String name, int age, int phoneNum, String blood)
            throws Invalidappointmentexception {

        // Exception handling: duplicate ID check
        if (patients.containsKey(id)) {
            throw new Invalidappointmentexception("Patient with ID '" + id + "' already exists.");
        }
        if (age <= 0 || age > 120) {
            throw new Invalidappointmentexception("Invalid age: " + age + ". Must be between 1 and 120.");
        }

        Patient patient = new Patient(id, age, name, phoneNum, blood);
        patients.put(id, patient);  // HashMap: store patient
        System.out.println("\n Patient registered successfully!");
        System.out.println("  " + patient);
    }

    public void viewAllPatients(){
        if (patients.isEmpty()){
            System.out.println("No patents have been registered.");
            return;
        }

        System.out.println("=====All the Patients===== ");

        for (Patient p : patients.values()){
            System.out.println(" " +p);
        }
    }
    public Patient getPatients(int id)
        throws PatientnotFoundException {
        if (!patients.containsKey(id)) {
            throw  new PatientnotFoundException("Patients with this ID" + id + "not found.");
        }
        return patients.get(id);
    }

    //Doctor
    public void addDoctor(int id, int age, String name, int phoneNum, String specialization, String availabeTime )
        throws DoctornotFoundException{
            if(doctors.containsKey(id)){
                throw new DoctornotFoundException("No doctor of this " +id+ "found of this Id" );
            }
            Doctor doctor = new Doctor(id, age, name, phoneNum, specialization, availabeTime);
            doctors.put(id, doctor);
        System.out.println("Doctor has been added successfully. ");
        System.out.println(" " +doctor);
        }

        public void viewAllDoctor(){
        if (doctors.isEmpty()){
            System.out.println("Doctor is not registered. ");
            return;
        }
            System.out.println("All the Doctor list we've ");

        for (Doctor doc : doctors.values()){
            System.out.println("" +doc);
        }
        }

        public Doctor getDoctors(int id)
        throws DoctornotFoundException {
            if (!doctors.containsKey(id)) {
                throw new DoctornotFoundException("Patients with this ID" + id + "not found.");
            }
            return doctors.get(id);
        }

        //Appointment
        public void bookAppointment( int appointmentId, int patientId, int doctorId, int date, int timeSlot, String status)
                throws Invalidappointmentexception, PatientnotFoundException, DoctornotFoundException {

            // Exception: validate patient and doctor exist (throws if not)
            Patient patient = getPatients(patientId);
            Doctor  doctor  = getDoctors(doctorId);

            // Exception: check for double booking (same doctor, date, time)
            for (Appointment a : appointmentsList) {
                if (a.getDoctorId().equals(doctorId)
                        && a.getDate().equals(date)
                        && a.getTimeSlot().equals(timeSlot)
                        && a.getStatus().equals("Scheduled")) {
                    throw new Invalidappointmentexception(
                            "Dr. " + doctor.getName() + " already has an appointment on "
                                    + date + " at " + timeSlot + ". Please choose a different slot.");
                }
            }

            // Exception: date format check (basic)
            if (!date.matches("\\d{2}-\\d{2}-\\d{4}")) {
                throw new Invalidappointmentexception(
                        "Invalid date format: '" + date + "'. Use DD-MM-YYYY.");
            }

            int appointmentId = " " + String.format("%03d", appointmentCounter++);
            Appointment appt = new Appointment(appointmentId, patientId, doctorId, date, timeSlot, status);

            appointments.put(appointmentId, appt);   // HashMap: store by ID
            appointmentsList.add(appt);               // ArrayList: ordered list

            System.out.println("\n Appointment booked successfully!");
            System.out.println("  Patient  : " + patient.getName());
            System.out.println("  Doctor   : Dr. " + doctor.getName() + " (" + doctor.getSpecialization() + ")");
            System.out.println("  Date     : " + date + "  |  Time: " + timeSlot);
            System.out.println("  Appt ID  : " + appointmentId);
        }

    public void cancelAppointment(int appointmentId) throws Invalidappointmentexception {
        // HashMap: fast lookup by appointment ID
        if (!appointments.containsKey(appointmentId)) {
            throw new Invalidappointmentexception(
                    "Appointment ID '" + appointmentId + "' does not exist.");
        }

        Appointment appt = appointments.get(appointmentId);

        if (appt.getStatus().equals("Cancelled")) {
            throw new Invalidappointmentexception(
                    "Appointment '" + appointmentId + "' is already cancelled.");
        }

        appt.setStatus("Cancelled");
        System.out.println("\n✔ Appointment " + appointmentId + " has been cancelled.");
    }

    public void viewAllAppointments() {
        if (appointmentsList.isEmpty()) {
            System.out.println("\n  No appointments booked yet.");
            return;
        }
        System.out.println("\n========== ALL APPOINTMENTS ==========");
        // ArrayList: iterate in insertion order
        for (Appointment a : appointmentsList) {
            System.out.println("  " + a);
        }
        System.out.println("======================================");
    }

    public void viewAppointmentsByPatient(String patientId)
            throws PatientnotFoundException {

        getPatient(patientId); // throws if not found

        System.out.println("\n===== APPOINTMENTS FOR PATIENT: " + patientId + " =====");
        boolean found = false;
        // ArrayList: iterate and filter
        for (Appointment a : appointmentsList) {
            if (a.getPatientId().equals(patientId)) {
                System.out.println("  " + a);
                found = true;
            }
        }
        if (!found) System.out.println("  No appointments found for this patient.");
    }

    public void viewAppointmentsByDoctor(int doctorId)
            throws DoctornotFoundException {

        Doctor doc = getDoctors( doctorId); // throws if not found

        System.out.println("\n===== SCHEDULE FOR Dr. " + doc.getName() + " =====");
        boolean found = false;
        for (Appointment a : appointmentsList) {
            if (a.getDoctorId().equals(doctorId) && a.getStatus().equals("Scheduled")) {
                System.out.println("  " + a);
                found = true;
            }
        }
        if (!found) System.out.println("  No scheduled appointments.");
    }

    public void markCompleted(int appointmentId) throws Invalidappointmentexception {
        if (!appointments.containsKey(appointmentId)) {
            throw new Invalidappointmentexception(
                    "Appointment ID '" + appointmentId + "' does not exist.");
        }
        Appointment appt = appointments.get(appointmentId);
        if (!appt.getStatus().equals("Scheduled")) {
            throw new Invalidappointmentexception(
                    "Cannot mark as completed. Status is already: " + appt.getStatus());
        }
        appt.setStatus("Completed");
        System.out.println("\n✔ Appointment " + appointmentId + " marked as Completed.");
    }

    //  SAMPLE DATA
    private void loadSampleData() {
        try {
            // Add sample doctors

            // Add sample patients

            // Book sample appointments

        } catch (Exception e) {
            System.out.println("Sample data error: " + e.getMessage());
        }
    }
}

