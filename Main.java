public class Main {
    public static void main(String[] args) {
        CarWithLombok car1 = new CarWithLombok("RS7", "Audi", 2021, 120000, "Grey", 4);
        CarWithLombok car2 = new CarWithLombok("Q8", "Audi", 2024, 95000, "Black", 2);

        System.out.println(car1);
        System.out.println(car2);

        System.out.println("Are these objects equal? " + car1.equals(car2));

        System.out.println("The HashCode of this object is: " + car1.hashCode());
        System.out.println("The HashCode of this object is: " + car2.hashCode());
    }
}