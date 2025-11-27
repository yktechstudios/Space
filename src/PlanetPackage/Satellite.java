package PlanetPackage;

public class Satellite {
    private String name;
    private Planet planet;
    private Purpose purpose;
    private Type type;
    
    enum Type {
        NATURAL, ARTIFICIAL
    }
    enum Purpose {
        COMMUNICATION, NAVIGATION, EARTH_OBSERVATION, SCIENTIFIC_RESEARCH
    }
    

    public Satellite(String name, Planet planet, Purpose purpose) {
        this.name = name;
        this.planet = planet;
        this.purpose = purpose;
    }

}
