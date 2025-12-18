package com.yellog.point.point2;

public class Point2F extends Point2<Float> implements Comparable<Point2F> {

	public Point2F(float x, float y) {
		super(x, y);
	}
	
	public Point2F(Point2<Float> vec) {
		super(vec);
	}
	
	public Point2F addX(float x) {
		setX(getX() + x);
		return this;
	}
	
	public Point2F addY(float y) {
		setY(getY() + y);
		return this;
	}
	
	public Point2F add(float x, float y) {
		return addX(x).addY(y);
	}
	
	public Point2F addX(Point2F vec) {
		return addX(vec.getX());
	}
	
	public Point2F addY(Point2F vec) {
		return addY(vec.getY());
	}
	
	public Point2F add(Point2F vec) {
		return addX(vec).addY(vec);
	}
	
	public Point2F subX(float x) {
		setX(getX() - x);
		return this;
	}
	
	public Point2F subY(float y) {
		setY(getY() - y);
		return this;
	}
	
	public Point2F sub(float x, float y) {
		return subX(x).subY(y);
	}
	
	public Point2F subX(Point2F vec) {
		return subX(vec.getX());
	}
	
	public Point2F subY(Point2F vec) {
		return subY(vec.getY());
	}
	
	public Point2F sub(Point2F vec) {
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
	
	public boolean moreX(Point2F vec) {
		return moreX(vec.getX());
	}
	
	public boolean moreY(Point2F vec) {
		return moreY(vec.getY());
	}
	
	public boolean more(Point2F vec) {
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
	
	public boolean lessX(Point2F vec) {
		return lessX(vec.getX());
	}
	
	public boolean lessY(Point2F vec) {
		return lessY(vec.getY());
	}
	
	public boolean less(Point2F vec) {
		return lessX(vec) && lessY(vec);
	}
	
	public float compareX(float x) {
		return Math.abs(x - getX());
	}
	
	public float compareY(float y) {
		return Math.abs(y - getY());
	}
	
	public Point2F compare(float x, float y) {
		return new Point2F(compareX(x), compareY(y));
	}
	
	public float compareX(Point2F vec) {
		return compareX(vec.getX());
	}
	
	public float compareY(Point2F vec) {
		return compareY(vec.getY());
	}
	
	public Point2F compare(Point2F vec) {
		return new Point2F(compareX(vec), compareY(vec));
	}

    public static Point2F point0() {
        return new Point2F(0, 0);
    }
	
	@Override
	public int compareTo(Point2F vec) {
		var v = compare(vec);
		return (int) (v.getX() + v.getY());
	}
	
	@Override
	public String toString() {
		return "Point2F{x = [" + getX() + "]; y = [" + getY() + "]}";
	}
}
