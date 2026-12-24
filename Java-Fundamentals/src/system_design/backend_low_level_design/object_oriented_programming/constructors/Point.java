package oops_concepts.constructors;

public class Point {
    int x;
    int y;

    // Add a constructor with two parameters to initialize the x and y coordinates of the point
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Add a copy constructor to create a new Point object as a copy of an existing Point object
    public Point(Point other) {
        this(other.x, other.y); // Calls the two-parameter constructor to initialize the new object with values from 'other'
//        this.x = other.x;
//        this.y = other.y;
    }
}
