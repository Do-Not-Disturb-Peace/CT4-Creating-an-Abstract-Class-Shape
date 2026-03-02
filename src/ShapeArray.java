public class ShapeArray {
    public static void main(String[] args) {

        Shape[] shapeArray = {
                new Sphere(10),
                new Cylinder(4, 12),
                new Cone(6, 9)
        };

        for (Shape s : shapeArray) {
            System.out.println(s);
        }
    }
}
