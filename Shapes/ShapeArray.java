package Shapes;

public class ShapeArray {

	public static void main(String[] args) {

		//Instantiate shape objects: sphere, cylinder, cone
		Sphere sphere = new Sphere(10.0);
		Cylinder cylinder = new Cylinder(12.0, 24.0);
		Cone cone = new Cone(14.0, 7.0);
		
		//Create array to store shapes
		Shape[]	shapeArray = {sphere, cylinder, cone};
		
		//Iterate over array to display stored objects
		for (Shape shape : shapeArray) {
			System.out.println(shape.toString());
		}
	}
}
