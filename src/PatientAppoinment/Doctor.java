package PatientAppoinment;

import javax.print.Doc;

public class Doctor extends Person {

    protected String specialization;
    protected String availabeTime;

    public Doctor(int id, int age, String name, int phoneNum, String specialization, String availabeTime){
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
        return super.toString() + String.format(" | Specialization:   |  Availabe Time: ", specialization, availabeTime);
    }
}
