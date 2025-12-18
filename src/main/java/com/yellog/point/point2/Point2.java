package com.yellog.point.point2;

public class Point2<T> {

    private T x;
    private T y;

    public Point2(T x, T y) {
        setX0(x);
        setY0(y);
    }

    public Point2(Point2<T> vec) {
        this(vec.getX(), vec.getY());
    }

    protected T getX0() {
        return x;
    }

    protected void setX0(T x) {
        this.x = x;
    }

    protected T getY0() {
        return y;
    }

    protected void setY0(T y) {
        this.y = y;
    }

    public T getX() {
        return getX0();
    }

    public Point2<T> setX(T x) {
        setX0(x);
        return this;
    }

    public Point2<T> setX(Point2<T> vec) {
        return setX(vec.getX());
    }

    public T getY() {
        return getY0();
    }

    public Point2<T> setY(T y) {
        setY0(y);
        return this;
    }

    public Point2<T> setY(Point2<T> vec) {
        return setY(vec.getY());
    }

    public Point2<T> set(T x, T y) {
        return setX(x).setY(y);
    }

    public Point2<T> set(Point2<T> vec) {
        return setX(vec).setY(vec);
    }

    public boolean equalsX(T x) {
        return this.getX() == x;
    }

    public boolean equalsY(T y) {
        return this.getY() == y;
    }

    public boolean equalsX(Point2<T> vec) {
        return vec.equalsX(getX());
    }

    public boolean equalsY(Point2<T> vec) {
        return vec.equalsY(getY());
    }

    public boolean equals(T x, T y) {
        return equalsX(x) && equalsY(y);
    }

    public boolean equals(Point2<T> vec) {
        return vec.equals(getX(), getY());
    }

    @Override
    public int hashCode() {
        return getX().hashCode() + getY().hashCode();
    }

    @Override
    public String toString() {
        return "Point2{x = [" + getX().toString() + "]; y = [" + getY().toString() + "]}";
    }
}
