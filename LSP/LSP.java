class LSP implements Shape{
    public static void main(String[] args){
        Shape rectangle = new Rectangle();
        Shape square = new Square();
        
    }
}

public interface Shape{
    double getArea();
    double getPerimeter();
}

public class Rectangle implements Shape{
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getArea(){
        return width * height;
    }

    public double getPerimeter(){
        return 2 * (width + height);
    }
}

public class Square implements Shape{
    private double side;

    public Rectangle(double side) {
        this.side = side;
    }

    public double getArea(){
        return side * side;
    }

    public double getPerimeter(){
        return 4 * side;
    }
}