package com.yellog.matrix.matrix2;

import com.yellog.point.point2.Point2;

public abstract class Matrix2 <T> {
	
	private final Point2<T> x;
	private final Point2<T> y;
	
	public Matrix2(Point2<T> x, Point2<T> y) {
		this.x = new Point2<>(x);
		this.y = new Point2<>(y);
	}
	
	public Point2<T> getX() {
		return new Point2<>(x);
	}
	
	public Point2<T> getY() {
		return new Point2<>(y);
	}
	
	public abstract Point2<T> apply(Point2<T> v);
	
}
