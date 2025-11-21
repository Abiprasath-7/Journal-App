package Console_Project;

public class Person{
    String name;
    String email;
    String password;
    
    Person(String name,String email,String password){
        this.name = name;
        this.email = email;
        this.password = password;
    }

    String displayPersonDetails(){
        return "Name: " + name + "\nEmail: "+ email ;
    }
    
}
