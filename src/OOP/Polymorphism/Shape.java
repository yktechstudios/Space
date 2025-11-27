package OOP.Polymorphism;

/**
 * POLYMORPHISM (ÇOK BİÇİMLİLİK) - Temel Kavramlar:
 * 
 * TANIM:
 * "Poly" = Çok, "Morph" = Biçim
 * Aynı eylemin farklı nesneler tarafından farklı şekillerde yerine getirilmesidir.
 * 
 * POLYMORPHİSM TÜRLERİ:
 * 
 * 1. COMPILE-TIME POLYMORPHİSM (Derleme Zamanı)
 *    - Method Overloading (Metod Aşırı Yükleme)
 *    - Aynı isimli farklı parametreli metodlar
 *    - Derleyici hangisinin çağrılacağına DERLEME zamanında karar verir
 * 
 * 2. RUNTIME POLYMORPHİSM (Çalışma Zamanı) ⭐ ASIL ÖNEMLİ
 *    - Method Overriding (Metod Ezme)
 *    - Üst sınıf referansı, alt sınıf nesnesini tutar
 *    - Hangi metodun çalışacağına ÇALIŞMA zamanında karar verilir
 *    - Inheritance + Override ile sağlanır
 * 
 * ÖNEMLİ KURAL:
 * Teacher teacher = new MathTeacher();
 * teacher.teach();
 * → Referans tipi Teacher, nesne tipi MathTeacher
 * → Çalışan metod: MathTeacher'ın override ettiği metod!
 */
public class Shape {
    
    protected String name;
    protected String color;
    
    public Shape() {
        this.name = "Generic Shape";
        this.color = "No Color";
    }
    
    public Shape(String name, String color) {
        this.name = name;
        this.color = color;
    }
    
    // ═══════════════════════════════════════════════
    // POLYMORPHİC METODLAR
    // Bu metodlar alt sınıflarda override edilecek
    // ═══════════════════════════════════════════════
    
    /**
     * Alan hesaplama - Her şekil için farklı!
     * Alt sınıflar MUTLAKA override etmelidir
     */
    public double calculateArea() {
        System.out.println("Genel şekil için alan hesaplanamaz!");
        return 0.0;
    }
    
    /**
     * Çevre hesaplama - Her şekil için farklı!
     */
    public double calculatePerimeter() {
        System.out.println("Genel şekil için çevre hesaplanamaz!");
        return 0.0;
    }
    
    /**
     * Çizim - Her şekil kendini farklı çizer
     */
    public void draw() {
        System.out.println("Genel bir şekil çiziliyor");
    }
    
    /**
     * Bilgi gösterme - Override edilebilir
     */
    public void displayInfo() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("  📐 ŞEKİL BİLGİLERİ");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("Şekil Adı  : " + name);
        System.out.println("Renk       : " + color);
        System.out.println("Alan       : " + calculateArea());
        System.out.println("Çevre      : " + calculatePerimeter());
    }
    
    // Getter ve Setter
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
}
