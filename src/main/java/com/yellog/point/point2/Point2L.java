package com.yellog.point.point2;

public class Point2L extends Point2<Long> implements Comparable<Point2L> {

	public Point2L(long x, long y) {
		super(x, y);
	}
	
	public Point2L(Point2<Long> vec) {
		super(vec);
	}
	
	public Point2L addX(long x) {
		setX(getX() + x);
		return this;
	}
	
	public Point2L addY(long y) {
		setY(getY() + y);
		return this;
	}
	
	public Point2L add(long x, long y) {
		return addX(x).addY(y);
	}
	
	public Point2L addX(Point2L vec) {
		return addX(vec.getX());
	}
	
	public Point2L addY(Point2L vec) {
		return addY(vec.getY());
	}
	
	public Point2L add(Point2L vec) {
		return addX(vec).addY(vec);
	}
	
	public Point2L subX(long x) {
		setX(getX() - x);
		return this;
	}
	
	public Point2L subY(long y) {
		setY(getY() - y);
		return this;
	}
	
	public Point2L sub(long x, long y) {
		return subX(x).subY(y);
	}
	
	public Point2L subX(Point2L vec) {
		return subX(vec.getX());
	}
	
	public Point2L subY(Point2L vec) {
		return subY(vec.getY());
	}
	
	public Point2L sub(Point2L vec) {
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
	
	public boolean moreX(Point2L vec) {
		return moreX(vec.getX());
	}
	
	public boolean moreY(Point2L vec) {
		return moreY(vec.getY());
	}
	
	public boolean more(Point2L vec) {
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
	
	public boolean lessX(Point2L vec) {
		return lessX(vec.getX());
	}
	
	public boolean lessY(Point2L vec) {
		return lessY(vec.getY());
	}
	
	public boolean less(Point2L vec) {
		return lessX(vec) && lessY(vec);
	}
	
	public long compareX(long x) {
		return Math.abs(x - getX());
	}
	
	public long compareY(long y) {
		return Math.abs(y - getY());
	}
	
	public Point2L compare(long x, long y) {
		return new Point2L(compareX(x), compareY(y));
	}
	
	public long compareX(Point2L vec) {
		return compareX(vec.getX());
	}
	
	public long compareY(Point2L vec) {
		return compareY(vec.getY());
	}
	
	public Point2L compare(Point2L vec) {
		return new Point2L(compareX(vec), compareY(vec));
	}

    public static Point2L point0() {
        return new Point2L(0, 0);
    }
	
	@Override
	public int compareTo(Point2L vec) {
		var v = compare(vec);
		return (int) (v.getX() + v.getY());
	}
	
	@Override
	public String toString() {
		return "Point2L{x = [" + getX() + "]; y = [" + getY() + "]}";
	}
}
