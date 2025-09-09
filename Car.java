public class Car {
    //property class
    int numDoors;
    boolean isElectric;
    
    //Constructor
    public Car() {
     numDoors = 4;
     isElectric = false;
    }

    public Car(int numDoors,boolean isElectric) {}

    public void print () {
        System.out.println("Num Doors" + numDoors);
        System.out.println("Is Electric" + isElectric);
}
}