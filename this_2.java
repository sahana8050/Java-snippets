public class this_2 {
    String brand;
    int price;
     this_2(String brand, int price){
        this.brand=brand;
        this.price=price;
 
     }
     void display(){
        System.out.println("Brand:"+brand);
        System.out.println("price:"+price);
     }
     public static void main(String[] args){
        this_2 c= new this_2("Toyota", 7676776);
        c.display();
        
      
     }
    
}
