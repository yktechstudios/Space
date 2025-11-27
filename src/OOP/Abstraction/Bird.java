package OOP.Abstraction;

/**
 * BIRD Sınıfı - Üçüncü bir örnek
 * 
 * Aynı abstract sınıftan (Animal) türeyen farklı bir alt sınıf
 */
public class Bird extends Animal {
    
    private boolean canFly;
    
    public Bird(String name, int age, boolean canFly) {
        super(name, age);
        this.canFly = canFly;
        System.out.println("Bird constructor çağrıldı");
    }
    
    @Override
    public void animalSound() {
        System.out.println(name + " (Kuş) ötüyor: Cik cik! 🐦");
    }
    
    @Override
    public void eat() {
        System.out.println(name + " tohum yiyor 🌾");
    }
    
    // Kuşa özel metod
    public void fly() {
        if (canFly) {
            System.out.println(name + " uçuyor! ✈️");
        } else {
            System.out.println(name + " uçamıyor (örn: Penguen, Deve Kuşu)");
        }
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Tür: Kuş");
        System.out.println("Uçabiliyor mu? " + (canFly ? "Evet" : "Hayır"));
    }
}
