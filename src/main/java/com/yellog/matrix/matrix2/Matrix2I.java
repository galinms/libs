package com.yellog.matrix.matrix2;

import com.yellog.vector.vector2.Vector2;

public class Matrix2I extends Matrix2<Integer> {
	
	public Matrix2I(Vector2<Integer> x, Vector2<Integer> y) {
		super(x, y);
	}
	
	@Override
	public Vector2<Integer> apply(Vector2<Integer> v) {
		return new Vector2<>(v.getX()*getX().getX() + v.getY()*getY().getX(), v.getX()*getX().getY() + v.getY()*getY().getY());
	}
}
