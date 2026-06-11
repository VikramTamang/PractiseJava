abstract class Course{
    protected String code;
    protected String name;

    Course(String code, String name){
        this.code = code;
        this.name = name;
    }

    abstract void Info();
}

class corSem1 extends Course{
    corSem1(String name, String code){
        super(name, code);
    }

    @Override
    public void Info(){
        System.out.println("The course is for sem 1 student ");
        System.out.println("The course name is : " + name + " | The Course code is  : " + code);
    }
}

class corSem2 extends Course{
    corSem2(String name, String code){
        super(name,code );
    }

    @Override
    public void Info(){
        System.out.println("The Course is for sem 2 student ");
        System.out.println("The course name is : " + name + " | The Course code is  : " + code);
    }
}

public class Enrollment {
    public static void main() {
        corSem1 cod = new corSem1("Artificaila Intilegiance", "6CS004");
        corSem2 con = new corSem2("Big Data", "6CS4004");

        cod.Info();
        con.Info();
    }
}

