package com.activemesa.solid.lsp;

/// # ***Liskov Substitution Principle (LSP)***
/// ***Interfaces should be a coherent logical unit that serves a specific***
/// ***purposes and subclasses can implement fully***
class Rectangle {
    protected int width;
    protected int height;

    public Rectangle() {
    }

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getArea() {
        return width * height;
    }

    public boolean isSquare() {
        return width == height;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    @Override
    public String toString() {
        return "Rectangle{" +
                "width=" + width +
                ", height=" + height +
                '}';
    }
}

class Square extends Rectangle {

    public Square() {
    }

    public Square(int size) {
        width = height = size;
    }

    /// ***From here we are violating LSP!***
    public void setWidth(int width) {
        super.setWidth(width);
        super.setHeight(width);
    }

    public void setHeight(int height) {
        super.setWidth(height);
        super.setHeight(height);
    }
}

/// ***Factory Design Pattern Example***
class RectangleFactory {

    public static Rectangle newSquare(int side) {
        return new Rectangle(side, side);
    }

    public static Rectangle newRectangle(int width, int hight) {
        return new Rectangle(width, hight);
    }
}

class LSPDemo {

    static void main(String[] args) {
        Rectangle rc = new Rectangle(2, 3);
        useIt(rc);

        Rectangle sq = new Square();
        sq.setHeight(5);
        sq.setWidth(10);
        useIt(sq);
    }

    static void useIt(Rectangle r) {
        int width = r.getWidth();
        r.setHeight(10);

        // area = width x 10
        System.out.println("Expected area of " + (width * 10) + ", got " + r.getArea());
    }
}

