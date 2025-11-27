package OOP.Inheritance;

/**
 * INHERITANCE (KALITIM) - Temel Kavramlar:
 * 
 * TANIM:
 * Bir sınıfın (alt sınıf/child class) başka bir sınıftan (üst sınıf/parent class)
 * özelliklerini ve metodlarını miras almasıdır.
 * 
 * ANAHTAR KELİME: extends
 * 
 * KALITIM TÜRLERİ:
 * 1. Single Inheritance    : Bir sınıf tek bir sınıftan türer
 * 2. Multilevel Inheritance: A → B → C şeklinde zincir
 * 3. Hierarchical         : Bir üst sınıftan birden fazla alt sınıf
 * 
 * JAVA'DA ÇOKLU KALITIM YOK!
 * - Bir sınıf sadece bir sınıftan extends yapabilir
 * - Ama birden fazla interface implement edebilir
 * 
 * ÜST SINIF (Parent/Super Class):
 * - Ortak özellikleri ve metodları tanımlar
 * - Daha genel (general) davranışları içerir
 * 
 * ALT SINIF (Child/Sub Class):
 * - Üst sınıfın tüm public/protected üyelerini miras alır
 * - Kendi özel özelliklerini ekleyebilir
 * - Üst sınıf metodlarını override edebilir
 */
public class Teacher {
    
    // ═══════════════════════════════════════════════
    // ORTAK ÖZELLİKLER (Tüm öğretmenler için)
    // ═══════════════════════════════════════════════
    
    // protected: Alt sınıflar erişebilir
    protected String name;
    protected int employeeId;
    protected String designation;  // Unvan
    protected String college;      // Okul adı
    protected double salary;
    
    // ═══════════════════════════════════════════════
    // CONSTRUCTOR
    // ═══════════════════════════════════════════════
    
    public Teacher() {
        this.designation = "Teacher";
        this.college = "Beginnersbook University";
        System.out.println("✓ Teacher constructor çağrıldı");
    }
    
    public Teacher(String name, int employeeId, double salary) {
        this();  // Default constructor'ı çağır
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
        System.out.println("✓ Parametreli Teacher constructor çağrıldı: " + name);
    }
    
    // ═══════════════════════════════════════════════
    // ORTAK METODLAR (Tüm öğretmenler için)
    // ═══════════════════════════════════════════════
    
    /**
     * Öğretmenin yaptığı iş
     * Alt sınıflar bu metodu override edebilir
     */
    public void does() {
        System.out.println(name + " öğretmenlik yapıyor (genel)");
    }
    
    /**
     * Maaş bilgisi gösterme
     */
    public void displaySalary() {
        System.out.println("Maaş: " + salary + " TL");
    }
    
    /**
     * Öğretmen bilgilerini gösterme
     */
    public void displayInfo() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("  👨‍🏫 ÖĞRETMEN BİLGİLERİ");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("Ad Soyad   : " + name);
        System.out.println("Sicil No   : " + employeeId);
        System.out.println("Unvan      : " + designation);
        System.out.println("Okul       : " + college);
        System.out.println("Maaş       : " + salary + " TL");
    }
    
    /**
     * Öğretmenin sınıfa girişi
     */
    public void enterClassroom() {
        System.out.println(name + " sınıfa girdi 🚪");
    }
    
    /**
     * Ödev verme
     */
    public void giveHomework() {
        System.out.println(name + " ödev verdi 📝");
    }
    
    // ═══════════════════════════════════════════════
    // GETTER ve SETTER METODLARI
    // ═══════════════════════════════════════════════
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getEmployeeId() {
        return employeeId;
    }
    
    public String getDesignation() {
        return designation;
    }
    
    public String getCollege() {
        return college;
    }
    
    public void setCollege(String college) {
        this.college = college;
    }
    
    public double getSalary() {
        return salary;
    }
    
    public void setSalary(double salary) {
        this.salary = salary;
    }
}
