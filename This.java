public class This {
      String name;

    This(String name) {
        this.name = name;   //to identify the gloobal variable we use this keyword
    }

    public static void main(String[] args) {

        This s1 = new This("Sahana");

        System.out.println(s1.name);
    }
    
}
