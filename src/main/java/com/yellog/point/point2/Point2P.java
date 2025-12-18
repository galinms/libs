package com.yellog.point.point2;

public class Point2P<T, P> {

    private T x;
    private P y;

    public Point2P(T x, P y) {
        setX0(x);
        setY0(y);
    }

    public Point2P(Point2P<T, P> vec) {
        this(vec.getX(), vec.getY());
    }

    protected T getX0() {
        return x;
    }

    protected void setX0(T x) {
        this.x = x;
    }

    protected P getY0() {
        return y;
    }

    protected void setY0(P y) {
        this.y = y;
    }

    public T getX() {
        return getX0();
    }

    public Point2P<T, P> setX(T x) {
        setX0(x);
        return this;
    }

    public Point2P<T, P> setX(Point2P<T, P> vec) {
        return setX(vec.getX());
    }

    public P getY() {
        return getY0();
    }

    public Point2P<T, P> setY(P y) {
        setY0(y);
        return this;
    }

    public Point2P<T, P> setY(Point2P<T, P> vec) {
        return setY(vec.getY());
    }

    public Point2P<T, P> set(T x, P y) {
        return setX(x).setY(y);
    }

    public Point2P<T, P> set(Point2P<T, P> vec) {
        return setX(vec).setY(vec);
    }

    public boolean equalsX(T x) {
        return this.getX() == x;
    }

    public boolean equalsY(P y) {
        return this.getY() == y;
    }

    public boolean equalsX(Point2P<T, P> vec) {
        return vec.equalsX(getX());
    }

    public boolean equalsY(Point2P<T, P> vec) {
        return vec.equalsY(getY());
    }

    public boolean equals(T x, P y) {
        return equalsX(x) && equalsY(y);
    }

    public boolean equals(Point2P<T, P> vec) {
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
