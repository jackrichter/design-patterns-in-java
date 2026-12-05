package com.activemesa.solid.ocp.example2;

import java.util.List;

/// # ***Open/Close Principle (OCP)***
interface Shape {
    public abstract double area();
}

class Rectangle implements Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }
}

class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

public class AreaCalculator {
    public double calcArea(Shape shape) {
        return shape.area();
    }

    public double calcTotalArea(List<Shape> shapes) {
        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.area();
        }
        return totalArea;
    }

    static void main(String[] args) {
        AreaCalculator calculator = new AreaCalculator();
        Rectangle rectangle = new Rectangle(5, 10);
        Circle circle = new Circle(7);

        double rectangleArea = calculator.calcArea(rectangle);
        double circleArea = calculator.calcArea(circle);

        System.out.println("Rectangle area: " + rectangleArea);
        System.out.println("Circle area: " + circleArea);
        System.out.println("Shapes total area: " + calculator.calcTotalArea(List.of(rectangle, circle)));
    }
}
