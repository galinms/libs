package com.yellog.vector.vector2;

public class Vector2<T> {

    private T x;
    private T y;

    public Vector2(T x, T y) {
        setX0(x);
        setY0(y);
    }

    public Vector2(Vector2<T> vec) {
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

    public Vector2<T> setX(T x) {
        setX0(x);
        return this;
    }

    public Vector2<T> setX(Vector2<T> vec) {
        return setX(vec.getX());
    }

    public T getY() {
        return getY0();
    }

    public Vector2<T> setY(T y) {
        setY0(y);
        return this;
    }

    public Vector2<T> setY(Vector2<T> vec) {
        return setY(vec.getY());
    }

    public Vector2<T> set(T x, T y) {
        return setX(x).setY(y);
    }

    public Vector2<T> set(Vector2<T> vec) {
        return setX(vec).setY(vec);
    }

    public boolean equalsX(T x) {
        return this.getX() == x;
    }

    public boolean equalsY(T y) {
        return this.getY() == y;
    }

    public boolean equalsX(Vector2<T> vec) {
        return vec.equalsX(getX());
    }

    public boolean equalsY(Vector2<T> vec) {
        return vec.equalsY(getY());
    }

    public boolean equals(T x, T y) {
        return equalsX(x) && equalsY(y);
    }

    public boolean equals(Vector2<T> vec) {
        return vec.equals(getX(), getY());
    }

    public static Vector2 vector0() {
        return new Vector2<>(null, null);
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
