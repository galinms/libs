package com.yellog.vector.vector2;

public class Vector2S extends Vector2<String> implements Comparable<Vector2S> {
	
	public static final Vector2S vector0 = new Vector2S("", "");
	
	public Vector2S(String x, String y) {
		super(x, y);
	}
	
	public Vector2S(Vector2<String> vec) {
		super(vec);
	}
	
	public Vector2S addX(String x) {
		setX(getX() + x);
		return this;
	}
	
	public Vector2S addY(String y) {
		setY(getY() + y);
		return this;
	}
	
	public Vector2S add(String x, String y) {
		return addX(x).addY(y);
	}
	
	public Vector2S addX(Vector2S vec) {
		return addX(vec.getX());
	}
	
	public Vector2S addY(Vector2S vec) {
		return addY(vec.getY());
	}
	
	public Vector2S add(Vector2S vec) {
		return addX(vec).addY(vec);
	}
	
	public boolean moreX(String x) {
		return getX().length() < x.length();
	}
	
	public boolean moreY(String y) {
		return getY().length() < y.length();
	}
	
	public boolean more(String x, String y) {
		return moreX(x) && moreY(y);
	}
	
	public boolean moreX(Vector2S vec) {
		return moreX(vec.getX());
	}
	
	public boolean moreY(Vector2S vec) {
		return moreY(vec.getY());
	}
	
	public boolean more(Vector2S vec) {
		return moreX(vec) && moreY(vec);
	}
	
	public boolean lessX(String x) {
		return getX().length() > x.length();
	}
	
	public boolean lessY(String y) {
		return getY().length() > y.length();
	}
	
	public boolean less(String x, String y) {
		return lessX(x) && lessY(y);
	}
	
	public boolean lessX(Vector2S vec) {
		return lessX(vec.getX());
	}
	
	public boolean lessY(Vector2S vec) {
		return lessY(vec.getY());
	}
	
	public boolean less(Vector2S vec) {
		return lessX(vec) && lessY(vec);
	}
	
	public int compareX(String x) {
		return x.compareTo(getX());
	}
	
	public int compareY(String y) {
		return y.compareTo(getY());
	}
	
	public Vector2I compare(String x, String y) {
		return new Vector2I(compareX(x), compareY(y));
	}
	
	public int compareX(Vector2S vec) {
		return compareX(vec.getX());
	}
	
	public int compareY(Vector2S vec) {
		return compareY(vec.getY());
	}
	
	public Vector2I compare(Vector2S vec) {
		return new Vector2I(compareX(vec), compareY(vec));
	}

    @Override
    public Vector2S vector0() {
        return new Vector2S("", "");
    }
	
	@Override
	public int compareTo(Vector2S vec) {
		var v = compare(vec);
		return v.getX() + v.getY();
	}
	
	@Override
	public String toString() {
		return "Vector2S{x = [" + getX() + "]; y = [" + getY() + "]}";
	}
}
