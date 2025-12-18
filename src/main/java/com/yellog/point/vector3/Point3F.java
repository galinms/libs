package com.yellog.point.vector3;

public class Point3F extends Point3<Float> implements Comparable<Point3F> {
	
	public Point3F(float x, float y, float z) {
		super(x, y, z);
	}
	
	public Point3F(Point3<Float> vec) {
		super(vec);
	}
	
	public Point3F addX(float x) {
		setX(getX() + x);
		return this;
	}
	
	public Point3F addY(float y) {
		setY(getY() + y);
		return this;
	}
	
	public Point3F addZ(float z) {
		setZ(getZ() + z);
		return this;
	}
	
	public Point3F add(float x, float y, float z) {
		return addX(x).addY(y).addZ(z);
	}
	
	public Point3F addX(Point3F vec) {
		return addX(vec.getX());
	}
	
	public Point3F addY(Point3F vec) {
		return addY(vec.getY());
	}
	
	public Point3F addZ(Point3F vec) {
		return addZ(vec.getZ());
	}
	
	public Point3F add(Point3F vec) {
		return addX(vec).addY(vec).addZ(vec);
	}
	
	public Point3F subX(float x) {
		setX(getX() - x);
		return this;
	}
	
	public Point3F subY(float y) {
		setY(getY() - y);
		return this;
	}
	
	public Point3F subZ(float z) {
		setZ(getZ() - z);
		return this;
	}
	
	public Point3F sub(float x, float y, float z) {
		return subX(x).subY(y).subZ(z);
	}
	
	public Point3F subX(Point3F vec) {
		return subX(vec.getX());
	}
	
	public Point3F subY(Point3F vec) {
		return subY(vec.getY());
	}
	
	public Point3F subZ(Point3F vec) {
		return subZ(vec.getZ());
	}
	
	public Point3F sub(Point3F vec) {
		return subX(vec).subY(vec).subZ(vec);
	}
	
	public Point3F mulX(float x) {
		setX(getX()*x);
		return this;
	}
	
	public Point3F mulY(float y) {
		setY(getY()*y);
		return this;
	}
	
	public Point3F mulZ(float z) {
		setZ(getZ()*z);
		return this;
	}
	
	public Point3F mul(float x, float y, float z) {
		return mulX(x).mulY(y).mulZ(z);
	}
	
	public Point3F mulX(Point3F vec) {
		return mulX(vec.getX());
	}
	
	public Point3F mulY(Point3F vec) {
		return mulY(vec.getY());
	}
	
	public Point3F mulZ(Point3F vec) {
		return mulZ(vec.getZ());
	}
	
	public Point3F mul(Point3F vec) {
		return mulX(vec).mulY(vec).mulZ(vec);
	}
	
	public boolean moreX(float x) {
		return getX() < x;
	}
	
	public boolean moreY(float y) {
		return getY() < y;
	}
	
	public boolean moreZ(float z) {
		return getZ() < z;
	}
	
	public boolean more(float x, float y, float z) {
		return moreX(x) && moreY(y) && moreZ(z);
	}
	
	public boolean moreX(Point3F vec) {
		return moreX(vec.getX());
	}
	
	public boolean moreY(Point3F vec) {
		return moreY(vec.getY());
	}
	
	public boolean moreZ(Point3F vec) {
		return moreZ(vec.getZ());
	}
	
	public boolean more(Point3F vec) {
		return moreX(vec) && moreY(vec) && moreZ(vec);
	}
	
	public boolean lessX(float x) {
		return getX() > x;
	}
	
	public boolean lessY(float y) {
		return getY() > y;
	}
	
	public boolean lessZ(float z) {
		return getZ() > z;
	}
	
	public boolean less(float x, float y, float z) {
		return lessX(x) && lessY(y) && lessZ(z);
	}
	
	public boolean lessX(Point3F vec) {
		return lessX(vec.getX());
	}
	
	public boolean lessY(Point3F vec) {
		return lessY(vec.getY());
	}
	
	public boolean lessZ(Point3F vec) {
		return lessZ(vec.getZ());
	}
	
	public boolean less(Point3F vec) {
		return lessX(vec) && lessY(vec) && lessZ(vec);
	}
	
	public float compareX(float x) {
		return Math.abs(x - getX());
	}
	
	public float compareY(float y) {
		return Math.abs(y - getY());
	}
	
	public float compareZ(float z) {
		return Math.abs(z - getZ());
	}
	
	public Point3F compare(float x, float y, float z) {
		return new Point3F(compareX(x), compareY(y), compareZ(z));
	}
	
	public float compareX(Point3F vec) {
		return compareX(vec.getX());
	}
	
	public float compareY(Point3F vec) {
		return compareY(vec.getY());
	}
	
	public float compareZ(Point3F vec) {
		return compareZ(vec.getZ());
	}
	
	public Point3F compare(Point3F vec) {
		return new Point3F(compareX(vec), compareY(vec), compareZ(vec));
	}
	
	@Override
	public int compareTo(Point3F vec) {
		var v = compare(vec);
		return (int) (v.getX() + v.getY() + v.getZ());
	}

    public static Point3F point0() {
        return new Point3F(0, 0, 0);
    }
	
	@Override
	public String toString() {
		return "Point3F{x = [" + getX() + "]; y = [" + getY() + "]; z = [" + getZ() + "]}";
	}
	
}
