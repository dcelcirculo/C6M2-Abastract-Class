// Class that holds an array of abstract class references
public class Drawing {
    private Shape[] shapes; // Drawing HAS Shapes (Composition or Aggregation, depending on creation)

    public Drawing(int maxShapes) {
        // Composition if drawing creates the array
        this.shapes = new Shape[maxShapes];
        System.out.println("Dibujo creado con espacio para " + maxShapes + " figuras.");
    }

    // Method to add a shape (accepts any object that is a Shape)
    public void addShape(int index, Shape shape) {
        if (index >= 0 && index < this.shapes.length) {
            this.shapes[index] = shape;
            System.out.println("Figura agregada al dibujo en posición " + index);
        } else {
            System.out.println("Índice inválido para agregar figura.");
        }
    }

    public void displayAreas() {
        System.out.println("Áreas de las figuras en el dibujo:");
        // Iterate and call calculateArea() polymorphically
        for (int i = 0; i < this.shapes.length; i++) {
            if (this.shapes[i] != null) {
                // The correct calculateArea() method is called based on the actual object type
                // (Circle, etc.)
                System.out.printf("- Área: %.2f%n", this.shapes[i].calculateArea());
            }
        }
    }
}