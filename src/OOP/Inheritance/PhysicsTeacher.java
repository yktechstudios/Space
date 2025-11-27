package OOP.Inheritance;

/**
 * PHYSICSTEACHER - Teacher'dan Türer (Hierarchical Inheritance Örneği)
 * 
 * Aynı üst sınıftan (Teacher) birden fazla alt sınıf türeyebilir:
 * Teacher → MathTeacher
 * Teacher → PhysicsTeacher
 * Teacher → ChemistryTeacher
 * 
 * Bu yapıya Hierarchical Inheritance denir.
 */
public class PhysicsTeacher extends Teacher {
    
    private String specialization;  // Uzmanlık alanı (Kuantum, Optik vb.)
    private boolean hasLabAccess;   // Laboratuvar erişimi var mı?
    
    public PhysicsTeacher() {
        super();
        this.designation = "Physics Teacher";
        System.out.println("✓ PhysicsTeacher constructor çağrıldı");
    }
    
    public PhysicsTeacher(String name, int employeeId, double salary, String specialization) {
        super(name, employeeId, salary);
        this.designation = "Physics Teacher";
        this.specialization = specialization;
        this.hasLabAccess = true;
        System.out.println("✓ PhysicsTeacher parametreli constructor çağrıldı");
    }
    
    @Override
    public void does() {
        System.out.println(name + " fizik dersi veriyor ⚛️");
        System.out.println("Uzmanlık: " + specialization);
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Uzmanlık   : " + specialization);
        System.out.println("Lab Erişim : " + (hasLabAccess ? "Evet ✓" : "Hayır ✗"));
    }
    
    // Fizik öğretmenine özel metodlar
    
    public void conductExperiment(String experimentName) {
        if (hasLabAccess) {
            System.out.println("\n🔬 " + name + " deney yapıyor:");
            System.out.println("Deney: " + experimentName);
        } else {
            System.out.println("❌ Laboratuvar erişimi yok!");
        }
    }
    
    public void explainConcept(String concept) {
        System.out.println("\n💡 " + name + " kavram anlatıyor:");
        System.out.println("Kavram: " + concept);
    }
    
    public String getSpecialization() {
        return specialization;
    }
    
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
    
    public boolean isHasLabAccess() {
        return hasLabAccess;
    }
    
    public void setHasLabAccess(boolean hasLabAccess) {
        this.hasLabAccess = hasLabAccess;
    }
}
