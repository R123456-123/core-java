class Car {
    private int gear;
    private int speed;


    public Car(int gear, int speed) {
        this.gear = gear;
        this.speed = speed;
    }

    public String toString() {
        return ("The No. of gears " + gear + " speed of " + speed);
    }
}

class Honda4 extends Car{
   public int seats ;

   public Honda4(int gear, int speed, int seatsNo) {
    super(gear, speed);
    this.seats = seatsNo;
   }

   public void setSeats(int newSeats) {
    seats = newSeats;
   }

   @Override
   public String toString() {
    return (super.toString() + " seats is " + seats);
   }
}

public class Inheritance{
    public static void main(String args[])
    {

        Honda4 mb = new Honda4(3, 100, 5);
        System.out.println(mb.toString());
    }
}