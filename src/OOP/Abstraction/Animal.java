package OOP.Abstraction;

/**
 * SOYUTLAMA (ABSTRACTION) - Temel Kavramlar:
 * 
 * 1. Abstract Class (Soyut Sınıf):
 *    - 'abstract' anahtar kelimesiyle tanımlanır
 *    - Tek başına nesne oluşturulamaz (new Animal() YAPILAMAZ!)
 *    - Hem soyut (abstract) hem de somut (concrete) metodlar içerebilir
 *    - Alt sınıflar tarafından miras alınır (extends)
 * 
 * 2. Abstract Method (Soyut Metod):
 *    - Sadece imza (signature) vardır, gövde (body) yoktur
 *    - Alt sınıf bu metodu MUTLAKA implement etmek zorundadır
 *    - Ne yapılacağını söyler ama nasıl yapılacağını söylemez
 * 
 * 3. Concrete Method (Somut Metod):
 *    - Gövdesi vardır, direkt kullanılabilir
 *    - Alt sınıflar override edebilir ama zorunlu değildir
 * 
 * AMAÇ: Detayları gizlemek ve sadece önemli bilgileri göstermek
 */
public abstract class Animal {
    
    // Ortak özellikler (tüm hayvanlar için)
    protected String name;
    protected int age;
    
    // Constructor: Abstract sınıflarda constructor olabilir!
    // Alt sınıflar super() ile çağırabilir
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Animal constructor çağrıldı: " + name);
    }
    
    // SOYUT METOD 1: Her hayvan ses çıkarır ama sesler farklıdır
    // Bu metodu implement etmek alt sınıfın sorumluluğundadır
    public abstract void animalSound();
    
    // SOYUT METOD 2: Her hayvan farklı yemek yer
    public abstract void eat();
    
    // SOMUT METOD 1: Tüm hayvanlar benzer şekilde uyur
    // Bu metod hazır gövdesiyle kullanılabilir
    public void sleep() {
        System.out.println(name + " uyuyor... Zzz");
    }
    
    // SOMUT METOD 2: Ortak bilgi gösterme
    public void displayInfo() {
        System.out.println("Hayvan Adı: " + name);
        System.out.println("Yaş: " + age);
    }
    
    // Getter metodlar
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
}
