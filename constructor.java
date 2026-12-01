public class constructor{ 

    String name;
    int age;
    constructor()  // constructor name  should be same as class name 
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