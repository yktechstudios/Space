package OOP.Polymorphism;

/**
 * POLYMORPHİSM DEMO - Tüm Polymorphism Türlerini Gösteren Örnekler
 * 
 * Bu demo şunları gösterir:
 * 1. Runtime Polymorphism (Method Overriding)
 * 2. Compile-time Polymorphism (Method Overloading)
 * 3. Üst sınıf referansı ile alt sınıf nesneleri
 * 4. Polymorphic diziler
 * 5. instanceof operatörü
 */
public class PolymorphismDemo {
    
    public static void main(String[] args) {
        
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║  POLYMORPHİSM (ÇOK BİÇİMLİLİK) KAVRAMI - DEMO ║");
        System.out.println("╚════════════════════════════════════════════════╝\n");
        
        // ══════════════════════════════════════════════════════════
        // 1. RUNTIME POLYMORPHİSM - Method Overriding
        // ══════════════════════════════════════════════════════════
        
        System.out.println("═══ 1. RUNTIME POLYMORPHİSM (Method Overriding) ═══\n");
        
        // Normal kullanım - Her sınıf kendi tipinde
        System.out.println("--- Normal Kullanım ---\n");
        
        Circle circle = new Circle(5.0, "Kırmızı");
        Rectangle rectangle = new Rectangle(4.0, 6.0, "Mavi");
        Triangle triangle = new Triangle(3.0, 4.0, 3.0, 4.0, 5.0, "Yeşil");
        
        circle.draw();
        rectangle.draw();
        triangle.draw();
        
        // POLYMORPHİC kullanım - Üst sınıf referansı!
        System.out.println("\n--- POLYMORPHİC Kullanım ---");
        System.out.println("(Üst sınıf referansı ile alt sınıf nesneleri)\n");
        
        // ÖNEMLİ: Referans tipi Shape, nesne tipi Circle/Rectangle/Triangle
        Shape shape1 = new Circle(7.0, "Sarı");
        Shape shape2 = new Rectangle(5.0, 8.0, "Mor");
        Shape shape3 = new Triangle(6.0, 4.0, 5.0, 5.0, 6.0, "Turuncu");
        
        // Hangi metod çalışır? → Alt sınıfın override ettiği metod!
        shape1.draw();  // Circle'ın draw'ı çalışır
        shape2.draw();  // Rectangle'ın draw'ı çalışır
        shape3.draw();  // Triangle'ın draw'ı çalışır
        
        // ══════════════════════════════════════════════════════════
        // 2. POLYMORPHİC DİZİLER
        // ══════════════════════════════════════════════════════════
        
        System.out.println("\n\n═══ 2. POLYMORPHİC DİZİLER ═══\n");
        
        // Farklı şekilleri tek bir dizide tutma!
        Shape[] shapes = new Shape[6];
        shapes[0] = new Circle(3.0, "Beyaz");
        shapes[1] = new Rectangle(4.0, 5.0, "Siyah");
        shapes[2] = new Triangle(3.0, 4.0, 3.0, 4.0, 5.0, "Pembe");
        shapes[3] = new Circle(6.0, "Lacivert");
        shapes[4] = new Rectangle(7.0, 2.0, "Kahverengi");
        shapes[5] = new Triangle(5.0, 5.0, 5.0, 5.0, 5.0, "Gri");
        
        System.out.println("--- Tüm Şekilleri Çizme ---\n");
        for (Shape shape : shapes) {
            shape.draw();
        }
        
        System.out.println("\n--- Tüm Şekillerin Alanlarını Hesaplama ---\n");
        double totalArea = 0;
        for (Shape shape : shapes) {
            double area = shape.calculateArea();  // Her biri kendi hesaplamasını yapar!
            System.out.println(shape.getName() + " alanı: " + String.format("%.2f", area));
            totalArea += area;
        }
        System.out.println("\nToplam Alan: " + String.format("%.2f", totalArea));
        
        System.out.println("\n--- Tüm Şekillerin Çevrelerini Hesaplama ---\n");
        for (Shape shape : shapes) {
            double perimeter = shape.calculatePerimeter();
            System.out.println(shape.getName() + " çevresi: " + String.format("%.2f", perimeter));
        }
        
        // ══════════════════════════════════════════════════════════
        // 3. POLYMORPHİC METOD PARAMETRELERİ
        // ══════════════════════════════════════════════════════════
        
        System.out.println("\n\n═══ 3. POLYMORPHİC METOD PARAMETRELERİ ═══\n");
        
        Circle c = new Circle(4.0, "Kırmızı");
        Rectangle r = new Rectangle(3.0, 5.0, "Mavi");
        
        // Tek bir metod, her türlü Shape'i kabul eder!
        printShapeInfo(c);
        printShapeInfo(r);
        printShapeInfo(new Triangle(4.0, 3.0, 3.0, 4.0, 5.0, "Yeşil"));
        
        // ══════════════════════════════════════════════════════════
        // 4. instanceof OPERATÖRÜ
        // ══════════════════════════════════════════════════════════
        
        System.out.println("\n═══ 4. instanceof OPERATÖRÜ ═══\n");
        
        Shape mysteryShape = new Circle(5.0, "Gizli Renk");
        
        System.out.println("mysteryShape hangi tipte?\n");
        
        if (mysteryShape instanceof Circle) {
            System.out.println("✓ mysteryShape bir Circle!");
            Circle tempCircle = (Circle) mysteryShape;  // Casting (tür dönüşümü)
            System.out.println("  Yarıçapı: " + tempCircle.getRadius());
        }
        
        if (mysteryShape instanceof Rectangle) {
            System.out.println("✓ mysteryShape bir Rectangle!");
        } else {
            System.out.println("✗ mysteryShape bir Rectangle değil!");
        }
        
        if (mysteryShape instanceof Shape) {
            System.out.println("✓ mysteryShape bir Shape!");
        }
        
        // ══════════════════════════════════════════════════════════
        // 5. COMPILE-TIME POLYMORPHİSM - Method Overloading
        // ══════════════════════════════════════════════════════════
        
        System.out.println("\n\n═══ 5. COMPILE-TIME POLYMORPHİSM (Method Overloading) ═══\n");
        
        Calculator calc = new Calculator();
        
        System.out.println("--- Farklı Parametre Sayıları ---\n");
        calc.displayResult("2 + 3", calc.add(2, 3));
        calc.displayResult("2 + 3 + 4", calc.add(2, 3, 4));
        calc.displayResult("2 + 3 + 4 + 5", calc.add(2, 3, 4, 5));
        
        System.out.println("--- Farklı Parametre Tipleri ---\n");
        calc.displayResult("2.5 + 3.7", calc.add(2.5, 3.7));
        calc.displayResult("\"Hello\" + \" World\"", 0);
        System.out.println("→ Sonuç: " + calc.add("Hello", " World") + "\n");
        
        System.out.println("--- Farklı Parametre Sıraları ---\n");
        calc.displayResult("calculate(10, 5.5)", calc.calculate(10, 5.5));
        calc.displayResult("calculate(5.5, 10)", calc.calculate(5.5, 10));
        
        System.out.println("--- Dizi ve Varargs ---\n");
        int[] numbers = {1, 2, 3, 4, 5};
        calc.displayResult("Dizi toplamı", calc.add(numbers));
        calc.displayResult("Varargs toplamı", calc.addAll(1, 2, 3, 4, 5, 6, 7));
        
        System.out.println("--- Alan Hesaplama Overloading ---\n");
        calc.displayResult("Kare alanı (5)", calc.calculateArea(5));
        calc.displayResult("Dikdörtgen alanı (4x6)", calc.calculateArea(4, 6));
        calc.displayResult("Daire alanı (3)", calc.calculateArea(3, "circle"));
        
        // ══════════════════════════════════════════════════════════
        // POLYMORPHİSM'İN GERÇEK HAYAT ÖRNEĞİ
        // ══════════════════════════════════════════════════════════
        
        System.out.println("\n═══ 6. GERÇEK HAYAT ÖRNEĞİ ═══\n");
        System.out.println("Çizim Uygulaması Simülasyonu:\n");
        
        Shape[] canvas = {
            new Circle(2.0, "Kırmızı"),
            new Rectangle(3.0, 4.0, "Mavi"),
            new Circle(1.5, "Yeşil"),
            new Triangle(2.0, 3.0, 2.0, 3.0, 3.6, "Sarı"),
            new Rectangle(5.0, 1.0, "Mor")
        };
        
        // Tüm şekilleri çiz
        System.out.println("🎨 Tuval hazırlanıyor...\n");
        for (int i = 0; i < canvas.length; i++) {
            System.out.println((i+1) + ". ");
            canvas[i].draw();
        }
        
        // İstatistikler
        System.out.println("\n📊 Tuval İstatistikleri:");
        int circleCount = 0, rectangleCount = 0, triangleCount = 0;
        for (Shape shape : canvas) {
            if (shape instanceof Circle) circleCount++;
            else if (shape instanceof Rectangle) rectangleCount++;
            else if (shape instanceof Triangle) triangleCount++;
        }
        System.out.println("Daire sayısı     : " + circleCount);
        System.out.println("Dikdörtgen sayısı: " + rectangleCount);
        System.out.println("Üçgen sayısı     : " + triangleCount);
        System.out.println("Toplam şekil     : " + canvas.length);
        
        // ══════════════════════════════════════════════════════════
        // POLYMORPHİSM'İN FAYDALARI
        // ══════════════════════════════════════════════════════════
        
        System.out.println("\n\n╔════════════════════════════════════════════════╗");
        System.out.println("║         POLYMORPHİSM'İN FAYDALARI              ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("✓ ESNEKLİK");
        System.out.println("  - Tek bir referans ile birden fazla nesne tipi");
        System.out.println("  - Shape[] dizisi ile tüm şekilleri yönetme");
        System.out.println();
        System.out.println("✓ KOD YENİDEN KULLANILABİLİRLİK");
        System.out.println("  - printShapeInfo() metodu her Shape için çalışır");
        System.out.println("  - Yeni şekil eklenince metod değişmez");
        System.out.println();
        System.out.println("✓ BAKIM KOLAYLIğI");
        System.out.println("  - Yeni şekil türü eklemek kolay");
        System.out.println("  - Mevcut kodlar değişmez (Open/Closed Principle)");
        System.out.println();
        System.out.println("✓ RUNTIME KARAR VERME");
        System.out.println("  - Hangi metodun çalışacağına çalışma zamanında karar verilir");
        System.out.println("  - Daha dinamik ve güçlü yapılar");
        System.out.println();
        System.out.println("✓ OVERLOADING ile KULLANIM KOLAYLIĞI");
        System.out.println("  - add(2,3), add(2,3,4), add(2.5,3.5) → Aynı isim!");
        System.out.println("  - Geliştiriciler için sezgisel API");
    }
    
    /**
     * POLYMORPHİC METOD - Her türlü Shape'i kabul eder
     * 
     * Bu metod, Shape ve ondan türeyen TÜM sınıflarla çalışır!
     * Circle, Rectangle, Triangle veya gelecekte eklenecek her şekil!
     */
    public static void printShapeInfo(Shape shape) {
        System.out.println("\n--- Şekil Detayları ---");
        System.out.println("Tip: " + shape.getClass().getSimpleName());
        shape.draw();
        System.out.println("Alan: " + String.format("%.2f", shape.calculateArea()));
        System.out.println("Çevre: " + String.format("%.2f", shape.calculatePerimeter()));
    }
}
