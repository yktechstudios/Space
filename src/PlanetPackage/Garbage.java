package PlanetPackage;

public class Garbage {
    private String name;
    private Planet planet;
    private Type type;
    enum Type {
        LOW_ORBIT, HIGH_ORBIT, GEOSTATIONARY
    }

    public Garbage(String name, Planet planet, Type type) {
        this.name = name;
        this.planet = planet;
        this.type = type;
    }

}
