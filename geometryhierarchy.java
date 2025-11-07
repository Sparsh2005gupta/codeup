// OOP: Inheritance, Overriding, Encapsulation, Overloading
class Shape {
    private String name;
    Shape(String n) { name = n; }
    String getName() { return name; }
    double area() { return 0; } // to override
    void show() { System.out.println("This is a shape"); }
    void show(String info) { System.out.println(info); } // overloading
}

class Circle extends Shape {
    double r;
    Circle(double r) { super("Circle"); this.r = r; }
    double area() { return 3.14 * r * r; } // overriding
}

class Rectangle extends Shape {
    double l, w;
    Rectangle(double l, double w) { super("Rectangle"); this.l = l; this.w = w; }
    double area() { return l * w; }
}

public class geometryhierarchy {
    public static void main(String[] args) {
        Circle c = new Circle(5);
        Rectangle r = new Rectangle(4, 6);
        c.show(); r.show("Rectangle Info");
        System.out.println(c.getName() + " Area: " + c.area());
        System.out.println(r.getName() + " Area: " + r.area());
    }
}
