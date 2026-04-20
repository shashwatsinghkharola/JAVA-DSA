
public class Client {
    public static void main(String[] args) {
        Heaps<Car> gp = new Heaps<>();
        gp.add(new Car(200, 10, "White"));
        gp.add(new Car(1000, 20, "Black"));
        gp.add(new Car(345, 3, "Yellow"));
        gp.add(new Car(34, 89, "Grey"));
        // gp.add(new Cars(8907, 6, "Red"));
        gp.display();
    }
}