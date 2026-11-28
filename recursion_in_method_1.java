public class recursion_in_method_1 {
    static void main(int n){
        if(n>5){
            return;
    }
    System.out.println(n);
    main(n+1);
}
public static void main(String[] args){
  main(1);

}
    
}
