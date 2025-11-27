package OOP.Encapsulation;

/**
 * ENCAPSULATION DEMO - Tüm Örneklerin Kullanımı
 * 
 * Bu demo şunları gösterir:
 * 1. Private field'lara erişim engellenir
 * 2. Getter/Setter ile kontrollü erişim
 * 3. Validation (doğrulama) örnekleri
 * 4. Read-Only field'lar
 * 5. İş mantıklarının gizlenmesi
 */
public class EncapsulationDemo {
    
    public static void main(String[] args) {
        
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║   ENCAPSULATION (KAPSÜLLEME) KAVRAMI - DEMO   ║");
        System.out.println("╚════════════════════════════════════════════════╝\n");
        
        // ══════════════════════════════════════════════════════════
        // ÖRNEK 1: ŞİRKET ÇALIŞAN YÖNETİMİ
        // ══════════════════════════════════════════════════════════
        
        System.out.println("═══ ÖRNEK 1: ŞİRKET ÇALIŞAN YÖNETİMİ ═══\n");
        
        EmployeeCount company = new EmployeeCount("TechCorp A.Ş.");
        
        // ❌ HATA: Private field'a direkt erişilemez!
        // company.numOfEmployees = 100;  // DERLEME HATASI!
        
        // ✓ DOĞRU: Setter metodu ile erişim
        company.setNumOfEmployees(5613);
        company.displayCompanyInfo();
        
        // Çalışan işe alma
        company.hireEmployee(50);
        company.displayCompanyInfo();
        
        // Çalışan çıkarma
        company.fireEmployee(20);
        company.displayCompanyInfo();
        
        // Validasyon örnekleri
        System.out.println("\n--- VALİDASYON TESTLERİ ---");
        company.setNumOfEmployees(-10);        // ❌ Negatif değer
        company.setNumOfEmployees(15000);      // ❌ Maksimum aşımı
        company.setCompanyName("");            // ❌ Boş isim
        
        // Getter kullanımı
        System.out.println("\n--- GETTER KULLANIMI ---");
        System.out.println("Şirket: " + company.getCompanyName());
        System.out.println("Çalışan Sayısı: " + company.getNumOfEmployees());
        System.out.println("Max Kapasite: " + company.getMaxEmployees());
        
        // ══════════════════════════════════════════════════════════
        // ÖRNEK 2: BANKA HESABI YÖNETİMİ
        // ══════════════════════════════════════════════════════════
        
        System.out.println("\n\n═══ ÖRNEK 2: BANKA HESABI YÖNETİMİ ═══\n");
        
        BankAccount account = new BankAccount("TR1234567890", "Ahmet Yılmaz", "1234", 1000.0);
        account.displayAccountInfo();
        
        // Para yatırma
        System.out.println("\n--- PARA YATIRMA ---");
        account.deposit(500.0);
        account.deposit(-100.0);  // ❌ Negatif miktar
        
        // Para çekme (şifre ile)
        System.out.println("\n--- PARA ÇEKME ---");
        account.withdraw(200.0, "1234");   // ✓ Doğru şifre
        account.withdraw(300.0, "9999");   // ❌ Yanlış şifre
        account.withdraw(5000.0, "1234");  // ❌ Yetersiz bakiye
        
        account.displayAccountInfo();
        
        // Şifre değiştirme
        System.out.println("\n--- ŞİFRE DEĞİŞTİRME ---");
        account.changePassword("9999", "5678");  // ❌ Eski şifre yanlış
        account.changePassword("1234", "56");    // ❌ Yeni şifre çok kısa
        account.changePassword("1234", "5678");  // ✓ Başarılı
        
        // Yeni şifre ile işlem
        System.out.println("\n--- YENİ ŞİFRE İLE İŞLEM ---");
        account.withdraw(100.0, "5678");  // ✓ Yeni şifre ile çalıştı
        
        account.displayAccountInfo();
        
        // ❌ Private field'lara erişim yok!
        // account.balance = 999999;  // DERLEME HATASI!
        // account.password = "hack"; // DERLEME HATASI!
        
        // ══════════════════════════════════════════════════════════
        // ÖRNEK 3: ÖĞRENCİ YÖNETİMİ (Read-Only Field)
        // ══════════════════════════════════════════════════════════
        
        System.out.println("\n\n═══ ÖRNEK 3: ÖĞRENCİ YÖNETİMİ ═══\n");
        
        Student student = new Student("2021001", "Ayşe Demir", 20);
        student.displayStudentInfo();
        
        // Öğrenci bilgilerini güncelleme
        System.out.println("\n--- BİLGİ GÜNCELLEME ---");
        student.setEmail("ayse.demir@university.edu");
        student.setGpa(3.75);
        student.displayStudentInfo();
        
        // Validasyon testleri
        System.out.println("\n--- VALİDASYON TESTLERİ ---");
        student.setAge(10);          // ❌ Yaş çok küçük
        student.setAge(150);         // ❌ Yaş çok büyük
        student.setGpa(5.0);         // ❌ GPA çok yüksek
        student.setGpa(-1.0);        // ❌ GPA negatif
        student.setEmail("invalid"); // ❌ Geçersiz e-posta
        student.setName("");         // ❌ Boş isim
        
        // Read-Only field testi
        System.out.println("\n--- READ-ONLY FIELD ---");
        System.out.println("Öğrenci No: " + student.getStudentId());
        // student.setStudentId("9999"); // ❌ DERLEME HATASI! Setter yok!
        
        // ══════════════════════════════════════════════════════════
        // ENCAPSULATION'IN FAYDALARI
        // ══════════════════════════════════════════════════════════
        
        System.out.println("\n\n╔════════════════════════════════════════════════╗");
        System.out.println("║        ENCAPSULATION'IN FAYDALARI              ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("✓ VERİ GÜVENLİĞİ");
        System.out.println("  - Private field'lar dışarıdan değiştirilemez");
        System.out.println("  - Kritik veriler korunur (şifre, bakiye vb.)");
        System.out.println();
        System.out.println("✓ KONTROL VE VALİDASYON");
        System.out.println("  - Setter'larda değer kontrolleri yapılır");
        System.out.println("  - Hatalı veri girişi engellenir");
        System.out.println("  - İş kuralları uygulanır");
        System.out.println();
        System.out.println("✓ ESNEKLİK");
        System.out.println("  - İç yapı değişse bile dış arayüz aynı kalır");
        System.out.println("  - Kod değişiklikleri sadece sınıf içinde yapılır");
        System.out.println();
        System.out.println("✓ READ-ONLY / WRITE-ONLY ALANLAR");
        System.out.println("  - Sadece getter olan field → Read-Only");
        System.out.println("  - Sadece setter olan field → Write-Only");
        System.out.println();
        System.out.println("✓ BAKIM KOLAYLIğI");
        System.out.println("  - Hata ayıklama kolaylaşır");
        System.out.println("  - Kodun anlaşılabilirliği artar");
        
        // ══════════════════════════════════════════════════════════
        // ENCAPSULATION OLMADAN NE OLURDU?
        // ══════════════════════════════════════════════════════════
        
        System.out.println("\n\n╔════════════════════════════════════════════════╗");
        System.out.println("║      ENCAPSULATION OLMADAN NE OLURDU?          ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("❌ Bakiye direkt değiştirilebilirdi:");
        System.out.println("   account.balance = 999999;  // Güvenlik açığı!");
        System.out.println();
        System.out.println("❌ Negatif değer atanabilirdi:");
        System.out.println("   company.numOfEmployees = -100;  // Mantıksız!");
        System.out.println();
        System.out.println("❌ GPA 10.0 olabilirdi:");
        System.out.println("   student.gpa = 10.0;  // Geçersiz değer!");
        System.out.println();
        System.out.println("❌ Şifre görünür olurdu:");
        System.out.println("   System.out.println(account.password);  // Güvenlik riski!");
        System.out.println();
        System.out.println("✓ ENCAPSULATION bu sorunları çözer!");
    }
}
