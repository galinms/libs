package com.yellog.vector.vector2;

public class Vector2I extends Vector2<Integer> implements Comparable<Vector2I> {
	
	public static final Vector2I vector0 = new Vector2I(0, 0);
	
	public Vector2I(Integer x, Integer y) {
		super(x, y);
	}
	
	public Vector2I(Vector2<Integer> vec) {
		super(vec);
	}
	
	public Vector2I addX(Integer x) {
		setX(getX()+x);
		return this;
	}
	
	public Vector2I addY(Integer y) {
		setY(getY()+y);
		return this;
	}
	
	public Vector2I add(Integer x, Integer y) {
		return addX(x).addY(y);
	}
	
	public Vector2I addX(Vector2I vec) {
		return addX(vec.getX());
	}
	
	public Vector2I addY(Vector2I vec) {
		return addY(vec.getY());
	}
	
	public Vector2I add(Vector2I vec) {
		return addX(vec).addY(vec);
	}
	
	public Vector2I subX(Integer x) {
		setX(getX()-x);
		return this;
	}
	
	public Vector2I subY(Integer y) {
		setY(getY()-y);
		return this;
	}
	
	public Vector2I sub(Integer x, Integer y) {
		return subX(x).subY(y);
	}
	
	public Vector2I subX(Vector2I vec) {
		return subX(vec.getX());
	}
	
	public Vector2I subY(Vector2I vec) {
		return subY(vec.getY());
	}
	
	public Vector2I sub(Vector2I vec) {
		return subX(vec).subY(vec);
	}
	
	public boolean moreX(Integer x) {
		return getX() < x;
	}
	
	public boolean moreY(Integer y) {
		return getY() < y;
	}
	
	public boolean more(Integer x, Integer y) {
		return moreX(x) && moreY(y);
	}
	
	public boolean moreX(Vector2I vec) {
		return moreX(vec.getX());
	}
	
	public boolean moreY(Vector2I vec) {
		return moreY(vec.getY());
	}
	
	public boolean more(Vector2I vec) {
		return moreX(vec) && moreY(vec);
	}
	
	public boolean lessX(Integer x) {
		return getX() > x;
	}
	
	public boolean lessY(Integer y) {
		return getY() > y;
	}
	
	public boolean less(Integer x, Integer y) {
		return lessX(x) && lessY(y);
	}
	
	public boolean lessX(Vector2I vec) {
		return lessX(vec.getX());
	}
	
	public boolean lessY(Vector2I vec) {
		return lessY(vec.getY());
	}
	
	public boolean less(Vector2I vec) {
		return lessX(vec) && lessY(vec);
	}
	
	public Integer compareX(Integer x) {
		return Math.abs(x-getX());
	}
	
	public Integer compareY(Integer y) {
		return Math.abs(y-getY());
	}
	
	public Vector2I compare(Integer x, Integer y) {
		return new Vector2I(compareX(x), compareY(y));
	}
	
	public Integer compareX(Vector2I vec) {
		return compareX(vec.getX());
	}
	
	public Integer compareY(Vector2I vec) {
		return compareY(vec.getY());
	}
	
	public Vector2I compare(Vector2I vec) {
		return new Vector2I(compareX(vec), compareY(vec));
	}
	
	@Override
	public int compareTo(Vector2I vec) {
		var v = compare(vec);
		return v.getX()+v.getY();
	}
	
	@Override
	public String toString() {
		return "Vector2I{x = [" + getX() + "]; y = [" + getY() + "]}";
	}
}
