package PatientAppoinment;

public class DoctornotFoundException extends Exception{
    public DoctornotFoundException(String message){
        super(message);
    }
}
