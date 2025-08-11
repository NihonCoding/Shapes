package Shapes;

public class Cone extends Shape {
	private double radius;
    private double height;
	
    //Create constructor 
    public Cone(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

  //Establish unique surface_area formula
	@Override
	public double surface_area() {
		double slopeHeight = Math.sqrt(radius * radius + height * height);
        return Math.PI * radius * (radius + slopeHeight);
	}

	//Establish unique volume formula
	@Override
	public double volume() {
		return (1.0 / 3.0) * Math.PI * radius * radius * height;
	}

	//Establish relevant display information for cone object
	@Override
    public String toString() {
        return "Cone: Radius = " + radius + ", Height = " + height + ", Surface Area = " + surface_area() + ", Volume = " + volume();
    }
}
