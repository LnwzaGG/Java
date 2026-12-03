public class ExampleTest {
    int age;
    public ExampleTest() {
        IO.println("Create object from Class Information");
        IO.println("Id : 69-060216-12419");
        IO.println("Name : Suphakron Phisalyuthanaphong");
        IO.println("Department : Information Technology");
        IO.println("Class : 1RC");
        IO.print("Age = "); age = 15;
    }

    public static void main(String[] args) {
        int age = 20;
        ExampleTest info = new ExampleTest();
        IO.println(info.age);
        IO.println(age);
    }
}