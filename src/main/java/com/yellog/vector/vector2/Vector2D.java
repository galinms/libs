package com.yellog.vector.vector2;

import com.yellog.vector.vector3.Vector3D;

public class Vector2D extends Vector2<Double> implements Comparable<Vector2D> {
	
	public static final Vector2D vector0 = new Vector2D(0d, 0d);
	
	public Vector2D(Double x, Double y) {
		super(x, y);
	}
	
	public Vector2D(Vector2<Double> vec) {
		super(vec);
	}
	
	public Vector2D addX(Double x) {
		setX(getX() + x);
		return this;
	}
	
	public Vector2D addY(Double y) {
		setY(getY() + y);
		return this;
	}
	
	public Vector2D add(Double x, Double y) {
		return addX(x).addY(y);
	}
	
	public Vector2D addX(Vector2D vec) {
		return addX(vec.getX());
	}
	
	public Vector2D addY(Vector2D vec) {
		return addY(vec.getY());
	}
	
	public Vector2D add(Vector2D vec) {
		return addX(vec).addY(vec);
	}
	
	public Vector2D subX(Double x) {
		setX(getX() - x);
		return this;
	}
	
	public Vector2D subY(Double y) {
		setY(getY() - y);
		return this;
	}
	
	public Vector2D sub(Double x, Double y) {
		return subX(x).subY(y);
	}
	
	public Vector2D subX(Vector2D vec) {
		return subX(vec.getX());
	}
	
	public Vector2D subY(Vector2D vec) {
		return subY(vec.getY());
	}
	
	public Vector2D sub(Vector2D vec) {
		return subX(vec).subY(vec);
	}
	
	public boolean moreX(Double x) {
		return getX() < x;
	}
	
	public boolean moreY(Double y) {
		return getY() < y;
	}
	
	public boolean more(Double x, Double y) {
		return moreX(x) && moreY(y);
	}
	
	public boolean moreX(Vector2D vec) {
		return moreX(vec.getX());
	}
	
	public boolean moreY(Vector2D vec) {
		return moreY(vec.getY());
	}
	
	public boolean more(Vector2D vec) {
		return moreX(vec) && moreY(vec);
	}
	
	public boolean lessX(Double x) {
		return getX() > x;
	}
	
	public boolean lessY(Double y) {
		return getY() > y;
	}
	
	public boolean less(Double x, Double y) {
		return lessX(x) && lessY(y);
	}
	
	public boolean lessX(Vector2D vec) {
		return lessX(vec.getX());
	}
	
	public boolean lessY(Vector2D vec) {
		return lessY(vec.getY());
	}
	
	public boolean less(Vector2D vec) {
		return lessX(vec) && lessY(vec);
	}
	
	public Double compareX(Double x) {
		return Math.abs(x - getX());
	}
	
	public Double compareY(Double y) {
		return Math.abs(y - getY());
	}
	
	public Vector2D compare(Double x, Double y) {
		return new Vector2D(compareX(x), compareY(y));
	}
	
	public Double compareX(Vector2D vec) {
		return compareX(vec.getX());
	}
	
	public Double compareY(Vector2D vec) {
		return compareY(vec.getY());
	}
	
	public Vector2D compare(Vector2D vec) {
		return new Vector2D(compareX(vec), compareY(vec));
	}
	
	@Override
	public int compareTo(Vector2D vec) {
		var v = compare(vec);
		return (int) (v.getX() + v.getY());
	}
	
	@Override
	public String toString() {
		return "Vector2D{x = [" + getX() + "]; y = [" + getY() + "]}";
	}
	
}
