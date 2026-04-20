import java.util.Comparator;

public class Client {
    public static void main(String[] args) {

        Car arr[] = new Car[5];

        arr[0] = new Car(200, 10, "White");
        arr[1] = new Car(1000, 20, "Black");
        arr[2] = new Car(345, 6, "Yellow");
        arr[3] = new Car(34, 89, "Grey");
        arr[4] = new Car(8907, 6, "Red");

        // Sort(arr, new CarComparatorPrice());
        Sort(arr, new CarComparatorSpeed());

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i].toString());
        }

    }

    public static <T> void Sort(T[] arr, Comparator<T> comp) {
        for (int turn = 1; turn < arr.length; turn++) {
            for (int i = 0; i < arr.length - turn; i++) {
                if (comp.compare(arr[i], arr[i + 1]) > 0) {
                    T temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }
            }
        }
    }
}
