public class Person {
     protected String name;
     protected int id;
     protected int age;

    public Person(String name, int id, int age){
        this.name=name;
        this.id=id;
        this.age=age;
    }

    public void displayInfo(){
        System.out.print("Name: "+name+"\nID: "+id+"\nAge: "+age);
    }
}
