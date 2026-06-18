package PatientAppoinment;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static AppointmentManager mag = new AppointmentManager();

    public static void main(String[] args) {
        System.out.println("\n ===Patient Appointment System");

        boolean running = true;

        while (running) {
            printMainMenu();
            System.out.println("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1 -> patientMenu();
                case 2 -> doctorMenu();
                case 3 -> appointMenu();
                case 0 -> {
                    System.out.println("Exiting system. Goodbye.");
                    running = false;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
        sc.close();
    }

    static void printMainMenu() {
        System.out.println("==Main Menu==");
        System.out.println(" 1. Patient Management. ");
        System.out.println("2. Doctor Management. ");
        System.out.println("3. Appointment Management. ");
        System.out.println("0. Exit. ");
    }

    //Patient Menu
    static void patientMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("==Patient Menu==");
            System.out.println("1. Register New Patient.");
            System.out.println("2. View All Patient. ");
            System.out.println("3. Search Patient by ID. ");
            System.out.println("0. Exit. ");

            System.out.println("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> registerPatient();
                case 2 -> mag.viewAllPatients();
                case 3 -> searchPatient();
                case 0 -> back = true;
                default -> System.out.println("Invalid option. ");
            }
        }
    }

    //Doctor Menu
    static void doctorMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("==Doctor Menu==");
            System.out.println("1. Add new Doctor. ");
            System.out.println("2. View all Doctor. ");
            System.out.println("3. View Doctor Schedule. ");
            System.out.println("0. Exit. ");

            System.out.println("Enter Choice ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addDoctor();
                case 2 -> mag.viewAllDoctor();
                case 3 -> viewDoctorSchedule();
                case 4 -> cancelAppointment();
                case 5 -> markCompleted();
                case 0 -> back = true;
                default -> System.out.println("Invalid Option. ");
            }
        }
    }

    //Appointment
    static void appointMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("==Appointment Menu==");
            System.out.println("1. Book new Appointment. ");
            System.out.println("2. View all Appointment ");
            System.out.println("3. Cancel Appointment. ");
            System.out.println("4. View Appointment by patient ");
            System.out.println("5. Mark Appointment as completed. ");
            System.out.println("0. Back to Main Menu. ");

            System.out.println("Enter Choice ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> bookAppointment();
                case 2 -> mag.viewAllAppointments();
                case 3 -> cancelAppointment();
                case 4 -> viewPatientAppointment();
                case 5 -> markCompleted();
                case 0 -> back = true;
                default -> System.out.println("Invalid Input. ");
            }
        }
    }

    //Patient Operation
    static void registerPatient() {
        System.out.println("\n==Register Patient.== \n");

        System.out.println("Patient Id : ");
        String id = sc.nextLine().toUpperCase();

        System.out.println("Name: ");
        String name = sc.nextLine();

        System.out.println("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Phone Number : ");
        String phoneNum = sc.nextLine();

        System.out.println("Blood group: ");
        String bloodGroup = sc.nextLine().toUpperCase();

        try {
            mag.addPatient(id, age, name, phoneNum, bloodGroup);
            System.out.println("\n Patient Registered Successfully. ");
        } catch (Invalidappointmentexception e) {
            System.out.println("Error " + e.getMessage());
        }
    }

    static void searchPatient() {
        System.out.println("Enter Patient ID: ");
        String id = sc.nextLine().toUpperCase();
        try {
            Patient p = mag.getPatients(id);
            System.out.println(" Found the patient  " + p);
        } catch (PatientnotFoundException e) {
            System.out.println(" Error: " + e.getMessage());
        }
    }

    //Doctor Operation
    static void addDoctor() {
        System.out.println("==Add doctor==");
        System.out.println("Enter Doctor Id : ");
        String id = sc.nextLine().toUpperCase();


        System.out.println("Enter Name:  ");
        String name = sc.nextLine();

        System.out.println("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Phone Number: ");
        String phoneNum = sc.nextLine();

        System.out.println("Specialization : ");
        String specialization = sc.nextLine();

        System.out.println("Availability : ");
        String availabeTime = sc.nextLine();

        try {
            mag.addDoctor(id, age, name, phoneNum, specialization, availabeTime);
            System.out.println("The Doctor has been found. ");
        } catch (DoctornotFoundException e) {
            System.out.println("Error. " + e.getMessage());
        }
    }

    static void viewDoctorSchedule(){
        System.out.println("Enter Doctor ID: ");
        String id = sc.next().toUpperCase();
        try{
            mag.viewAppointmentsByDoctor(id);
            System.out.println("The Doctor has been found. " );

        }catch (DoctornotFoundException e){
            System.out.println("Error: " +e.getMessage());
        }
    }

    //Appointment Operation
    static void bookAppointment(){
        System.out.println("==Booking Appointment==");

        System.out.println("Enter Patient Id: ");
        String patientId = sc.nextLine().toUpperCase();

        System.out.println("Enter Doctor Id: ");
        String doctorId = sc.nextLine().toUpperCase();

        System.out.println("Enter Date: ");
        String date = sc.nextLine();

        System.out.println("Enter TimeSlot : ");
        String timeSlot = sc.nextLine();

        String status = "Scheduled";

        try {
            mag.bookAppointment(patientId, doctorId, date, timeSlot, status );
        }catch (DoctornotFoundException e){
            System.out.println("Not Found. " +e.getMessage());
        }catch (PatientnotFoundException e){
            System.out.println("Not Found. " +e.getMessage());
        }catch (Invalidappointmentexception e){
            System.out.println("Error. " +e.getMessage());
        }
    }

    //View PApp
    static void viewPatientAppointment(){
        System.out.println("Enter Patient ID:  ");
        String id = sc.nextLine().toUpperCase();

        try{
            mag.viewAppointmentsByPatient(id);
        }catch (PatientnotFoundException e){
            System.out.println("Not found. " +e.getMessage());
        }
    }

    //Cancel
    static void cancelAppointment(){
        mag.viewAllAppointments();
        System.out.println("Enter Appointment ID to cancel: ");
        String id = sc.nextLine().toUpperCase();

        try{
            mag.cancelAppointment(id);
        }catch (Invalidappointmentexception e){
            System.out.println("\n " +e.getMessage());
        }
    }

    //MarkComplete
    static void markCompleted(){
            mag.viewAllAppointments();
        System.out.println("Enter Appointment ID for completation. ");
        String id = sc.nextLine().toUpperCase();

        try{
            mag.markCompleted(id);
        }catch (Invalidappointmentexception e){
            System.out.println("Error." +e.getMessage());
        }
    }
}
