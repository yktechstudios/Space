package PlanetPackage;

public class Star {
    private String name;
    private float radius;
    private String type;
    private Color color;
    private Type starType;
    enum Type {
    TERRESTRIAL, GAS_GIANT, ICE_GIANT, DWARF
}
   

    public Star(String name, float radius, String type, Color color, Type starType) {
        this.name = name;
        this.radius = radius;
        this.type = type;
        this.color = color;
        this.starType = starType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getRadius() {
        return radius;
    }

    public void setRadius(float radius) {
        this.radius = radius;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public Type getStarType() {
        return starType;
    }

    public void setStarType(Type starType) {
        this.starType = starType;
    }

    

}
