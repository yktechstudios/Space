package OOP.Polymorphism;

/**
 * METHOD OVERLOADING (Metod Aşırı Yükleme) Örneği
 * 
 * COMPILE-TIME POLYMORPHİSM:
 * - Aynı isimde farklı parametreli metodlar
 * - Derleyici hangisinin çağrılacağına DERLEME zamanında karar verir
 * - Parametre sayısı, tipi veya sırası farklı olmalıdır
 * 
 * FARKLAR:
 * 1. Parametre sayısı farklı
 * 2. Parametre tipi farklı
 * 3. Parametre sırası farklı
 * 
 * SADECE DÖN üş TİPİ FARKLIYSA OVERLOADING OLMAZ!
 */
public class Calculator {
    
    // ═══════════════════════════════════════════════
    // METHOD OVERLOADING - PARAMETRE SAYISINA GÖRE
    // ═══════════════════════════════════════════════
    
    /**
     * İki sayıyı topla
     */
    public int add(int a, int b) {
        System.out.println("add(int, int) çağrıldı");
        return a + b;
    }
    
    /**
     * Üç sayıyı topla - Parametre sayısı farklı!
     */
    public int add(int a, int b, int c) {
        System.out.println("add(int, int, int) çağrıldı");
        return a + b + c;
    }
    
    /**
     * Dört sayıyı topla - Parametre sayısı farklı!
     */
    public int add(int a, int b, int c, int d) {
        System.out.println("add(int, int, int, int) çağrıldı");
        return a + b + c + d;
    }
    
    // ═════════════════════════════════════════════════
    // METHOD OVERLOADING - PARAMETRE TİPİNE GÖRE
    // ═══════════════════════════════════════════════════
    
    /**
     * İki double sayıyı topla - Parametre tipi farklı!
     */
    public double add(double a, double b) {
        System.out.println("add(double, double) çağrıldı");
        return a + b;
    }
    
    /**
     * İki String'i birleştir - Parametre tipi farklı!
     */
    public String add(String a, String b) {
        System.out.println("add(String, String) çağrıldı");
        return a + b;
    }
    
    // ═══════════════════════════════════════════════
    // METHOD OVERLOADING - PARAMETRE SIRASINA GÖRE
    // ═══════════════════════════════════════════════
    
    /**
     * int, double sırasında
     */
    public double calculate(int a, double b) {
        System.out.println("calculate(int, double) çağrıldı");
        return a + b;
    }
    
    /**
     * double, int sırasında - Sıra farklı!
     */
    public double calculate(double a, int b) {
        System.out.println("calculate(double, int) çağrıldı");
        return a + b;
    }
    
    // ═══════════════════════════════════════════════
    // DAHA KARMAŞIK OVERLOADING ÖRNEKLERİ
    // ═══════════════════════════════════════════════
    
    /**
     * Dizi toplamı
     */
    public int add(int[] numbers) {
        System.out.println("add(int[]) çağrıldı");
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }
    
    /**
     * Varargs (değişken sayıda parametre) ile toplama
     */
    public int addAll(int... numbers) {
        System.out.println("addAll(int...) çağrıldı - " + numbers.length + " parametre");
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }
    
    // ═══════════════════════════════════════════════
    // ÇARPMA İŞLEMİ - Farklı Varyasyonlar
    // ═══════════════════════════════════════════════
    
    public int multiply(int a, int b) {
        return a * b;
    }
    
    public double multiply(double a, double b) {
        return a * b;
    }
    
    public int multiply(int a, int b, int c) {
        return a * b * c;
    }
    
    // ═══════════════════════════════════════════════
    // ALAN HESAPLAMA - Farklı Şekiller
    // ═══════════════════════════════════════════════
    
    /**
     * Kare alanı - tek parametre
     */
    public double calculateArea(double side) {
        System.out.println("Kare alanı hesaplanıyor");
        return side * side;
    }
    
    /**
     * Dikdörtgen alanı - iki parametre
     */
    public double calculateArea(double width, double height) {
        System.out.println("Dikdörtgen alanı hesaplanıyor");
        return width * height;
    }
    
    /**
     * Daire alanı - String ile işaretlenmiş
     */
    public double calculateArea(double radius, String shape) {
        if (shape.equalsIgnoreCase("circle")) {
            System.out.println("Daire alanı hesaplanıyor");
            return Math.PI * radius * radius;
        }
        return 0.0;
    }
    
    // ═══════════════════════════════════════════════
    // YARDIMCI METODLAR
    // ═══════════════════════════════════════════════
    
    public void displayResult(String operation, double result) {
        System.out.println("→ Sonuç: " + result);
        System.out.println();
    }
}
