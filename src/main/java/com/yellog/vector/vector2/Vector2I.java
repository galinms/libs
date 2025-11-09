package com.yellog.vector.vector2;

public class Vector2I extends Vector2<Integer> implements Comparable<Vector2I> {

    public static void main(String[] args) {
        System.out.println(vector0());
    }
	
	public Vector2I(int x, int y) {
		super(x, y);
	}
	
	public Vector2I(Vector2<Integer> vec) {
		super(vec);
	}
	
	public Vector2I addX(int x) {
		setX(getX()+x);
		return this;
	}
	
	public Vector2I addY(int y) {
		setY(getY()+y);
		return this;
	}
	
	public Vector2I add(int x, int y) {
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
	
	public Vector2I subX(int x) {
		setX(getX()-x);
		return this;
	}
	
	public Vector2I subY(int y) {
		setY(getY()-y);
		return this;
	}
	
	public Vector2I sub(int x, int y) {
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
	
	public boolean moreX(int x) {
		return getX() < x;
	}
	
	public boolean moreY(int y) {
		return getY() < y;
	}
	
	public boolean more(int x, int y) {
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
	
	public boolean lessX(int x) {
		return getX() > x;
	}
	
	public boolean lessY(int y) {
		return getY() > y;
	}
	
	public boolean less(int x, int y) {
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
	
	public int compareX(int x) {
		return Math.abs(x-getX());
	}
	
	public int compareY(int y) {
		return Math.abs(y-getY());
	}
	
	public Vector2I compare(int x, int y) {
		return new Vector2I(compareX(x), compareY(y));
	}
	
	public int compareX(Vector2I vec) {
		return compareX(vec.getX());
	}
	
	public int compareY(Vector2I vec) {
		return compareY(vec.getY());
	}
	
	public Vector2I compare(Vector2I vec) {
		return new Vector2I(compareX(vec), compareY(vec));
	}

    public static Vector2I vector0() {
        return new Vector2I(0, 0);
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
