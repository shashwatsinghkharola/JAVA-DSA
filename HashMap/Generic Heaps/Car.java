class Car implements Comparable<Car> {
    int speed;
    String color;
    int price;

    Car(int price, int speed, String color) {
        this.price = price;
        this.color = color;
        this.speed = speed;
    }

    @Override
    public String toString() {
        return this.speed + " " + this.color + " " + this.price;
    }

    @Override
    public int compareTo(Car o) {
        // return o.speed - this.speed ; 
        return o.price - this.price;
    }

}