package PatientAppoinment;

public abstract class Person {
    protected String id;
    protected String name;
    protected int age;
    protected String phoneNum;

    public Person(String id, String name, int  age, String phoneNum){
        this.id = id;
        this.name = name;
        this.age = age;
        this.phoneNum = phoneNum;
    }

    public String getName(){
        return name;
    }

    public String getId(){
        return id;
    }
    public int getAge(){
        return age;
    }
    public  String getPhoneNum(){
        return phoneNum;
    }

    public abstract String getRole();

    @Override
    public String toString(){
        return ("ID:  |"+ id+" Name:   |" +name+ " Age:   |"+age+ " Phone Number :   " + phoneNum);
    }
}
