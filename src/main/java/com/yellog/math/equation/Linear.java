package com.yellog.math.equation;

import com.yellog.point.point2.Point2D;
import com.yellog.point.point2.Point2I;

public class Linear {

    private final Point2D point = Point2D.point0(), vector = Point2D.point0();

    public Linear(Point2D point, Point2D vector) {
        this.point.set(point);
        this.vector.set(vector);
    }

    public Linear(Point2I point1, Point2I point2) {
        this.point.set((double) point1.getX(), (double) point1.getY());
        this.vector.set((double) point1.getX() - point2.getX(), (double) point1.getY() - point2.getY());
    }

    public double getDistance(Point2I point) {
        if (vector.getX() == 0) return point.getX() - this.point.getX();
        return point.getY() - (point.getX() - this.point.getX())*vector.getY()/vector.getX() - this.point.getY();
    }

}
