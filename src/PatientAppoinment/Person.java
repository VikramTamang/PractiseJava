package PatientAppoinment;

public abstract class Person {
    protected int id;
    protected String name;
    protected int age;
    protected int phoneNum;

    public Person(int id, String name, int age, int phoneNum){
        this.id = id;
        this.name = name;
        this.age = age;
        this.phoneNum = phoneNum;
    }

    public String getName(){
        return name;
    }

    public int getId(){
        return id;
    }
    public int getAge(){
        return age;
    }
    public  int getPhoneNum(){
        return phoneNum;
    }

    public abstract String getRole();

    @Override
    public String toString(){
        return String.format("ID: | Name: | Age : | Phone Number : ", id, name , age, phoneNum);
    }
}
