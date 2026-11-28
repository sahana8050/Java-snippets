public class recursion_in_method_1 {
    static void main(int n){
        if(n>10){
            return;
    }
    System.out.println(n);
    main(n+1);
}
public static void main(String[] args){
  main(1);

}
    
}
