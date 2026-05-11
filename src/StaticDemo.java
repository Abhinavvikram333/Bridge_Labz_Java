class StaticDemo {

    static int number;

    static {
        number = 100;
        System.out.println("Static block executed");
    }

    static void display() {
        System.out.println("Static method executed");
        System.out.println("Number = " + number);
    }

    public static void main(String[] args) {

        display();
    }
}