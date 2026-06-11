class enrollenment{
    String name;
    int age;
    String code;

    public void detail(){
        System.out.println("The Full detail of student is : ");
    }
}

class name extends enrollenment{
    public void stdName(){
        System.out.println("The studdent name is " + name);
    }
}

class age extends enrollenment{
    public void stdAge(){
        System.out.println("The student age is " + age);
    }
}

class code extends enrollenment{
    public void stdCode(){
        System.out.println("The course code is " + code);
    }
}

public class Student {
    public static void main(String[] args) {

        enrollenment en = new enrollenment();
        en.detail();

        name nm = new name();
        nm.name = "Harry";
        nm.stdName();;

        age ag = new age();
        ag.age = 21;
        ag.stdAge();

        code cd = new code();
        cd.code = "62CS004";
        cd.stdCode();
    }
}
