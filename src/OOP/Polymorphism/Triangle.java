package OOP.Polymorphism;

/**
 * TRIANGLE (Üçgen) Sınıfı
 * Shape sınıfından türer ve metodları override eder
 */
public class Triangle extends Shape {
    
    private double base;     // Taban
    private double height;   // Yükseklik
    private double side1;    // Kenar 1
    private double side2;    // Kenar 2
    private double side3;    // Kenar 3
    
    public Triangle(double base, double height, double side1, double side2, double side3, String color) {
        super("Üçgen", color);
        this.base = base;
        this.height = height;
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }
    
    /**
     * OVERRIDE: Alan hesaplama
     * Formül: (taban * yükseklik) / 2
     */
    @Override
    public double calculateArea() {
        return (base * height) / 2.0;
    }
    
    /**
     * OVERRIDE: Çevre hesaplama
     * Formül: kenar1 + kenar2 + kenar3
     */
    @Override
    public double calculatePerimeter() {
        return side1 + side2 + side3;
    }
    
    /**
     * OVERRIDE: Çizim
     */
    @Override
    public void draw() {
        System.out.println("△ " + color + " renkli üçgen çiziliyor");
    }
    
    /**
     * OVERRIDE: Bilgi gösterme
     */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Taban      : " + base);
        System.out.println("Yükseklik  : " + height);
        System.out.println("Kenarlar   : " + side1 + ", " + side2 + ", " + side3);
    }
    
    // Getters and Setters
    
    public double getBase() {
        return base;
    }
    
    public void setBase(double base) {
        this.base = base;
    }
    
    public double getHeight() {
        return height;
    }
    
    public void setHeight(double height) {
        this.height = height;
    }
}
