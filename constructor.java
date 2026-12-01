public class constructor{  // class name 

    String name;
    int age;
    constructor()  // constructor name  should be same as class name 
                    //We use a constructor to initialize an object automatically when it is created.
                    // Instead of assigning values manually every time, the constructor does it for us.
    { 
         name= "sahana";
         age =20;

    }
    public static void main(String[] args){
        constructor s1=new constructor();

        System.out.println(s1.name);
         System.out.println(s1.age);
    
    }

}