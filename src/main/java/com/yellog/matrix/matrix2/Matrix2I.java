package com.yellog.matrix.matrix2;

import com.yellog.point.point2.Point2;

public class Matrix2I extends Matrix2<Integer> {
	
	public Matrix2I(Point2<Integer> x, Point2<Integer> y) {
		super(x, y);
	}
	
	@Override
	public Point2<Integer> apply(Point2<Integer> v) {
		return new Point2<>(v.getX()*getX().getX() + v.getY()*getY().getX(), v.getX()*getX().getY() + v.getY()*getY().getY());
	}
}
