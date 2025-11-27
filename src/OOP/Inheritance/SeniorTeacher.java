package OOP.Inheritance;

/**
 * SENIORTEACHER - MathTeacher'dan Türer (Multilevel Inheritance)
 * 
 * ÇOKLU SEVİYELİ KALITIM (Multilevel Inheritance):
 * Teacher → MathTeacher → SeniorTeacher
 * 
 * SeniorTeacher:
 * - Teacher'daki tüm özellikleri alır
 * - MathTeacher'daki tüm özellikleri alır
 * - Kendi özel özelliklerini ekler
 */
public class SeniorTeacher extends MathTeacher {
    
    private int numberOfMentees;     // Mentorluk yaptığı kişi sayısı
    private boolean isDepartmentHead; // Bölüm başkanı mı?
    private String researchArea;      // Araştırma alanı
    
    public SeniorTeacher() {
        super();
        System.out.println("✓ SeniorTeacher constructor çağrıldı");
    }
    
    public SeniorTeacher(String name, int employeeId, double salary, 
                        String mainSubject, int experience, String researchArea) {
        super(name, employeeId, salary, mainSubject, experience);
        this.designation = "Senior Math Teacher";
        this.researchArea = researchArea;
        this.isDepartmentHead = false;
        System.out.println("✓ SeniorTeacher parametreli constructor çağrıldı");
    }
    
    @Override
    public void does() {
        System.out.println(name + " kıdemli matematik öğretmeni olarak çalışıyor 🎓");
        System.out.println("Araştırma alanı: " + researchArea);
        System.out.println("Mentorluk sayısı: " + numberOfMentees);
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();  // MathTeacher'ın displayInfo'sunu çağırır
                              // (Bu da Teacher'ın displayInfo'sunu çağırır)
        System.out.println("Araştırma  : " + researchArea);
        System.out.println("Mentee     : " + numberOfMentees + " kişi");
        System.out.println("Bölüm Bşk. : " + (isDepartmentHead ? "Evet ✓" : "Hayır ✗"));
    }
    
    // SeniorTeacher'a özel metodlar
    
    public void mentorTeacher(String teacherName) {
        System.out.println("\n👨‍🏫 " + name + " mentorluk yapıyor:");
        System.out.println("Mentee: " + teacherName);
        numberOfMentees++;
    }
    
    public void conductResearch() {
        System.out.println("\n🔬 " + name + " araştırma yapıyor:");
        System.out.println("Alan: " + researchArea);
    }
    
    public void attendConference(String conferenceName) {
        System.out.println("\n🎤 " + name + " konferansa katılıyor:");
        System.out.println("Konferans: " + conferenceName);
    }
    
    // Getter ve Setter
    
    public int getNumberOfMentees() {
        return numberOfMentees;
    }
    
    public void setNumberOfMentees(int numberOfMentees) {
        this.numberOfMentees = numberOfMentees;
    }
    
    public boolean isDepartmentHead() {
        return isDepartmentHead;
    }
    
    public void setDepartmentHead(boolean departmentHead) {
        isDepartmentHead = departmentHead;
    }
    
    public String getResearchArea() {
        return researchArea;
    }
    
    public void setResearchArea(String researchArea) {
        this.researchArea = researchArea;
    }
}
