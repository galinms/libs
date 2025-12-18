package com.yellog.point.point2;

public class Point2S extends Point2<String> implements Comparable<Point2S> {
	
	public static final Point2S Point0 = new Point2S("", "");
	
	public Point2S(String x, String y) {
		super(x, y);
	}
	
	public Point2S(Point2<String> vec) {
		super(vec);
	}
	
	public Point2S addX(String x) {
		setX(getX() + x);
		return this;
	}
	
	public Point2S addY(String y) {
		setY(getY() + y);
		return this;
	}
	
	public Point2S add(String x, String y) {
		return addX(x).addY(y);
	}
	
	public Point2S addX(Point2S vec) {
		return addX(vec.getX());
	}
	
	public Point2S addY(Point2S vec) {
		return addY(vec.getY());
	}
	
	public Point2S add(Point2S vec) {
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
	
	public boolean moreX(Point2S vec) {
		return moreX(vec.getX());
	}
	
	public boolean moreY(Point2S vec) {
		return moreY(vec.getY());
	}
	
	public boolean more(Point2S vec) {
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
	
	public boolean lessX(Point2S vec) {
		return lessX(vec.getX());
	}
	
	public boolean lessY(Point2S vec) {
		return lessY(vec.getY());
	}
	
	public boolean less(Point2S vec) {
		return lessX(vec) && lessY(vec);
	}
	
	public int compareX(String x) {
		return x.compareTo(getX());
	}
	
	public int compareY(String y) {
		return y.compareTo(getY());
	}
	
	public Point2I compare(String x, String y) {
		return new Point2I(compareX(x), compareY(y));
	}
	
	public int compareX(Point2S vec) {
		return compareX(vec.getX());
	}
	
	public int compareY(Point2S vec) {
		return compareY(vec.getY());
	}
	
	public Point2I compare(Point2S vec) {
		return new Point2I(compareX(vec), compareY(vec));
	}

    public static Point2S point0() {
        return new Point2S("", "");
    }
	
	@Override
	public int compareTo(Point2S vec) {
		var v = compare(vec);
		return v.getX() + v.getY();
	}
	
	@Override
	public String toString() {
		return "Point2S{x = [" + getX() + "]; y = [" + getY() + "]}";
	}
}
