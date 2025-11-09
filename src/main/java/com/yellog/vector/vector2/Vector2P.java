package com.yellog.vector.vector2;

public class Vector2P<T, P> {

    private T x;
    private P y;

    public Vector2P(T x, P y) {
        setX0(x);
        setY0(y);
    }

    public Vector2P(Vector2P<T, P> vec) {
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

    public Vector2P<T, P> setX(T x) {
        setX0(x);
        return this;
    }

    public Vector2P<T, P> setX(Vector2P<T, P> vec) {
        return setX(vec.getX());
    }

    public P getY() {
        return getY0();
    }

    public Vector2P<T, P> setY(P y) {
        setY0(y);
        return this;
    }

    public Vector2P<T, P> setY(Vector2P<T, P> vec) {
        return setY(vec.getY());
    }

    public Vector2P<T, P> set(T x, P y) {
        return setX(x).setY(y);
    }

    public Vector2P<T, P> set(Vector2P<T, P> vec) {
        return setX(vec).setY(vec);
    }

    public boolean equalsX(T x) {
        return this.getX() == x;
    }

    public boolean equalsY(P y) {
        return this.getY() == y;
    }

    public boolean equalsX(Vector2P<T, P> vec) {
        return vec.equalsX(getX());
    }

    public boolean equalsY(Vector2P<T, P> vec) {
        return vec.equalsY(getY());
    }

    public boolean equals(T x, P y) {
        return equalsX(x) && equalsY(y);
    }

    public boolean equals(Vector2P<T, P> vec) {
        return vec.equals(getX(), getY());
    }

    public static Vector2P vector0() {
        return new Vector2P<>(null, null);
    }

    @Override
    public int hashCode() {
        return getX().hashCode() + getY().hashCode();
    }

    @Override
    public String toString() {
        return "Vector2{x = [" + getX().toString() + "]; y = [" + getY().toString() + "]}";
    }
}
