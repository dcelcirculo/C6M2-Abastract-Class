public abstract class Shape {
    private String color;

    public Shape(String color) {
        this.color = color;
    }

    public String getColor() {
        return this.color;
    }

    // Abstract methods: Must be implemented by concrete subclasses
    public abstract double calculateArea();

    public abstract double calculatePerimeter();
}
