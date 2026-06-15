package PatientAppoinment;

 public class Patient extends Person {

     protected String bloodGroup;

    public Patient(int id , int age, String name , int phoneNum, String bloodGroup) {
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
        return super.toString() + String.format("| Blood Group :   |  Role:   | ", bloodGroup, getRole());
    }
}
