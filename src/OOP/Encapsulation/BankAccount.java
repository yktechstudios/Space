package OOP.Encapsulation;

/**
 * BANKA HESABI ÖRNEĞİ - Encapsulation'ın Gerçek Hayat Kullanımı
 * 
 * SENARYO:
 * Banka hesabındaki bakiye (balance) kritik bir veridir.
 * Herkes dilediği gibi değiştirememelidir!
 * 
 * ENCAPSULATION İLE ÇÖZÜM:
 * - balance private yapılır
 * - Para yatırma/çekme işlemleri kontrollü metodlar ile yapılır
 * - İş kuralları (bakiye kontrolü, limit vb.) metodlarda uygulanır
 */
public class BankAccount {
    
    // ═══════════════════════════════════════════════
    // PRIVATE ALANLAR
    // ═══════════════════════════════════════════════
    
    private String accountNumber;    // Hesap numarası
    private String accountHolder;    // Hesap sahibi
    private double balance;          // Bakiye (KRİTİK VERİ!)
    private String password;         // Şifre (GİZLİ VERİ!)
    
    private static final double MIN_BALANCE = 0.0;  // Minimum bakiye
    
    // ═══════════════════════════════════════════════
    // CONSTRUCTOR
    // ═══════════════════════════════════════════════
    
    public BankAccount(String accountNumber, String accountHolder, String password, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.password = password;
        this.balance = initialDeposit;
        System.out.println("✓ Hesap oluşturuldu: " + accountNumber + " (Sahibi: " + accountHolder + ")");
    }
    
    // ═══════════════════════════════════════════════
    // GETTER METODLARI
    // ═══════════════════════════════════════════════
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getAccountHolder() {
        return accountHolder;
    }
    
    /**
     * Bakiye bilgisini döndürür
     * ÖNEMLİ: Sadece okuma izni var, direkt değiştirme yok!
     */
    public double getBalance() {
        return balance;
    }
    
    /**
     * Şifre GETTERİ YOK!
     * Güvenlik nedeniyle şifre dışarıya verilmez.
     * Sadece doğrulama metodu vardır.
     */
    
    // ═══════════════════════════════════════════════
    // İŞ MANTIKLARI (Business Logic)
    // ═══════════════════════════════════════════════
    
    /**
     * Para yatırma işlemi
     * Encapsulation sayesinde kontrollü yapılır
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("❌ HATA: Yatırılacak miktar pozitif olmalıdır!");
            return;
        }
        
        balance += amount;
        System.out.println("✓ " + amount + " TL yatırıldı. Yeni bakiye: " + balance + " TL");
    }
    
    /**
     * Para çekme işlemi
     * İş kuralı: Bakiye yeterli mi kontrol et
     */
    public boolean withdraw(double amount, String inputPassword) {
        // Şifre kontrolü
        if (!verifyPassword(inputPassword)) {
            System.out.println("❌ HATA: Yanlış şifre!");
            return false;
        }
        
        // Miktar kontrolü
        if (amount <= 0) {
            System.out.println("❌ HATA: Çekilecek miktar pozitif olmalıdır!");
            return false;
        }
        
        // Bakiye kontrolü
        if (balance - amount < MIN_BALANCE) {
            System.out.println("❌ HATA: Yetersiz bakiye! (Mevcut: " + balance + " TL)");
            return false;
        }
        
        // Başarılı işlem
        balance -= amount;
        System.out.println("✓ " + amount + " TL çekildi. Kalan bakiye: " + balance + " TL");
        return true;
    }
    
    /**
     * Şifre doğrulama
     * Şifre private olduğu için dışarıdan erişilemez,
     * sadece bu metod ile kontrol edilebilir
     */
    public boolean verifyPassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }
    
    /**
     * Şifre değiştirme
     * Güvenlik: Önce eski şifreyi doğrula
     */
    public void changePassword(String oldPassword, String newPassword) {
        if (!verifyPassword(oldPassword)) {
            System.out.println("❌ HATA: Eski şifre yanlış!");
            return;
        }
        
        if (newPassword == null || newPassword.length() < 4) {
            System.out.println("❌ HATA: Şifre en az 4 karakter olmalıdır!");
            return;
        }
        
        this.password = newPassword;
        System.out.println("✓ Şifre başarıyla değiştirildi!");
    }
    
    /**
     * Hesap özeti göster
     */
    public void displayAccountInfo() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("  💳 HESAP BİLGİLERİ");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("Hesap No   : " + accountNumber);
        System.out.println("Ad Soyad   : " + accountHolder);
        System.out.println("Bakiye     : " + balance + " TL");
        System.out.println("Şifre      : ********"); // Şifre GİZLENDİ!
    }
}
