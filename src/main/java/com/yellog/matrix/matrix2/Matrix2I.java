package com.yellog.matrix.matrix2;

import com.yellog.vector.vector2.Vector2;
import com.yellog.vector.vector2.Vector2I;

public class Matrix2I extends Matrix2<Integer> {
	
	public Matrix2I(Vector2<Integer> x, Vector2<Integer> y) {
		super(x, y);
	}
	
	public static void main(String[] args) {
		Matrix2I m = new Matrix2I(new Vector2I(0, 1), new Vector2I(-1, 0));
		System.out.println(m.apply(new Vector2I(1, 2)));
	}
	
	@Override
	public Vector2<Integer> apply(Vector2<Integer> v) {
		return new Vector2<>(v.getX()*getX().getX() + v.getY()*getY().getX(), v.getX()*getX().getY() + v.getY()*getY().getY());
	}
}
