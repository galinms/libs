package com.yellog.vector.vector3;

public class Vector3F extends Vector3<Float> implements Comparable<Vector3F> {
	
	public static final Vector3F vector0 = new Vector3F(0f, 0f, 0f);
	
	public Vector3F(float x, float y, float z) {
		super(x, y, z);
	}
	
	public Vector3F(Vector3<Float> vec) {
		super(vec);
	}
	
	public Vector3F addX(float x) {
		setX(getX() + x);
		return this;
	}
	
	public Vector3F addY(float y) {
		setY(getY() + y);
		return this;
	}
	
	public Vector3F addZ(float z) {
		setZ(getZ() + z);
		return this;
	}
	
	public Vector3F add(float x, float y, float z) {
		return addX(x).addY(y).addZ(z);
	}
	
	public Vector3F addX(Vector3F vec) {
		return addX(vec.getX());
	}
	
	public Vector3F addY(Vector3F vec) {
		return addY(vec.getY());
	}
	
	public Vector3F addZ(Vector3F vec) {
		return addZ(vec.getZ());
	}
	
	public Vector3F add(Vector3F vec) {
		return addX(vec).addY(vec).addZ(vec);
	}
	
	public Vector3F subX(float x) {
		setX(getX() - x);
		return this;
	}
	
	public Vector3F subY(float y) {
		setY(getY() - y);
		return this;
	}
	
	public Vector3F subZ(float z) {
		setZ(getZ() - z);
		return this;
	}
	
	public Vector3F sub(float x, float y, float z) {
		return subX(x).subY(y).subZ(z);
	}
	
	public Vector3F subX(Vector3F vec) {
		return subX(vec.getX());
	}
	
	public Vector3F subY(Vector3F vec) {
		return subY(vec.getY());
	}
	
	public Vector3F subZ(Vector3F vec) {
		return subZ(vec.getZ());
	}
	
	public Vector3F sub(Vector3F vec) {
		return subX(vec).subY(vec).subZ(vec);
	}
	
	public Vector3F mulX(float x) {
		setX(getX()*x);
		return this;
	}
	
	public Vector3F mulY(float y) {
		setY(getY()*y);
		return this;
	}
	
	public Vector3F mulZ(float z) {
		setZ(getZ()*z);
		return this;
	}
	
	public Vector3F mul(float x, float y, float z) {
		return mulX(x).mulY(y).mulZ(z);
	}
	
	public Vector3F mulX(Vector3F vec) {
		return mulX(vec.getX());
	}
	
	public Vector3F mulY(Vector3F vec) {
		return mulY(vec.getY());
	}
	
	public Vector3F mulZ(Vector3F vec) {
		return mulZ(vec.getZ());
	}
	
	public Vector3F mul(Vector3F vec) {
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
	
	public boolean moreX(Vector3F vec) {
		return moreX(vec.getX());
	}
	
	public boolean moreY(Vector3F vec) {
		return moreY(vec.getY());
	}
	
	public boolean moreZ(Vector3F vec) {
		return moreZ(vec.getZ());
	}
	
	public boolean more(Vector3F vec) {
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
	
	public boolean lessX(Vector3F vec) {
		return lessX(vec.getX());
	}
	
	public boolean lessY(Vector3F vec) {
		return lessY(vec.getY());
	}
	
	public boolean lessZ(Vector3F vec) {
		return lessZ(vec.getZ());
	}
	
	public boolean less(Vector3F vec) {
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
	
	public Vector3F compare(float x, float y, float z) {
		return new Vector3F(compareX(x), compareY(y), compareZ(z));
	}
	
	public float compareX(Vector3F vec) {
		return compareX(vec.getX());
	}
	
	public float compareY(Vector3F vec) {
		return compareY(vec.getY());
	}
	
	public float compareZ(Vector3F vec) {
		return compareZ(vec.getZ());
	}
	
	public Vector3F compare(Vector3F vec) {
		return new Vector3F(compareX(vec), compareY(vec), compareZ(vec));
	}
	
	@Override
	public int compareTo(Vector3F vec) {
		var v = compare(vec);
		return (int) (v.getX() + v.getY() + v.getZ());
	}
	
	@Override
	public String toString() {
		return "Vector3F{x = [" + getX() + "]; y = [" + getY() + "]; z = [" + getZ() + "]}";
	}
	
}
