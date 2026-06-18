package PatientAppoinment;

 public class Patient extends Person {

     protected String bloodGroup;

    public Patient(String id , int age, String name , String phoneNum, String bloodGroup) {
        super(id, name, age, phoneNum);
        this.bloodGroup = bloodGroup;
    }

    public String getBloodGroup(){
        return bloodGroup;
    }

    @Override
     public String getRole(){
        return "Patient" ;
    }

    @Override
     public String toString(){
        return  ("Patient ID: "+id+ " | Name: "+name+" | Blood Group :  " +bloodGroup+ " |  Role:   "  + getRole());
    }
}
