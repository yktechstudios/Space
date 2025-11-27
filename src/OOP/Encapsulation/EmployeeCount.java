package OOP.Encapsulation;

/**
 * ENCAPSULATION (KAPSÜLLEME) - Temel Kavramlar:
 * 
 * TANIM:
 * Verileri (fields/değişkenler) korumak için private yapmak ve
 * dışarıya kontrollü bir şekilde erişim sağlamak (getter/setter metodları ile)
 * 
 * ERİŞİM BELİRTEÇLERİ (Access Modifiers):
 * 
 * 1. private   : Sadece aynı sınıf içinden erişilebilir ⬤
 * 2. default   : Sadece aynı package içinden erişilebilir (belirtilmezse)
 * 3. protected : Aynı package + alt sınıflardan erişilebilir
 * 4. public    : Her yerden erişilebilir ⬤
 * 
 * NEDEN ENCAPSULATION?
 * ✓ Veri güvenliği: Dışarıdan direkt erişimi engeller
 * ✓ Kontrol: Değer ataması sırasında validasyon yapılabilir
 * ✓ Esneklik: İç yapı değişse bile dış arayüz aynı kalır
 * ✓ Read-Only veya Write-Only alanlar oluşturulabilir
 */
public class EmployeeCount {
    
    // ═══════════════════════════════════════════════
    // PRIVATE ALANLAR - Dışarıdan erişilemez!
    // ═══════════════════════════════════════════════
    
    private int numOfEmployees = 0;     // Çalışan sayısı
    private String companyName;          // Şirket adı
    private final int MAX_EMPLOYEES = 10000; // Maksimum kapasite (sabit)
    
    // ═══════════════════════════════════════════════
    // CONSTRUCTOR
    // ═══════════════════════════════════════════════
    
    public EmployeeCount(String companyName) {
        this.companyName = companyName;
        System.out.println("✓ " + companyName + " şirketi oluşturuldu!");
    }
    
    // ═══════════════════════════════════════════════
    // GETTER METODLARI - Veriyi OKUMAK için
    // ═══════════════════════════════════════════════
    
    /**
     * Çalışan sayısını döndürür (READ işlemi)
     * Dışarıdan numOfEmployees'e direkt erişilemez ama bu metod ile okunabilir
     */
    public int getNumOfEmployees() {
        return numOfEmployees;
    }
    
    /**
     * Şirket adını döndürür
     */
    public String getCompanyName() {
        return companyName;
    }
    
    /**
     * Maksimum kapasite bilgisini döndürür
     * NOT: MAX_EMPLOYEES final olduğu için setter'ı yoktur (değiştirilemez)
     */
    public int getMaxEmployees() {
        return MAX_EMPLOYEES;
    }
    
    // ═══════════════════════════════════════════════
    // SETTER METODLARI - Veriyi DEĞİŞTİRMEK için
    // ═══════════════════════════════════════════════
    
    /**
     * Çalışan sayısını ayarlar (WRITE işlemi)
     * 
     * AVANTAJ: Setter içinde KONTROL yapabiliriz!
     * - Negatif değer kontrolü
     * - Maksimum kapasite kontrolü
     * - Loglama
     * - İş mantığı kuralları
     */
    public void setNumOfEmployees(int count) {
        // Validasyon 1: Negatif değer kontrolü
        if (count < 0) {
            System.out.println("❌ HATA: Çalışan sayısı negatif olamaz!");
            return;
        }
        
        // Validasyon 2: Maksimum kapasite kontrolü
        if (count > MAX_EMPLOYEES) {
            System.out.println("❌ HATA: Maksimum kapasite aşıldı! (Max: " + MAX_EMPLOYEES + ")");
            return;
        }
        
        // Başarılı atama
        System.out.println("✓ Çalışan sayısı güncellendi: " + this.numOfEmployees + " → " + count);
        this.numOfEmployees = count;
    }
    
    /**
     * Şirket adını değiştirir
     * İş kuralı: Boş olamaz
     */
    public void setCompanyName(String companyName) {
        if (companyName == null || companyName.trim().isEmpty()) {
            System.out.println("❌ HATA: Şirket adı boş olamaz!");
            return;
        }
        System.out.println("✓ Şirket adı güncellendi: " + this.companyName + " → " + companyName);
        this.companyName = companyName;
    }
    
    // ═══════════════════════════════════════════════
    // ÖZEL İŞ MANTIKLARI - Encapsulation sayesinde
    // ═══════════════════════════════════════════════
    
    /**
     * Yeni çalışan ekleme
     * Setter kullanarak iç mantığı gizliyoruz
     */
    public void hireEmployee(int count) {
        System.out.println("\n🔹 " + count + " yeni çalışan işe alınıyor...");
        setNumOfEmployees(this.numOfEmployees + count);
    }
    
    /**
     * Çalışan çıkarma
     */
    public void fireEmployee(int count) {
        System.out.println("\n🔹 " + count + " çalışan işten çıkarılıyor...");
        int newCount = this.numOfEmployees - count;
        setNumOfEmployees(newCount);
    }
    
    /**
     * Şirket bilgilerini göster
     */
    public void displayCompanyInfo() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("  📊 ŞİRKET BİLGİLERİ");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("Şirket Adı      : " + companyName);
        System.out.println("Çalışan Sayısı  : " + numOfEmployees);
        System.out.println("Max Kapasite    : " + MAX_EMPLOYEES);
        System.out.println("Doluluk Oranı   : %" + (numOfEmployees * 100.0 / MAX_EMPLOYEES));
    }
}
