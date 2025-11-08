package com.yellog.vector.vector2;

public class Vector2D extends Vector2<Double> implements Comparable<Vector2D> {
	
	public static final Vector2D vector0 = new Vector2D(0d, 0d);
	
	public Vector2D(double x, double y) {
		super(x, y);
	}
	
	public Vector2D(Vector2<Double> vec) {
		super(vec);
	}
	
	public Vector2D addX(double x) {
		setX(getX() + x);
		return this;
	}
	
	public Vector2D addY(double y) {
		setY(getY() + y);
		return this;
	}
	
	public Vector2D add(double x, double y) {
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
	
	public Vector2D subX(double x) {
		setX(getX() - x);
		return this;
	}
	
	public Vector2D subY(double y) {
		setY(getY() - y);
		return this;
	}
	
	public Vector2D sub(double x, double y) {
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
	
	public boolean moreX(double x) {
		return getX() < x;
	}
	
	public boolean moreY(double y) {
		return getY() < y;
	}
	
	public boolean more(double x, double y) {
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
	
	public boolean lessX(double x) {
		return getX() > x;
	}
	
	public boolean lessY(double y) {
		return getY() > y;
	}
	
	public boolean less(double x, double y) {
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
	
	public double compareX(double x) {
		return Math.abs(x - getX());
	}
	
	public double compareY(double y) {
		return Math.abs(y - getY());
	}
	
	public Vector2D compare(double x, double y) {
		return new Vector2D(compareX(x), compareY(y));
	}
	
	public double compareX(Vector2D vec) {
		return compareX(vec.getX());
	}
	
	public double compareY(Vector2D vec) {
		return compareY(vec.getY());
	}
	
	public Vector2D compare(Vector2D vec) {
		return new Vector2D(compareX(vec), compareY(vec));
	}

    @Override
    public Vector2D vector0() {
        return new Vector2D(0, 0);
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
