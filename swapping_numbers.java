public class swapping_numbers {
    public static void main(String[] args){
        int a=99;
        int b=100;
       
        System.out.println("Before swapping: a="+a+" b="+b);
        a=a^b; //exclusive OR bitwise operation 
        b=a^b;  //without uising temparory variables 
        a=a^b;
        System.out.println("After swapping: a="+a+" b="+b);

                        

        
    }
    
}
