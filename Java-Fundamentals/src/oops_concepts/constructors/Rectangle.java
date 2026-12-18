package oops_concepts.constructors;

public class Rectangle {
    Point topLeft;
    Point bottomRight;

    // Add a constructor with 4 parameters of type int: topLeftX, topLeftY, bottomRightX, bottomRightY.
    public Rectangle(int topLeftX, int topLeftY, int bottomRightX, int bottomRightY) {
        this.topLeft = new Point(topLeftX, topLeftY);
        this.bottomRight = new Point(bottomRightX, bottomRightY);
    }

    // Add a constructor with 2 parameters of type Point: topLeft, bottomRight.
    public Rectangle(Point topLeft, Point bottomRight) {
        this.topLeft = new Point(topLeft);
        this.bottomRight = new Point(bottomRight);
    }

    // Add a constructor with 1 parameter of type Rectangle and Make sure that Rectangle constructors make deep copies.
    public Rectangle(Rectangle other) {
        this(other.topLeft, other.bottomRight); // Calls the two-parameter constructor to initialize the new object with values from 'other'
        // this.topLeft = new Point(other.topLeft);
        // this.bottomRight = new Point(other.bottomRight);
    }
}