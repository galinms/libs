package com.yellog.vector.vector2;

public class Vector2L extends Vector2<Long> implements Comparable<Vector2L> {
	
	public static final Vector2L vector0 = new Vector2L(0L, 0L);
	
	public Vector2L(long x, long y) {
		super(x, y);
	}
	
	public Vector2L(Vector2<Long> vec) {
		super(vec);
	}
	
	public Vector2L addX(long x) {
		setX(getX() + x);
		return this;
	}
	
	public Vector2L addY(long y) {
		setY(getY() + y);
		return this;
	}
	
	public Vector2L add(long x, long y) {
		return addX(x).addY(y);
	}
	
	public Vector2L addX(Vector2L vec) {
		return addX(vec.getX());
	}
	
	public Vector2L addY(Vector2L vec) {
		return addY(vec.getY());
	}
	
	public Vector2L add(Vector2L vec) {
		return addX(vec).addY(vec);
	}
	
	public Vector2L subX(long x) {
		setX(getX() - x);
		return this;
	}
	
	public Vector2L subY(long y) {
		setY(getY() - y);
		return this;
	}
	
	public Vector2L sub(long x, long y) {
		return subX(x).subY(y);
	}
	
	public Vector2L subX(Vector2L vec) {
		return subX(vec.getX());
	}
	
	public Vector2L subY(Vector2L vec) {
		return subY(vec.getY());
	}
	
	public Vector2L sub(Vector2L vec) {
		return subX(vec).subY(vec);
	}
	
	public boolean moreX(long x) {
		return getX() < x;
	}
	
	public boolean moreY(long y) {
		return getY() < y;
	}
	
	public boolean more(long x, long y) {
		return moreX(x) && moreY(y);
	}
	
	public boolean moreX(Vector2L vec) {
		return moreX(vec.getX());
	}
	
	public boolean moreY(Vector2L vec) {
		return moreY(vec.getY());
	}
	
	public boolean more(Vector2L vec) {
		return moreX(vec) && moreY(vec);
	}
	
	public boolean lessX(long x) {
		return getX() > x;
	}
	
	public boolean lessY(long y) {
		return getY() > y;
	}
	
	public boolean less(long x, long y) {
		return lessX(x) && lessY(y);
	}
	
	public boolean lessX(Vector2L vec) {
		return lessX(vec.getX());
	}
	
	public boolean lessY(Vector2L vec) {
		return lessY(vec.getY());
	}
	
	public boolean less(Vector2L vec) {
		return lessX(vec) && lessY(vec);
	}
	
	public long compareX(long x) {
		return Math.abs(x - getX());
	}
	
	public long compareY(long y) {
		return Math.abs(y - getY());
	}
	
	public Vector2L compare(long x, long y) {
		return new Vector2L(compareX(x), compareY(y));
	}
	
	public long compareX(Vector2L vec) {
		return compareX(vec.getX());
	}
	
	public long compareY(Vector2L vec) {
		return compareY(vec.getY());
	}
	
	public Vector2L compare(Vector2L vec) {
		return new Vector2L(compareX(vec), compareY(vec));
	}

    @Override
    public Vector2L vector0() {
        return new Vector2L(0, 0);
    }
	
	@Override
	public int compareTo(Vector2L vec) {
		var v = compare(vec);
		return (int) (v.getX() + v.getY());
	}
	
	@Override
	public String toString() {
		return "Vector2L{x = [" + getX() + "]; y = [" + getY() + "]}";
	}
}
