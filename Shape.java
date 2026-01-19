package week11;


/**
 * Write a description of class shape here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public abstract class Shape implements Drawable {
    public abstract double calculateArea();
    public abstract double calculatePerimeter();
    public  void displayInfo(){
        System.out.println("Area: " + calculateArea());
        System.out.println("Perimeter: " + calculatePerimeter());

    };
    @Override
    public void draw() {
        System.out.println("Drawing a shape");
    }

}
