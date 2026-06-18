package PatientAppoinment;

import javax.print.Doc;

public class Doctor extends Person {

    protected String specialization;
    protected String availabeTime;

    public Doctor(String id, int age, String name, String phoneNum, String specialization, String availabeTime){
        super(id,name, age, phoneNum);
        this.specialization = specialization;
        this.availabeTime = availabeTime;
    }

    public String getSpecialization(){
        return specialization;
    }

    public String getAvailabeTime(){
        return availabeTime;
    }

    @Override
    public String getRole(){
        return "Doctor";
    }

    @Override
    public String toString(){
        return ("Dr.Name: "+name+ " | Specialization: " +specialization+ "   |  Availabe Time: " +availabeTime);
    }
}
