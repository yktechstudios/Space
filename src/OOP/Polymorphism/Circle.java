package OOP.Polymorphism;

/**
 * CIRCLE (Daire) Sınıfı
 * Shape sınıfından türer ve metodları override eder
 */
public class Circle extends Shape {
    
    private double radius;
    
    public Circle(double radius, String color) {
        super("Daire", color);
        this.radius = radius;
    }
    
    /**
     * OVERRIDE: Alan hesaplama
     * Formül: π * r²
     */
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
    
    /**
     * OVERRIDE: Çevre hesaplama
     * Formül: 2 * π * r
     */
    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }
    
    /**
     * OVERRIDE: Çizim
     */
    @Override
    public void draw() {
        System.out.println("⭕ " + color + " renkli daire çiziliyor (Yarıçap: " + radius + ")");
    }
    
    /**
     * OVERRIDE: Bilgi gösterme (ekstra bilgi ekle)
     */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Yarıçap    : " + radius);
        System.out.println("Çap        : " + (radius * 2));
    }
    
    public double getRadius() {
        return radius;
    }
    
    public void setRadius(double radius) {
        this.radius = radius;
    }
}
