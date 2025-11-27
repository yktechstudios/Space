package OOP.Inheritance;

/**
 * MATHTEACHER - Teacher Sınıfından Türer (Single Inheritance)
 * 
 * KALITIM İLE KAZANILANLAR:
 * ✓ Teacher'daki tüm public/protected field'lar
 * ✓ Teacher'daki tüm public/protected metodlar
 * ✓ Kodun yeniden kullanılması (code reuse)
 * 
 * EKLENEBİLECEKLER:
 * ✓ Kendi özel field'ları (mainSubject vb.)
 * ✓ Kendi özel metodları (solveMathProblem vb.)
 * ✓ Üst sınıf metodlarını override etme
 */
public class MathTeacher extends Teacher {
    
    // ═══════════════════════════════════════════════
    // MATEMATİK ÖĞRETMENİNE ÖZEL ÖZELLİKLER
    // ═══════════════════════════════════════════════
    
    private String mainSubject;      // Ana konu (Cebir, Geometri vb.)
    private int yearsOfExperience;   // Deneyim yılı
    private boolean hasPhd;          // Doktora derecesi var mı?
    
    // ═══════════════════════════════════════════════
    // CONSTRUCTOR
    // ═══════════════════════════════════════════════
    
    public MathTeacher() {
        // super() otomatik çağrılır (üst sınıfın default constructor'ı)
        this.mainSubject = "Mathematics";
        System.out.println("✓ MathTeacher constructor çağrıldı");
    }
    
    public MathTeacher(String name, int employeeId, double salary, String mainSubject, int experience) {
        // Üst sınıfın parametreli constructor'ını açıkça çağır
        super(name, employeeId, salary);
        
        this.mainSubject = mainSubject;
        this.yearsOfExperience = experience;
        this.designation = "Math Teacher";  // Üst sınıftan gelen field'ı değiştirdik
        
        System.out.println("✓ MathTeacher parametreli constructor çağrıldı");
    }
    
    // ═══════════════════════════════════════════════
    // ÜST SINIF METODUNU OVERRİDE ETME
    // ═══════════════════════════════════════════════
    
    /**
     * does() metodunu override ettik
     * Matematik öğretmenine özel davranış
     */
    @Override
    public void does() {
        // Üst sınıfın metodunu çağırabiliriz
        // super.does();
        
        // Veya tamamen yeni bir davranış yazabiliriz
        System.out.println(name + " matematik dersi veriyor 🔢");
        System.out.println("Konu: " + mainSubject);
    }
    
    /**
     * displayInfo() metodunu override ettik
     * Ekstra bilgiler ekliyoruz
     */
    @Override
    public void displayInfo() {
        // Üst sınıfın metodunu çağır
        super.displayInfo();
        
        // Ekstra bilgiler ekle
        System.out.println("Ana Konu   : " + mainSubject);
        System.out.println("Deneyim    : " + yearsOfExperience + " yıl");
        System.out.println("Doktora    : " + (hasPhd ? "Evet ✓" : "Hayır ✗"));
    }
    
    // ═══════════════════════════════════════════════
    // MATEMATİK ÖĞRETMENİNE ÖZEL YENİ METODLAR
    // ═══════════════════════════════════════════════
    
    /**
     * Matematik problemi çözme (yeni metod)
     */
    public void solveMathProblem(String problem) {
        System.out.println("\n📐 " + name + " şu problemi çözüyor:");
        System.out.println("Problem: " + problem);
        System.out.println("Çözüm gösteriliyor...");
    }
    
    /**
     * Sınav hazırlama (yeni metod)
     */
    public void prepareExam(String topic) {
        System.out.println("\n📋 " + name + " sınav hazırlıyor:");
        System.out.println("Konu: " + topic);
        System.out.println("Soru sayısı: 20");
    }
    
    /**
     * Formül öğretme (yeni metod)
     */
    public void teachFormula(String formula) {
        System.out.println("\n🔣 " + name + " formül öğretiyor:");
        System.out.println("Formül: " + formula);
    }
    
    // ═══════════════════════════════════════════════
    // GETTER ve SETTER
    // ═══════════════════════════════════════════════
    
    public String getMainSubject() {
        return mainSubject;
    }
    
    public void setMainSubject(String mainSubject) {
        this.mainSubject = mainSubject;
    }
    
    public int getYearsOfExperience() {
        return yearsOfExperience;
    }
    
    public void setYearsOfExperience(int yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }
    
    public boolean isHasPhd() {
        return hasPhd;
    }
    
    public void setHasPhd(boolean hasPhd) {
        this.hasPhd = hasPhd;
    }
}
