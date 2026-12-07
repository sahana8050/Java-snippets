class this_3 {

    void show() {
        System.out.println("Hello Student");
    }

    void display() {
        this.show();
    }

    public static void main(String[] args) {
        this_3 s = new this_3();
        s.display();
    }
}
