package com.yellog.matrix.matrix2;

import com.yellog.vector.vector2.Vector2;

public abstract class Matrix2 <T> {
	
	private final Vector2<T> x;
	private final Vector2<T> y;
	
	public Matrix2(Vector2<T> x, Vector2<T> y) {
		this.x = new Vector2<>(x);
		this.y = new Vector2<>(y);
	}
	
	public Vector2<T> getX() {
		return new Vector2<>(x);
	}
	
	public Vector2<T> getY() {
		return new Vector2<>(y);
	}
	
	public abstract Vector2<T> apply(Vector2<T> v);
	
}
