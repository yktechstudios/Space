package OOP.Abstraction;

/**
 * DOG Sınıfı - Animal sınıfını extend eder
 * 
 * KURALLAR:
 * - Animal'daki tüm abstract metodları implement etmek ZORUNLU
 * - Concrete metodları olduğu gibi kullanabilir
 * - İstenirse concrete metodları override edebilir
 * - Kendi özel metodlarını ve değişkenlerini ekleyebilir
 */
public class Dog extends Animal {
    
    // Köpeğe özel özellik
    private String breed; // Irk
    
    // Constructor
    public Dog(String name, int age, String breed) {
        // Üst sınıfın constructor'ını çağırır
        super(name, age);
        this.breed = breed;
        System.out.println("Dog constructor çağrıldı: " + breed);
    }
    
    // ZORUNLU: Abstract metod implementasyonu
    @Override
    public void animalSound() {
        System.out.println(name + " (Köpek) ses çıkarıyor: Hav Hav! 🐕");
    }
    
    // ZORUNLU: Abstract metod implementasyonu
    @Override
    public void eat() {
        System.out.println(name + " köpek maması yiyor 🦴");
    }
    
    // İSTEĞE BAĞLI: Concrete metodu override etme
    @Override
    public void displayInfo() {
        // Üst sınıfın metodunu çağır
        super.displayInfo();
        // Ek bilgi ekle
        System.out.println("Irk: " + breed);
        System.out.println("Tür: Köpek");
    }
    
    // Köpeğe özel yeni metod
    public void fetch() {
        System.out.println(name + " topu getiriyor! 🎾");
    }
    
    public String getBreed() {
        return breed;
    }
}
