package com.yellog.point.vector3;

public class Point3I extends Point3<Integer> implements Comparable<Point3I> {
	
	public Point3I(int x, int y, int z) {
		super(x, y, z);
	}
	
	public Point3I(Point3<Integer> vec) {
		super(vec);
	}
	
	public Point3I addX(int x) {
		setX(getX() + x);
		return this;
	}
	
	public Point3I addY(int y) {
		setY(getY() + y);
		return this;
	}
	
	public Point3I addZ(int z) {
		setZ(getZ() + z);
		return this;
	}
	
	public Point3I add(int x, int y, int z) {
		return addX(x).addY(y).addZ(z);
	}
	
	public Point3I addX(Point3I vec) {
		return addX(vec.getX());
	}
	
	public Point3I addY(Point3I vec) {
		return addY(vec.getY());
	}
	
	public Point3I addZ(Point3I vec) {
		return addZ(vec.getZ());
	}
	
	public Point3I add(Point3I vec) {
		return addX(vec).addY(vec).addZ(vec);
	}
	
	public Point3I subX(int x) {
		setX(getX() - x);
		return this;
	}
	
	public Point3I subY(int y) {
		setY(getY() - y);
		return this;
	}
	
	public Point3I subZ(int z) {
		setZ(getZ() - z);
		return this;
	}
	
	public Point3I sub(int x, int y, int z) {
		return subX(x).subY(y).subZ(z);
	}
	
	public Point3I subX(Point3I vec) {
		return subX(vec.getX());
	}
	
	public Point3I subY(Point3I vec) {
		return subY(vec.getY());
	}
	
	public Point3I subZ(Point3I vec) {
		return subZ(vec.getZ());
	}
	
	public Point3I sub(Point3I vec) {
		return subX(vec).subY(vec).subZ(vec);
	}
	
	public boolean moreX(int x) {
		return getX() < x;
	}
	
	public boolean moreY(int y) {
		return getY() < y;
	}
	
	public boolean moreZ(int z) {
		return getZ() < z;
	}
	
	public boolean more(int x, int y, int z) {
		return moreX(x) && moreY(y) && moreZ(z);
	}
	
	public boolean moreX(Point3I vec) {
		return moreX(vec.getX());
	}
	
	public boolean moreY(Point3I vec) {
		return moreY(vec.getY());
	}
	
	public boolean moreZ(Point3I vec) {
		return moreZ(vec.getZ());
	}
	
	public boolean more(Point3I vec) {
		return moreX(vec) && moreY(vec) && moreZ(vec);
	}
	
	public boolean lessX(int x) {
		return getX() > x;
	}
	
	public boolean lessY(int y) {
		return getY() > y;
	}
	
	public boolean lessZ(int z) {
		return getZ() > z;
	}
	
	public boolean less(int x, int y, int z) {
		return lessX(x) && lessY(y) && lessZ(z);
	}
	
	public boolean lessX(Point3I vec) {
		return lessX(vec.getX());
	}
	
	public boolean lessY(Point3I vec) {
		return lessY(vec.getY());
	}
	
	public boolean lessZ(Point3I vec) {
		return lessZ(vec.getZ());
	}
	
	public boolean less(Point3I vec) {
		return lessX(vec) && lessY(vec) && lessZ(vec);
	}
	
	public int compareX(int x) {
		return Math.abs(x - getX());
	}
	
	public int compareY(int y) {
		return Math.abs(y - getY());
	}
	
	public int compareZ(int z) {
		return Math.abs(z - getZ());
	}
	
	public Point3I compare(int x, int y, int z) {
		return new Point3I(compareX(x), compareY(y), compareZ(z));
	}
	
	public int compareX(Point3I vec) {
		return compareX(vec.getX());
	}
	
	public int compareY(Point3I vec) {
		return compareY(vec.getY());
	}
	
	public int compareZ(Point3I vec) {
		return compareZ(vec.getZ());
	}
	
	public Point3I compare(Point3I vec) {
		return new Point3I(compareX(vec), compareY(vec), compareZ(vec));
	}
	
	@Override
	public int compareTo(Point3I vec) {
		var v = compare(vec);
		return v.getX() + v.getY() + v.getZ();
	}

    public static Point3I point0() {
        return new Point3I(0, 0, 0);
    }
	
	@Override
	public String toString() {
		return "Point3I{x = [" + getX() + "]; y = [" + getY() + "]; z = [" + getZ() + "]}";
	}
	
}
