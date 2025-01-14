package com.yellog.vector.vector2;

public class Vector2D implements Comparable<Vector2D> {

    private double x;
    private double y;

    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Vector2D(Vector2D vec) {
        this(vec.getX(), vec.getY());
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public Vector2D setX(double x) {
        this.x = x;
        return this;
    }

    public Vector2D setY(double y) {
        this.y = y;
        return this;
    }

    public Vector2D set(double x, double y) {
        return setX(x).setY(y);
    }

    public Vector2D setX(Vector2D vec) {
        return setX(vec.getX());
    }

    public Vector2D setY(Vector2D vec) {
        return setY(vec.getY());
    }

    public Vector2D set(Vector2D vec) {
        return setX(vec).setY(vec);
    }

    public Vector2D addX(double x) {
        return setX(getX() + x);
    }

    public Vector2D addY(double y) {
        return setY(getY() + y);
    }

    public Vector2D add(double x, double y) {
        return addX(x).addY(y);
    }

    public Vector2D addX(Vector2D vec) {
        return addX(vec.getX());
    }

    public Vector2D addY(Vector2D vec) {
        return addY(vec.getY());
    }

    public Vector2D add(Vector2D vec) {
        return addX(vec).addY(vec);
    }



    @Override
    public int compareTo(Vector2D o) {
        return 0;
    }
}
