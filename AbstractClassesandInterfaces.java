package Week2;
//==========================================
//1. THE INTERFACE
//==========================================
interface Shape {
 double calculateArea();
 double calculatePerimeter();
}

//==========================================
//2. THE ABSTRACT CLASS
//==========================================
abstract class Polygon implements Shape {
 private final int numberOfSides;

 // Constructor to initialize the number of sides
 public Polygon(int numberOfSides) {
     this.numberOfSides = numberOfSides;
 }

 public int getNumberOfSides() {
     return this.numberOfSides;
 }
}

//==========================================
//3. CONCRETE CLASSES
//==========================================

//Circle implements Shape directly (since it's not a polygon)
class Circle implements Shape {
 private final double radius;

 public Circle(double radius) {
     this.radius = radius;
 }

 @Override
 public double calculateArea() {
     return Math.PI * radius * radius;
 }

 @Override
 public double calculatePerimeter() {
     return 2 * Math.PI * radius;
 }
}

//Square extends Polygon (which inherently implements Shape)
class Square extends Polygon {
 private final double side;

 public Square(double side) {
     super(4); // A square always has 4 sides
     this.side = side;
 }

 @Override
 public double calculateArea() {
     return side * side;
 }

 @Override
 public double calculatePerimeter() {
     return 4 * side;
 }
}

//==========================================
//4. EXECUTION / TESTING
//==========================================
public class AbstractClassesandInterfaces {
 public static void main(String[] args) {
     // Test Circle
     Circle circle = new Circle(5.0);
     System.out.println("--- Circle Properties ---");
     System.out.printf("Area: %.2f%n", circle.calculateArea());
     System.out.printf("Perimeter: %.2f%n", circle.calculatePerimeter());
     System.out.println();

     // Test Square
     Square square = new Square(4.0);
     System.out.println("--- Square Properties ---");
     System.out.println("Number of Sides: " + square.getNumberOfSides());
     System.out.printf("Area: %.2f%n", square.calculateArea());
     System.out.printf("Perimeter: %.2f%n", square.calculatePerimeter());
 }
}