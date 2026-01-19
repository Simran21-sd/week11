package week11;
import java.awt.Shape;


/**
 * Write a description of class main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Main {
    public static void main(String[] args) {
        Shape[] shapes= new Shape[2];
        shapes[0]= new Rectangle(4,8);
        shapes[1]= new Circle(8);
        shapes[0].draw();
        shapes[0].calculateArea();
        shapes[0].calculatePerimeter();
        shapes[0].displayInfo();
        shapes[1].draw();
        shapes[1].calculateArea();
        shapes[1].calculatePerimeter();
        shapes[1].displayInfo();

}}
