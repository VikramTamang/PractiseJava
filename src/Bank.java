abstract class Account{
    protected String name;
    protected int  id ;

    Account(String name, int id  ){
        this.id = id;
        this.name = name;
    }

    abstract void fullDetail();
}

class accHolder extends Account {
    accHolder(String name, int id ){
        super(name, id );
    }

    @Override
    public void fullDetail(){
        System.out.println("The acoount Holder name is : " + name + " | The account Holder Number: " +id );
    }
}

public class Bank {
    public static void main(String[] args) {
        accHolder ac = new accHolder("Subash", 2);
        ac.fullDetail();
    }
}



