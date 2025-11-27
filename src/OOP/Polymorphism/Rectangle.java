package OOP.Polymorphism;

/**
 * RECTANGLE (Dikdörtgen) Sınıfı
 * Shape sınıfından türer ve metodları override eder
 */
public class Rectangle extends Shape {
    
    private double width;
    private double height;
    
    public Rectangle(double width, double height, String color) {
        super("Dikdörtgen", color);
        this.width = width;
        this.height = height;
    }
    
    /**
     * OVERRIDE: Alan hesaplama
     * Formül: genişlik * yükseklik
     */
    @Override
    public double calculateArea() {
        return width * height;
    }
    
    /**
     * OVERRIDE: Çevre hesaplama
     * Formül: 2 * (genişlik + yükseklik)
     */
    @Override
    public double calculatePerimeter() {
        return 2 * (width + height);
    }
    
    /**
     * OVERRIDE: Çizim
     */
    @Override
    public void draw() {
        System.out.println("▭ " + color + " renkli dikdörtgen çiziliyor (" + width + " x " + height + ")");
    }
    
    /**
     * OVERRIDE: Bilgi gösterme
     */
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Genişlik   : " + width);
        System.out.println("Yükseklik  : " + height);
    }
    
    public double getWidth() {
        return width;
    }
    
    public void setWidth(double width) {
        this.width = width;
    }
    
    public double getHeight() {
        return height;
    }
    
    public void setHeight(double height) {
        this.height = height;
    }
}
