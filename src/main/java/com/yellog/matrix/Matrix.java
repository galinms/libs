package com.yellog.matrix;

import com.yellog.point.point2.Point2I;

import java.util.ArrayList;
import java.util.List;

public class Matrix<T> {

    protected final List<List<T>> content = new ArrayList<>();
    protected final Point2I size;

    public Matrix(int m, int n) {
        this.size = new Point2I(m, n);
        init(size);
    }

    protected void init(Point2I size) {
        for (int i = 0; i < size.getX(); i++) {
            List<T> list = new ArrayList<>();
            for (int i2 = 0; i2 < size.getY(); i2++) list.add(null);
            content.add(list);
        }
    }

    public void setElement(int m, int n, T element) {
        content.get(m).set(n, element);
    }

    public T getELement(int m, int n) {
        return content.get(m).get(n);
    }

    public Matrix<T> getSubMatrix(int m, int n) {
        Matrix<T> matrix = new Matrix<>(size.getX()-1, size.getY()-1);
        for (int x = 0; x < size.getX() - 1; x++) {
            for (int y = 0; y < size.getY() - 1; y++) {
                int x1 = x, y1 = y;
                if (x >= m) x1 += 1;
                if (y >= n) y1 += 1;
                matrix.setElement(x, y, getELement(x1, y1));
            }
        }
        return matrix;
    }

    public Point2I getSize() {
        return new Point2I(size);
    }

    private void isIn(Point2I position) {
        if (!isInSize(position)) throw new IllegalArgumentException(position + " >= " + size);
    }

    public boolean isInSize(Point2I position) {
        return position.moreA(size);
    }

    @Override
    public String toString() {
        return "Matrix{" +
                "content=" + content +
                '}';
    }
}
