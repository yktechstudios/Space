package OOP.Abstraction;

/**
 * LION Sınıfı - Animal sınıfını extend eder
 * 
 * Her alt sınıf, abstract metodları KENDİ İHTİYACINA GÖRE implement eder.
 * Bu sayede aynı metod (animalSound) farklı şekillerde çalışır.
 */
public class Lion extends Animal {
    
    // Aslana özel özellik
    private boolean isKingOfJungle;
    
    // Constructor
    public Lion(String name, int age, boolean isKingOfJungle) {
        super(name, age);
        this.isKingOfJungle = isKingOfJungle;
        System.out.println("Lion constructor çağrıldı");
    }
    
    // ZORUNLU: Abstract metod implementasyonu
    @Override
    public void animalSound() {
        System.out.println(name + " (Aslan) kükrüyor: ROARRR! 🦁");
    }
    
    // ZORUNLU: Abstract metod implementasyonu
    @Override
    public void eat() {
        System.out.println(name + " et yiyor (etçil hayvan) 🥩");
    }
    
    // Aslana özel metod
    public void hunt() {
        if (isKingOfJungle) {
            System.out.println(name + " ceylan avlıyor (Ormanlarin Kralı!) 👑");
        } else {
            System.out.println(name + " avlanıyor");
        }
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Tür: Aslan");
        System.out.println("Ormanların Kralı mı? " + (isKingOfJungle ? "Evet" : "Hayır"));
    }
}
