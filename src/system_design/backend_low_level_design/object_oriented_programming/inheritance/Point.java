package oops_concepts.inheritance;

public class Point {
    protected int x;
    protected int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void display(){
        IO.println("[" + x + ", " + y + "]");
    }
}

