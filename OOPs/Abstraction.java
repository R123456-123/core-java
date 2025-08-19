//abstraction with abstarct class
// abstract class Vehicle {
//     String color;

//     abstract double speed();
//     public abstract String toString();

//     public Vehicle(String color) {
//       System.out.println("Vehicle constractor called");
//       this.color = color;
//     }

//     public String getColor() {
//         return this.color;
//     }
// }

// class BMW extends Vehicle {
//     double distance;
//     double time;

//     public BMW(String color, double distance, double time){
//         super(color);
//         System.out.println("BMW constractor called");
//         this.distance = distance;
//         this.time = time; 
//     }

//     @Override double speed() {
//         return distance / time;
//     }

//     @Override public String toString() {
//         return "BMW has a color " + super.getColor() + " and speed of " + speed();
//     }
// }

// class Alto extends Vehicle {
//     double distance;
//     double time;

//     public Alto(String color, double distance, double time) {
//         super(color);
//         System.out.println("Alto constractor called");
//         this.distance= distance;
//         this.time = time;
//     }

//     @Override double speed() {
//         return distance / time;
//     }

//     @Override public String toString() {
//         return "Alto has a color " + super.getColor() + " and speed of " + speed();
//     }
// }

// public class Abstraction {
//     public static void main(String[] args) {
//         BMW car1 = new BMW("Red",50,10 );
//         Alto car2 = new Alto("Red", 10, 10);

//         System.out.println(car1.toString());
//         System.out.println(car2.toString());
//     }
// }

// abstract class First {

//    //abstract mehod
//    abstract void off();

//    //concrete method
//    void on() {
//     System.out.println("On");
//    }
// } 

// class Second extends First {
//     @Override
//     void off() {
//         System.out.println("Off");
//     }
// }

// class Abstraction {
//     public static void main(String[] args) {
//         Second obj = new Second();
//         obj.off();
//         obj.on();
//     }
// }

// abstract class Shape {
//     String color;

//     abstract double area();

//     public abstract String toString();

//     public Shape(String color) {
//         System.out.println("Shape constractor called");
//         this.color = color;
//     }

//     public String getColor() {
//         return color;
//     }
// }

// class Circle extends Shape {
//     double radius;

//     public Circle(String color, double radius) {
//       super(color);
//       System.out.println("Circle constractor called");
//       this.radius = radius;
//     }

//     @Override double area() {
//         return Math.PI * Math.pow(radius, 2);
//     }

//     @Override public String toString() {
//         return "Circle color is " + super.getColor() + "and Area is : " + area();
//     }
// }
// class Rectangle extends Shape {
//     double length;
//     double width;

//     public Rectangle(String color, double length, double width) {
//         super(color);
//         System.out.println("Rectangle constructor called");
//         this.length = length;
//         this.width = width;
//     }

//     @Override double area() {
//         return length * width;
//     }

//     @Override public String toString() {
//         return "Rectangle color is " + super.getColor() + "and area is : " + area();
//     }
// }
// public class Test {
//     public static void main(String[] args) {
//         Shape s1 = new Circle("Red", 2.2);
//         Shape s2 = new Rectangle("Yellow", 2, 4);

//         System.out.println(s1.toString());
//         System.out.println(s2.toString());
//     }
// }


//abstraction with Interface

// interface Shape {
//    double calculateArea(); 
// }

// class Circle implements Shape {
//     private double r;

//     public Circle(double r) {
//         this.r = r;
//     }

//     public double calculateArea() {
//         return Math.PI * r * r;
//     }
// }

// class Rectangle implements Shape {
//     private double length;
//     private double width;

//     public Rectangle(double length, double width) {
//         this.length = length;
//         this.width = width;
//     }

//     public double calculateArea() {
//         return length * width;
//     }
// }

// public class Abstraction {
//     public static void main(String[] args) {
//         Circle c = new Circle(5.0);
//         Rectangle r = new Rectangle(6, 4);

//         System.out.println(c.calculateArea());
//         System.out.println(r.calculateArea());
//     }
// }

interface Animals {
    double calculatePopulation();
}

class Tiger implements Animals {
    private double density;

    public Tiger(double density) {
        this.density = density;
    }

    public double calculatePopulation() {
        return density * 100;
    }
}

class Lion implements Animals {
    private double density;
    private double death;

    public Lion(double density, double death) {
        this.density = density;
        this.death = death;
    }

    public double calculatePopulation() {
        return (density - death) * 100;
    }
}

public class Abstraction {
    public static void main(String[] args) {
        Tiger t = new Tiger(30.56);
        Lion l = new Lion(10.5, 5.0);

        System.out.println(t.calculatePopulation());
        System.out.println(l.calculatePopulation());
    }
}