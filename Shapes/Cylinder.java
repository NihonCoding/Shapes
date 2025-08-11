package Shapes;

public class Cylinder extends Shape {
	private double radius;
	private double height;
	
	//Create constructor 
	public Cylinder(double radius, double height) {
		this.radius = radius;
		this.height = height;
	}
	
	//Establish unique surface_area formula
	@Override
	public double surface_area() {
		return (2 * Math.PI * radius * height) + (2 * Math.PI * radius * radius);
	}

	//Establish unique volume formula
	@Override
	public double volume() {
		return Math.PI * radius * radius * height;
	}

	//Establish relevant display information for cylinder object
	@Override
	public String toString() {
		return "Cylinder: Radius = " + radius + ", Height = " + height + ", Surface Area = " + surface_area() + ", Volume = " + volume();
	}
}
