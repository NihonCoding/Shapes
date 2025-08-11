package Shapes;

public class Sphere extends Shape {
	private double radius;
	
	//Create constructor 
	public Sphere(double radius) {
		this.radius = radius;
	}
	
	//Establish unique surface_area formula
	@Override
	public double surface_area() {
		return 4 * Math.PI * radius * radius;
	}

	//Establish unique volume formula
	@Override
	public double volume() {
		return (4.0/3.0) * Math.PI * radius * radius * radius;
	}

	//Establish relevant display information for sphere object
	@Override
	public String toString() {
		return "Sphere: Radius = " + radius + ", Surgace Area = " + surface_area() + ", Volume = " + volume();
	}
}
