//Topics to be remembered ::
//  constructor , distructor
//  polymorphism
//  inheritance
//  import
//  access modifier = public/default/protected/private
//  encapsulation = use of access modifier
//  abstraction  = make a data concept but cannot be created again
//  interfaces 

interface Animal{
    void walk();
}

class Horse implements Animal{
    public void walk(){
        System.out.println("walks on $ legs");
    }
}


public class OOPS {                                             
    public static void main(String args[]){
        Horse h1 = new Horse();
        h1.walk();
        
    }
}