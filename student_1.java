class student_1{
    String name;
    int age;

    public static void main(String[] args){
        student_1 s1 = new student_1("John", 20);
        System.out.println("Name: " + s1.name);
        System.out.println("Age: " + s1.age);
    }
    
    student_1(String name, int age){
        this.name = name;
        this.age = age;
        
}}