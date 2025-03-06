package com.yellog.vector.vector2;

public class Vector2L extends Vector2<Long> implements Comparable<Vector2L> {
	
	public static final Vector2L vector0 = new Vector2L(0L, 0L);
	
	public Vector2L(Long x, Long y) {
		super(x, y);
	}
	
	public Vector2L(Vector2<Long> vec) {
		super(vec);
	}
	
	public Vector2L addX(Long x) {
		setX(getX() + x);
		return this;
	}
	
	public Vector2L addY(Long y) {
		setY(getY() + y);
		return this;
	}
	
	public Vector2L add(Long x, Long y) {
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
	
	public Vector2L subX(Long x) {
		setX(getX() - x);
		return this;
	}
	
	public Vector2L subY(Long y) {
		setY(getY() - y);
		return this;
	}
	
	public Vector2L sub(Long x, Long y) {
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
	
	public boolean moreX(Long x) {
		return getX() < x;
	}
	
	public boolean moreY(Long y) {
		return getY() < y;
	}
	
	public boolean more(Long x, Long y) {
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
	
	public boolean lessX(Long x) {
		return getX() > x;
	}
	
	public boolean lessY(Long y) {
		return getY() > y;
	}
	
	public boolean less(Long x, Long y) {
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
	
	public Long compareX(Long x) {
		return Math.abs(x - getX());
	}
	
	public Long compareY(Long y) {
		return Math.abs(y - getY());
	}
	
	public Vector2L compare(Long x, Long y) {
		return new Vector2L(compareX(x), compareY(y));
	}
	
	public Long compareX(Vector2L vec) {
		return compareX(vec.getX());
	}
	
	public Long compareY(Vector2L vec) {
		return compareY(vec.getY());
	}
	
	public Vector2L compare(Vector2L vec) {
		return new Vector2L(compareX(vec), compareY(vec));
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
