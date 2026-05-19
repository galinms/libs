package com.yellog.matrix;

import com.yellog.point.point2.Point2I;

import java.util.ArrayList;
import java.util.List;

public final class MatrixI extends Matrix<Integer> {

    public MatrixI(int m, int n) {
        super(m, n);
    }

    @Override
    protected void init(Point2I size) {
        for (int i = 0; i < size.getX(); i++) {
            List<Integer> list = new ArrayList<>();
            for (int i2 = 0; i2 < size.getY(); i2++) list.add(0);
            content.add(list);
        }
    }

    public int det() {
        if (!size.getX().equals(size.getY())) return -1;
        if (size.getX().equals(1)) return getELement(0, 0);
        if (size.getX().equals(2)) return getELement(0, 0)*getELement(1, 1) - getELement(0, 1)*getELement(1, 0);
        int det = 0;

        for (int m = 0; m < size.getX(); m++) det += (m%2==0 ? 1 : -1) * getSubMatrix(m, 0).det() * getELement(m, 0);

        return det;
    }

    public MatrixI getSubMatrix(int m, int n) {
        MatrixI matrix = new MatrixI(size.getX()-1, size.getY()-1);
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

}
