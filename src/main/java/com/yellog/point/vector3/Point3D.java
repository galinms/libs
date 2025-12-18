package com.yellog.point.vector3;

public class Point3D extends Point3<Double> implements Comparable<Point3D> {
	
	public Point3D(double x, double y, double z) {
		super(x, y, z);
	}
	
	public Point3D(Point3<Double> vec) {
		super(vec);
	}
	
	public Point3D addX(double x) {
		setX(getX() + x);
		return this;
	}
	
	public Point3D addY(double y) {
		setY(getY() + y);
		return this;
	}
	
	public Point3D addZ(double z) {
		setZ(getZ() + z);
		return this;
	}
	
	public Point3D add(double x, double y, double z) {
		return addX(x).addY(y).addZ(z);
	}
	
	public Point3D addX(Point3D vec) {
		return addX(vec.getX());
	}
	
	public Point3D addY(Point3D vec) {
		return addY(vec.getY());
	}
	
	public Point3D addZ(Point3D vec) {
		return addZ(vec.getZ());
	}
	
	public Point3D add(Point3D vec) {
		return addX(vec).addY(vec).addZ(vec);
	}
	
	public Point3D subX(double x) {
		setX(getX() - x);
		return this;
	}
	
	public Point3D subY(double y) {
		setY(getY() - y);
		return this;
	}
	
	public Point3D subZ(double z) {
		setZ(getZ() - z);
		return this;
	}
	
	public Point3D sub(double x, double y, double z) {
		return subX(x).subY(y).subZ(z);
	}
	
	public Point3D subX(Point3D vec) {
		return subX(vec.getX());
	}
	
	public Point3D subY(Point3D vec) {
		return subY(vec.getY());
	}
	
	public Point3D subZ(Point3D vec) {
		return subZ(vec.getZ());
	}
	
	public Point3D sub(Point3D vec) {
		return subX(vec).subY(vec).subZ(vec);
	}
	
	public boolean moreX(double x) {
		return getX() < x;
	}
	
	public boolean moreY(double y) {
		return getY() < y;
	}
	
	public boolean moreZ(double z) {
		return getZ() < z;
	}
	
	public boolean more(double x, double y, double z) {
		return moreX(x) && moreY(y) && moreZ(z);
	}
	
	public boolean moreX(Point3D vec) {
		return moreX(vec.getX());
	}
	
	public boolean moreY(Point3D vec) {
		return moreY(vec.getY());
	}
	
	public boolean moreZ(Point3D vec) {
		return moreZ(vec.getZ());
	}
	
	public boolean more(Point3D vec) {
		return moreX(vec) && moreY(vec) && moreZ(vec);
	}
	
	public boolean lessX(double x) {
		return getX() > x;
	}
	
	public boolean lessY(double y) {
		return getY() > y;
	}
	
	public boolean lessZ(double z) {
		return getZ() > z;
	}
	
	public boolean less(double x, double y, double z) {
		return lessX(x) && lessY(y) && lessZ(z);
	}
	
	public boolean lessX(Point3D vec) {
		return lessX(vec.getX());
	}
	
	public boolean lessY(Point3D vec) {
		return lessY(vec.getY());
	}
	
	public boolean lessZ(Point3D vec) {
		return lessZ(vec.getZ());
	}
	
	public boolean less(Point3D vec) {
		return lessX(vec) && lessY(vec) && lessZ(vec);
	}
	
	public double compareX(double x) {
		return Math.abs(x - getX());
	}
	
	public double compareY(double y) {
		return Math.abs(y - getY());
	}
	
	public double compareZ(double z) {
		return Math.abs(z - getZ());
	}
	
	public Point3D compare(double x, double y, double z) {
		return new Point3D(compareX(x), compareY(y), compareZ(z));
	}
	
	public double compareX(Point3D vec) {
		return compareX(vec.getX());
	}
	
	public double compareY(Point3D vec) {
		return compareY(vec.getY());
	}
	
	public double compareZ(Point3D vec) {
		return compareZ(vec.getZ());
	}
	
	public Point3D compare(Point3D vec) {
		return new Point3D(compareX(vec), compareY(vec), compareZ(vec));
	}
	
	@Override
	public int compareTo(Point3D vec) {
		var v = compare(vec);
		return (int) (v.getX() + v.getY() + v.getZ());
	}

    public static Point3D point0() {
        return new Point3D(0, 0, 0);
    }
	
	@Override
	public String toString() {
		return "Point3D{x = [" + getX() + "]; y = [" + getY() + "]; z = [" + getZ() + "]}";
	}
	
}
