package OOP.Abstraction;

/**
 * ABSTRACTION DEMO - Soyutlamanın Gücünü Gösteren Örnekler
 * 
 * ÖNEMLİ NOKTALAR:
 * 1. Animal sınıfından direkt nesne oluşturulamaz (abstract olduğu için)
 * 2. Animal referansı ile alt sınıf nesnelerini tutabiliriz
 * 3. Her alt sınıf, abstract metodları kendi ihtiyacına göre implement eder
 * 4. Polymorphism ile birlikte çok güçlü bir yapı oluşur
 */
public class AbstractionDemo {
    
    public static void main(String[] args) {
        
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║   ABSTRACTION (SOYUTLAMA) KAVRAMI - DEMO    ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");
        
        // ❌ HATA: Abstract sınıftan nesne oluşturulamaz!
        // Animal animal = new Animal("Test", 5); // DERLEME HATASI!
        
        System.out.println("═══ 1. KÖPEK NESNESİ OLUŞTURMA ═══\n");
        Dog dog = new Dog("Karabaş", 3, "Golden Retriever");
        System.out.println();
        
        System.out.println("═══ 2. ASLAN NESNESİ OLUŞTURMA ═══\n");
        Lion lion = new Lion("Simba", 5, true);
        System.out.println();
        
        System.out.println("═══ 3. KUŞ NESNESİ OLUŞTURMA ═══\n");
        Bird bird = new Bird("Tweety", 2, true);
        System.out.println();
        
        // ══════════════════════════════════════════════
        // ABSTRACT METODLARIN ÇAĞRILMASI
        // ══════════════════════════════════════════════
        
        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("║        ABSTRACT METODLARIN KULLANIMI         ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");
        
        System.out.println("--- Köpek Davranışları ---");
        dog.displayInfo();
        dog.animalSound();  // Dog sınıfında implement edildi
        dog.eat();          // Dog sınıfında implement edildi
        dog.sleep();        // Animal'dan gelen concrete metod
        dog.fetch();        // Dog'a özel metod
        
        System.out.println("\n--- Aslan Davranışları ---");
        lion.displayInfo();
        lion.animalSound(); // Lion sınıfında implement edildi
        lion.eat();         // Lion sınıfında implement edildi
        lion.sleep();       // Animal'dan gelen concrete metod
        lion.hunt();        // Lion'a özel metod
        
        System.out.println("\n--- Kuş Davranışları ---");
        bird.displayInfo();
        bird.animalSound(); // Bird sınıfında implement edildi
        bird.eat();         // Bird sınıfında implement edildi
        bird.sleep();       // Animal'dan gelen concrete metod
        bird.fly();         // Bird'e özel metod
        
        // ══════════════════════════════════════════════
        // POLYMORPHİSM ile ABSTRACTION
        // ══════════════════════════════════════════════
        
        System.out.println("\n\n╔══════════════════════════════════════════════╗");
        System.out.println("║     POLYMORPHİSM ile ABSTRACTION KULLANIMI   ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");
        
        // Üst sınıf referansı ile alt sınıf nesnelerini tutma
        Animal animal1 = new Dog("Max", 4, "Husky");
        Animal animal2 = new Lion("Mufasa", 7, true);
        Animal animal3 = new Bird("Papağan", 10, true);
        
        System.out.println("\n--- Dizi Kullanarak Tüm Hayvanları Yönetme ---");
        Animal[] animals = {animal1, animal2, animal3};
        
        for (int i = 0; i < animals.length; i++) {
            System.out.println("\n" + (i+1) + ". Hayvan:");
            animals[i].displayInfo();
            animals[i].animalSound(); // Her hayvan kendi sesini çıkarır!
            animals[i].eat();
            System.out.println("---");
        }
        
        // ══════════════════════════════════════════════
        // ABSTRACTION'IN FAYDASI
        // ══════════════════════════════════════════════
        
        System.out.println("\n\n╔══════════════════════════════════════════════╗");
        System.out.println("║          ABSTRACTION'IN FAYDALARI            ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("✓ Kodun yeniden kullanılabilirliğini artırır");
        System.out.println("✓ Detayları gizler, sadece önemli bilgileri gösterir");
        System.out.println("✓ Alt sınıflar için bir şablon (template) sağlar");
        System.out.println("✓ Kodun bakımını ve genişletilmesini kolaylaştırır");
        System.out.println("✓ Ortak davranışları tek bir yerde toplar");
        System.out.println("✓ Farklı implementasyonları tek bir arayüz altında birleştirir");
        
        // ══════════════════════════════════════════════
        // METOD KULLANIMI ÖRNEĞİ
        // ══════════════════════════════════════════════
        
        System.out.println("\n\n╔══════════════════════════════════════════════╗");
        System.out.println("║        ABSTRACTION ile METOD YAZIMI          ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");
        
        makeAnimalSleep(dog);
        makeAnimalSleep(lion);
        makeAnimalSleep(bird);
        
        System.out.println("\n--- Tüm Hayvanları Besleme ---");
        feedAllAnimals(animals);
    }
    
    /**
     * Abstraction sayesinde, hangi hayvan gelirse gelsin bu metod çalışır!
     * Detayları bilmemize gerek yok.
     */
    public static void makeAnimalSleep(Animal animal) {
        System.out.println(animal.getName() + "'i uyutuyoruz...");
        animal.sleep();
    }
    
    /**
     * Tüm hayvanları besleme - Polymorphism + Abstraction
     */
    public static void feedAllAnimals(Animal[] animals) {
        for (Animal animal : animals) {
            System.out.print(animal.getName() + " -> ");
            animal.eat();
        }
    }
}
