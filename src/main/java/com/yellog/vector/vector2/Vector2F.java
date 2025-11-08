package com.yellog.vector.vector2;

public class Vector2F extends Vector2<Float> implements Comparable<Vector2F> {
	
	public static final Vector2F vector0 = new Vector2F(0F, 0F);
	
	public Vector2F(float x, float y) {
		super(x, y);
	}
	
	public Vector2F(Vector2<Float> vec) {
		super(vec);
	}
	
	public Vector2F addX(float x) {
		setX(getX() + x);
		return this;
	}
	
	public Vector2F addY(float y) {
		setY(getY() + y);
		return this;
	}
	
	public Vector2F add(float x, float y) {
		return addX(x).addY(y);
	}
	
	public Vector2F addX(Vector2F vec) {
		return addX(vec.getX());
	}
	
	public Vector2F addY(Vector2F vec) {
		return addY(vec.getY());
	}
	
	public Vector2F add(Vector2F vec) {
		return addX(vec).addY(vec);
	}
	
	public Vector2F subX(float x) {
		setX(getX() - x);
		return this;
	}
	
	public Vector2F subY(float y) {
		setY(getY() - y);
		return this;
	}
	
	public Vector2F sub(float x, float y) {
		return subX(x).subY(y);
	}
	
	public Vector2F subX(Vector2F vec) {
		return subX(vec.getX());
	}
	
	public Vector2F subY(Vector2F vec) {
		return subY(vec.getY());
	}
	
	public Vector2F sub(Vector2F vec) {
		return subX(vec).subY(vec);
	}
	
	public boolean moreX(float x) {
		return getX() < x;
	}
	
	public boolean moreY(float y) {
		return getY() < y;
	}
	
	public boolean more(float x, float y) {
		return moreX(x) && moreY(y);
	}
	
	public boolean moreX(Vector2F vec) {
		return moreX(vec.getX());
	}
	
	public boolean moreY(Vector2F vec) {
		return moreY(vec.getY());
	}
	
	public boolean more(Vector2F vec) {
		return moreX(vec) && moreY(vec);
	}
	
	public boolean lessX(float x) {
		return getX() > x;
	}
	
	public boolean lessY(float y) {
		return getY() > y;
	}
	
	public boolean less(float x, float y) {
		return lessX(x) && lessY(y);
	}
	
	public boolean lessX(Vector2F vec) {
		return lessX(vec.getX());
	}
	
	public boolean lessY(Vector2F vec) {
		return lessY(vec.getY());
	}
	
	public boolean less(Vector2F vec) {
		return lessX(vec) && lessY(vec);
	}
	
	public float compareX(float x) {
		return Math.abs(x - getX());
	}
	
	public float compareY(float y) {
		return Math.abs(y - getY());
	}
	
	public Vector2F compare(float x, float y) {
		return new Vector2F(compareX(x), compareY(y));
	}
	
	public float compareX(Vector2F vec) {
		return compareX(vec.getX());
	}
	
	public float compareY(Vector2F vec) {
		return compareY(vec.getY());
	}
	
	public Vector2F compare(Vector2F vec) {
		return new Vector2F(compareX(vec), compareY(vec));
	}

    @Override
    public Vector2F vector0() {
        return new Vector2F(0, 0);
    }
	
	@Override
	public int compareTo(Vector2F vec) {
		var v = compare(vec);
		return (int) (v.getX() + v.getY());
	}
	
	@Override
	public String toString() {
		return "Vector2F{x = [" + getX() + "]; y = [" + getY() + "]}";
	}
}
