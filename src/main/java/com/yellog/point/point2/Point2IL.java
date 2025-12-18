package com.yellog.point.point2;

public class Point2IL extends Point2I {
	
	private Point2I limitX;
	private Point2I limitY;
	
	public Point2IL(int x, int y, Point2I limitX, Point2I limitY) {
		super(x, y);
		setLimitX0(limitX);
		setLimitY0(limitY);
	}
	
	public Point2IL(Point2IL vec, Point2I limitX, Point2I limitY) {
		this(vec.getX(), vec.getY(), limitX, limitY);
	}
	
	public Point2IL(int x, int y) {
		super(x, y);
	}
	
	public Point2IL(Point2IL vec) {
		this(vec.getX(), vec.getY(), vec.getLimitX(), vec.getLimitY());
	}
	
	public Point2I getLimitX() {
		return new Point2I(getLimitX0());
	}
	
	public Point2IL setLimitX(Point2I limit) {
		setLimitX0(limit);
		return this;
	}
	
	public Point2I getLimitY() {
		return new Point2I(getLimitY0());
	}
	
	public Point2IL setLimitY(Point2I limit) {
		setLimitY0(limit);
		return this;
	}
	
	protected Point2I getLimitX0() {
		if (limitX == null) limitX = new Point2I(point0());
		return limitX;
	}
	
	protected void setLimitX0(Point2I limit) {
		this.getLimitX0().set(limit);
		if (getLimitX0().getX() > getLimitX0().getY()) getLimitX0().set(point0());
		this.setX0(getX());
	}
	
	protected Point2I getLimitY0() {
		if (limitY == null) limitY = new Point2I(point0());
		return limitY;
	}
	
	protected void setLimitY0(Point2I limit) {
		this.getLimitY0().set(limit);
		if (getLimitY0().getX() > getLimitY0().getY()) getLimitY0().set(point0());
		this.setY0(getY());
	}
	
	public boolean limitedX() {
		return getLimitX().getY() - getLimitX().getX() != 0;
	}
	
	public boolean limitedY() {
		return getLimitY().getY() - getLimitY().getX() != 0;
	}
	
	@Override
	protected void setX0(Integer x) {
		if (!limitedX()) super.setX0(x);
		else if (getLimitX().moreX(x) && getLimitX().lessY(x)) super.setX0(x);
		else super.setX0(getLimitX().getX());
	}
	
	@Override
	protected void setY0(Integer y) {
		if (!limitedX()) super.setY0(y);
		else if (getLimitY().moreX(y) && getLimitY().lessY(y)) super.setY0(y);
		else super.setY0(getLimitY().getX());
	}
	
	public boolean equalsLimitX(Point2I limit) {
		return this.getLimitX().equals(limit);
	}
	
	public boolean equalsLimitY(Point2I limit) {
		return this.getLimitY().equals(limit);
	}
	
	public boolean equalsLimit(Point2I limitX, Point2I limitY) {
		return equalsLimitX(limitX) && equalsLimitY(limitY);
	}
	
	public boolean equalsLimit(Point2IL limit) {
		return equalsLimit(limit.getLimitX(), limit.getLimitY());
	}
	
	public boolean equals(Point2IL vec) {
		return equalsX(vec) && equalsY(vec) && equalsLimit(vec);
	}
	
	@Override
	public boolean equals(Object o) {
		if (o == null) return false;
		if (o instanceof Point2IL vec) return equals(vec);
		return false;
	}
	
	@Override
	public int hashCode() {
		return getX() + getY() + getLimitX().hashCode() + getLimitY().hashCode();
	}

    public static Point2IL point0() {
        return new Point2IL(0, 0);
    }

	@Override
	public String toString() {
		String x = "x = [" + getX() + "]";
		if (limitedX()) x += "([" + getLimitX().getX() + "];[" + getLimitX().getY() + "])";
		String y = "y = [" + getY() + "]";
		if (limitedY()) y += "([" + getLimitY().getX() + "];[" + getLimitY().getY() + "])";
		return "Point2IL{" + x + ", " + y + "}";
	}
}
