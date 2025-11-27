package OOP.Inheritance;

/**
 * INHERITANCE DEMO - Kalıtımın Tüm Yönlerini Gösteren Örnekler
 * 
 * Bu demo şunları gösterir:
 * 1. Single Inheritance (Tek kalıtım)
 * 2. Multilevel Inheritance (Çok seviyeli kalıtım)
 * 3. Hierarchical Inheritance (Hiyerarşik kalıtım)
 * 4. Method Overriding (Metod ezme)
 * 5. super Anahtar Kelimesi
 * 6. Constructor Zincirleme
 */
public class InheritanceDemo {
    
    public static void main(String[] args) {
        
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║     INHERITANCE (KALITIM) KAVRAMI - DEMO      ║");
        System.out.println("╚════════════════════════════════════════════════╝\n");
        
        // ══════════════════════════════════════════════════════════
        // 1. ÜST SINIF (PARENT CLASS) KULLANIMI
        // ══════════════════════════════════════════════════════════
        
        System.out.println("═══ 1. ÜST SINIF (TEACHER) KULLANIMI ═══\n");
        
        Teacher teacher = new Teacher("Mehmet Öz", 1001, 15000);
        teacher.displayInfo();
        teacher.does();
        teacher.enterClassroom();
        teacher.giveHomework();
        
        // ══════════════════════════════════════════════════════════
        // 2. SINGLE INHERITANCE (TEK KALITIM)
        // Teacher → MathTeacher
        // ══════════════════════════════════════════════════════════
        
        System.out.println("\n\n═══ 2. SINGLE INHERITANCE (MathTeacher) ═══\n");
        
        MathTeacher mathTeacher = new MathTeacher("Ayşe Yılmaz", 1002, 18000, "Cebir", 10);
        mathTeacher.setHasPhd(true);
        
        System.out.println("\n--- MathTeacher Bilgileri ---");
        mathTeacher.displayInfo();
        
        System.out.println("\n--- Üst Sınıftan Gelen Metodlar ---");
        mathTeacher.enterClassroom();      // Teacher'dan geldi
        mathTeacher.giveHomework();        // Teacher'dan geldi
        
        System.out.println("\n--- Override Edilmiş Metod ---");
        mathTeacher.does();                // Override edildi!
        
        System.out.println("\n--- MathTeacher'a Özel Metodlar ---");
        mathTeacher.solveMathProblem("2x + 5 = 15, x = ?");
        mathTeacher.prepareExam("Denklemler ve Eşitsizlikler");
        mathTeacher.teachFormula("a² + b² = c² (Pisagor Teoremi)");
        
        // ══════════════════════════════════════════════════════════
        // 3. HIERARCHICAL INHERITANCE (HİYERARŞİK KALITIM)
        // Aynı üst sınıftan birden fazla alt sınıf
        // ══════════════════════════════════════════════════════════
        
        System.out.println("\n\n═══ 3. HIERARCHICAL INHERITANCE (PhysicsTeacher) ═══\n");
        
        PhysicsTeacher physicsTeacher = new PhysicsTeacher("Ali Kaya", 1003, 17000, "Kuantum Fiziği");
        
        System.out.println("\n--- PhysicsTeacher Bilgileri ---");
        physicsTeacher.displayInfo();
        
        System.out.println("\n--- Üst Sınıftan Gelen Metodlar ---");
        physicsTeacher.enterClassroom();   // Teacher'dan geldi
        
        System.out.println("\n--- Override Edilmiş Metod ---");
        physicsTeacher.does();             // Override edildi!
        
        System.out.println("\n--- PhysicsTeacher'a Özel Metodlar ---");
        physicsTeacher.conductExperiment("Newton'un Hareket Kanunları Deneyi");
        physicsTeacher.explainConcept("Kuantum Süperpozisyonu");
        
        // ══════════════════════════════════════════════════════════
        // 4. MULTILEVEL INHERITANCE (ÇOK SEVİYELİ KALITIM)
        // Teacher → MathTeacher → SeniorTeacher
        // ══════════════════════════════════════════════════════════
        
        System.out.println("\n\n═══ 4. MULTILEVEL INHERITANCE (SeniorTeacher) ═══\n");
        
        SeniorTeacher seniorTeacher = new SeniorTeacher(
            "Prof. Dr. Zeynep Demir", 1004, 25000, 
            "İleri Matematik", 20, "Diferansiyel Geometri"
        );
        seniorTeacher.setHasPhd(true);
        seniorTeacher.setDepartmentHead(true);
        
        System.out.println("\n--- SeniorTeacher Bilgileri ---");
        seniorTeacher.displayInfo();
        
        System.out.println("\n--- Teacher'dan Gelen Metodlar ---");
        seniorTeacher.enterClassroom();
        
        System.out.println("\n--- MathTeacher'dan Gelen Metodlar ---");
        seniorTeacher.solveMathProblem("∫(x² + 2x + 1)dx = ?");
        
        System.out.println("\n--- SeniorTeacher'a Özel Metodlar ---");
        seniorTeacher.mentorTeacher("Ahmet Bey");
        seniorTeacher.conductResearch();
        seniorTeacher.attendConference("Uluslararası Matematik Kongresi 2024");
        
        // ══════════════════════════════════════════════════════════
        // 5. POLYMORPHİSM İLE KALITIM
        // Üst sınıf referansı ile alt sınıf nesnelerini tutma
        // ══════════════════════════════════════════════════════════
        
        System.out.println("\n\n═══ 5. POLYMORPHİSM İLE KALITIM ═══\n");
        
        System.out.println("--- Üst Sınıf Referansı ile Alt Sınıf Nesneleri ---\n");
        
        // Üst sınıf referansı, alt sınıf nesnelerini tutabilir
        Teacher t1 = new MathTeacher("Fatma Arslan", 1005, 16000, "Geometri", 8);
        Teacher t2 = new PhysicsTeacher("Can Yıldız", 1006, 17500, "Termodinamik");
        Teacher t3 = new SeniorTeacher("Dr. Emre Şen", 1007, 23000, 
                                       "Analiz", 15, "Fonksiyonel Analiz");
        
        // Dizi ile yönetme
        Teacher[] teachers = {teacher, t1, t2, t3};
        
        System.out.println("Tüm öğretmenler çalışıyor:\n");
        for (int i = 0; i < teachers.length; i++) {
            System.out.println((i+1) + ". Öğretmen:");
            teachers[i].does();  // Her biri kendi override edilmiş metodunu çalıştırır!
            System.out.println();
        }
        
        // ══════════════════════════════════════════════════════════
        // 6. ERİŞİM KONTROLLÜ - Hangi Metodlar Erişilebilir?
        // ══════════════════════════════════════════════════════════
        
        System.out.println("\n═══ 6. ERİŞİM KONTROLÜ ═══\n");
        
        // MathTeacher referansı ile tüm metodlara erişim
        MathTeacher mt = new MathTeacher("Test", 9999, 10000, "Test", 5);
        mt.enterClassroom();        // ✓ Teacher'dan
        mt.does();                  // ✓ Override edilmiş
        mt.solveMathProblem("Test");// ✓ MathTeacher'dan
        
        // Teacher referansı ile sadece Teacher metodlarına erişim
        Teacher t = new MathTeacher("Test2", 9998, 10000, "Test2", 5);
        t.enterClassroom();         // ✓ Teacher'dan
        t.does();                   // ✓ MathTeacher'ın override'ı çalışır!
        // t.solveMathProblem("Test"); // ❌ HATA! Teacher'da bu metod yok
        
        // Çözüm: Casting (Tür dönüşümü)
        if (t instanceof MathTeacher) {
            MathTeacher tempMt = (MathTeacher) t;
            tempMt.solveMathProblem("Test"); // ✓ Şimdi çalışır!
        }
        
        // ══════════════════════════════════════════════════════════
        // KALITIMIN FAYDALARI
        // ══════════════════════════════════════════════════════════
        
        System.out.println("\n\n╔════════════════════════════════════════════════╗");
        System.out.println("║           KALITIMIN FAYDALARI                  ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("✓ KOD TEKRARINI ÖNLER");
        System.out.println("  - Ortak kodlar üst sınıfta bir kez yazılır");
        System.out.println("  - name, salary gibi alanlar her sınıfta tekrarlanmaz");
        System.out.println();
        System.out.println("✓ KOD YENİDEN KULLANILABİLİRLİK (Reusability)");
        System.out.println("  - Teacher'daki metodlar tüm alt sınıflarda kullanılır");
        System.out.println("  - enterClassroom(), giveHomework() vb. her yerde geçerli");
        System.out.println();
        System.out.println("✓ ÖZELLEŞTİRME (Customization)");
        System.out.println("  - Alt sınıflar kendi özel davranışlarını ekler");
        System.out.println("  - MathTeacher → solveMathProblem()");
        System.out.println("  - PhysicsTeacher → conductExperiment()");
        System.out.println();
        System.out.println("✓ POLYMORPHİSM DESTEĞİ");
        System.out.println("  - Üst sınıf referansı ile alt sınıf nesnelerini yönet");
        System.out.println("  - Teacher[] dizisi ile tüm öğretmen türlerini tut");
        System.out.println();
        System.out.println("✓ BAKIM KOLAYLIğI");
        System.out.println("  - Üst sınıftaki değişiklik tüm alt sınıflara yansır");
        System.out.println("  - Merkezi güncelleme yapılabilir");
        System.out.println();
        System.out.println("✓ HİYERARŞİK YAPILAMA");
        System.out.println("  - Gerçek dünya ilişkileri kodda modellenebilir");
        System.out.println("  - \"is-a\" ilişkisi: MathTeacher IS-A Teacher");
    }
}
