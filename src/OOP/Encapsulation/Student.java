package OOP.Encapsulation;

/**
 * ÖĞRENCİ SINIFI - Read-Only ve Validation Örnekleri
 * 
 * Bu örnekte:
 * - Bazı alanlar sadece okunabilir (Read-Only)
 * - Bazı alanlar değiştirilebilir ama kontrollü
 * - İş kuralları setter içinde uygulanır
 */
public class Student {
    
    // ═══════════════════════════════════════════════
    // PRIVATE ALANLAR
    // ═══════════════════════════════════════════════
    
    private final String studentId;      // READ-ONLY: Öğrenci numarası değişmez
    private String name;                 // Değiştirilebilir
    private int age;                     // Kontrollü değiştirilebilir
    private double gpa;                  // GPA (0.0 - 4.0 arası)
    private String email;                // E-posta
    
    // ═══════════════════════════════════════════════
    // CONSTRUCTOR
    // ═══════════════════════════════════════════════
    
    public Student(String studentId, String name, int age) {
        this.studentId = studentId;  // Sadece constructor'da atanır
        this.name = name;
        setAge(age);  // Setter kullanarak validasyon yap
        this.gpa = 0.0;
        System.out.println("✓ Öğrenci oluşturuldu: " + studentId + " - " + name);
    }
    
    // ═══════════════════════════════════════════════
    // GETTER METODLARI
    // ═══════════════════════════════════════════════
    
    /**
     * READ-ONLY: Öğrenci numarası
     * Setter YOK! Sadece constructor'da ayarlanır.
     */
    public String getStudentId() {
        return studentId;
    }
    
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    public double getGpa() {
        return gpa;
    }
    
    public String getEmail() {
        return email;
    }
    
    // ═══════════════════════════════════════════════
    // SETTER METODLARI (VALİDASYON ile)
    // ═══════════════════════════════════════════════
    
    /**
     * İsim değiştirme - Boş olamaz kontrolü
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("❌ HATA: İsim boş olamaz!");
            return;
        }
        this.name = name;
        System.out.println("✓ İsim güncellendi: " + name);
    }
    
    /**
     * Yaş değiştirme - Mantıklı aralık kontrolü
     */
    public void setAge(int age) {
        if (age < 16 || age > 100) {
            System.out.println("❌ HATA: Yaş 16-100 arasında olmalıdır!");
            return;
        }
        this.age = age;
    }
    
    /**
     * GPA değiştirme - 0.0 ile 4.0 arası olmalı
     */
    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) {
            System.out.println("❌ HATA: GPA 0.0 ile 4.0 arasında olmalıdır!");
            return;
        }
        this.gpa = gpa;
        System.out.println("✓ GPA güncellendi: " + gpa);
    }
    
    /**
     * E-posta değiştirme - Basit format kontrolü
     */
    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            System.out.println("❌ HATA: Geçerli bir e-posta adresi giriniz!");
            return;
        }
        this.email = email;
        System.out.println("✓ E-posta güncellendi: " + email);
    }
    
    // ═══════════════════════════════════════════════
    // YARDIMCI METODLAR
    // ═══════════════════════════════════════════════
    
    /**
     * Onur derecesi hesaplama
     */
    public String getHonors() {
        if (gpa >= 3.5) return "Yüksek Onur 🏆";
        else if (gpa >= 3.0) return "Onur ⭐";
        else if (gpa >= 2.0) return "Normal ✓";
        else return "Koşullu Başarı ⚠️";
    }
    
    /**
     * Öğrenci bilgilerini göster
     */
    public void displayStudentInfo() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("  🎓 ÖĞRENCİ BİLGİLERİ");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("Öğrenci No : " + studentId);
        System.out.println("Ad Soyad   : " + name);
        System.out.println("Yaş        : " + age);
        System.out.println("GPA        : " + gpa);
        System.out.println("Derece     : " + getHonors());
        System.out.println("E-posta    : " + (email != null ? email : "Belirtilmemiş"));
    }
}
