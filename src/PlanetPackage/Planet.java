package PlanetPackage;

public class Planet {

    private String name;
    private Double radius;
    private Double density;
    private float waterRatio;

    private Color color;
    
    private Star star;

    //private Planet() {}

    public Planet(String name, Color color, Star start) {
        this.name = name;
        this.color = color;
        this.star = start; 
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getRadius() {
        return radius;
    }

    public void setRadius(Double radius) {
        this.radius = radius;
    }

    public Double getDensity() {
        return density;
    }

    public void setDensity(Double density) {
        this.density = density;
    }

    public float getWaterRatio() {
        return waterRatio;
    }

    public void setWaterRatio(float waterRatio) {
        this.waterRatio = waterRatio;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public Star getStar() {
        return star;
    }

    public void setStar(Star star) {
        this.star = star;
    }

    
    public void rotate(Star star) {
        if (this.star.getName().equals(star.getName())) {
            System.out.println("Earth takes 365 days to complete one rotation around the Sun.");
        }
        else if (star == null) {
            System.out.println("This planet is not orbiting any star.");
        }

        else {
            System.out.println("This planet is orbiting another star.");
        }
        

    }
       

}
