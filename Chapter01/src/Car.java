public class Car {
    static String color = "Black";
    int seat;
    public static void main(String[] args)
    {
        int price = 2;
        Car toyota = new Car();
        toyota.color = "Red";
        IO.println("My new car is in " + toyota.color);
        IO.println("Price is " + price + "millions baths");
    }
}
