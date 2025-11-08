package com.yellog.vector.vector3;

public class Vector3D extends Vector3<Double> implements Comparable<Vector3D> {
	
	public static final Vector3D vector0 = new Vector3D(0d, 0d, 0d);
	
	public Vector3D(double x, double y, double z) {
		super(x, y, z);
	}
	
	public Vector3D(Vector3<Double> vec) {
		super(vec);
	}
	
	public Vector3D addX(double x) {
		setX(getX() + x);
		return this;
	}
	
	public Vector3D addY(double y) {
		setY(getY() + y);
		return this;
	}
	
	public Vector3D addZ(double z) {
		setZ(getZ() + z);
		return this;
	}
	
	public Vector3D add(double x, double y, double z) {
		return addX(x).addY(y).addZ(z);
	}
	
	public Vector3D addX(Vector3D vec) {
		return addX(vec.getX());
	}
	
	public Vector3D addY(Vector3D vec) {
		return addY(vec.getY());
	}
	
	public Vector3D addZ(Vector3D vec) {
		return addZ(vec.getZ());
	}
	
	public Vector3D add(Vector3D vec) {
		return addX(vec).addY(vec).addZ(vec);
	}
	
	public Vector3D subX(double x) {
		setX(getX() - x);
		return this;
	}
	
	public Vector3D subY(double y) {
		setY(getY() - y);
		return this;
	}
	
	public Vector3D subZ(double z) {
		setZ(getZ() - z);
		return this;
	}
	
	public Vector3D sub(double x, double y, double z) {
		return subX(x).subY(y).subZ(z);
	}
	
	public Vector3D subX(Vector3D vec) {
		return subX(vec.getX());
	}
	
	public Vector3D subY(Vector3D vec) {
		return subY(vec.getY());
	}
	
	public Vector3D subZ(Vector3D vec) {
		return subZ(vec.getZ());
	}
	
	public Vector3D sub(Vector3D vec) {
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
	
	public boolean moreX(Vector3D vec) {
		return moreX(vec.getX());
	}
	
	public boolean moreY(Vector3D vec) {
		return moreY(vec.getY());
	}
	
	public boolean moreZ(Vector3D vec) {
		return moreZ(vec.getZ());
	}
	
	public boolean more(Vector3D vec) {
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
	
	public boolean lessX(Vector3D vec) {
		return lessX(vec.getX());
	}
	
	public boolean lessY(Vector3D vec) {
		return lessY(vec.getY());
	}
	
	public boolean lessZ(Vector3D vec) {
		return lessZ(vec.getZ());
	}
	
	public boolean less(Vector3D vec) {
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
	
	public Vector3D compare(double x, double y, double z) {
		return new Vector3D(compareX(x), compareY(y), compareZ(z));
	}
	
	public double compareX(Vector3D vec) {
		return compareX(vec.getX());
	}
	
	public double compareY(Vector3D vec) {
		return compareY(vec.getY());
	}
	
	public double compareZ(Vector3D vec) {
		return compareZ(vec.getZ());
	}
	
	public Vector3D compare(Vector3D vec) {
		return new Vector3D(compareX(vec), compareY(vec), compareZ(vec));
	}
	
	@Override
	public int compareTo(Vector3D vec) {
		var v = compare(vec);
		return (int) (v.getX() + v.getY() + v.getZ());
	}
	
	@Override
	public String toString() {
		return "Vector3D{x = [" + getX() + "]; y = [" + getY() + "]; z = [" + getZ() + "]}";
	}
	
}
