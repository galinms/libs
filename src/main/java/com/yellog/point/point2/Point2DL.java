package com.yellog.point.point2;

public class Point2DL extends Point2D {
	
	private Point2D limitX;
	private Point2D limitY;
	
	public Point2DL(double x, double y, Point2D limitX, Point2D limitY) {
		super(x, y);
		setLimitX0(limitX);
		setLimitY0(limitY);
	}
	
	public Point2DL(Point2DL vec, Point2D limitX, Point2D limitY) {
		this(vec.getX(), vec.getY(), limitX, limitY);
	}
	
	public Point2DL(double x, double y) {
		super(x, y);
	}
	
	public Point2DL(Point2DL vec) {
		this(vec.getX(), vec.getY(), vec.getLimitX(), vec.getLimitY());
	}
	
	public Point2D getLimitX() {
		return new Point2D(getLimitX0());
	}
	
	public Point2DL setLimitX(Point2D limit) {
		setLimitX0(limit);
		return this;
	}
	
	public Point2D getLimitY() {
		return new Point2D(getLimitY0());
	}
	
	public Point2DL setLimitY(Point2D limit) {
		setLimitY0(limit);
		return this;
	}
	
	protected Point2D getLimitX0() {
		if (limitX == null) limitX = new Point2D(point0());
		return limitX;
	}
	
	protected void setLimitX0(Point2D limit) {
		this.getLimitX0().set(limit);
		if (getLimitX0().getX() > getLimitX0().getY()) getLimitX0().set(point0());
		this.setX0(getX());
	}
	
	protected Point2D getLimitY0() {
		if (limitY == null) limitY = new Point2D(point0());
		return limitY;
	}
	
	protected void setLimitY0(Point2D limit) {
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
	protected void setX0(Double x) {
		if (!limitedX()) super.setX0(x);
		else if (getLimitX().moreX(x) && getLimitX().lessY(x)) super.setX0(x);
		else super.setX0(getLimitX().getX());
	}
	
	@Override
	protected void setY0(Double y) {
		if (!limitedX()) super.setY0(y);
		else if (getLimitY().moreX(y) && getLimitY().lessY(y)) super.setY0(y);
		else super.setY0(getLimitY().getX());
	}
	
	public boolean equalsLimitX(Point2D limit) {
		return this.getLimitX().equals(limit);
	}
	
	public boolean equalsLimitY(Point2D limit) {
		return this.getLimitY().equals(limit);
	}
	
	public boolean equalsLimit(Point2D limitX, Point2D limitY) {
		return equalsLimitX(limitX) && equalsLimitY(limitY);
	}
	
	public boolean equalsLimit(Point2DL limit) {
		return equalsLimit(limit.getLimitX(), limit.getLimitY());
	}
	
	public boolean equals(Point2DL vec) {
		return equalsX(vec) && equalsY(vec) && equalsLimit(vec);
	}
	
	@Override
	public boolean equals(Object o) {
		if (o == null) return false;
		if (o instanceof Point2DL vec) return equals(vec);
		return false;
	}
	
	@Override
	public int hashCode() {
		return Double.hashCode(getX()) + Double.hashCode(getY()) + getLimitX().hashCode() + getLimitY().hashCode();
	}

    public static Point2DL point0() {
        return new Point2DL(0, 0);
    }
	
	@Override
	public String toString() {
		String x = "x = [" + getX() + "]";
		if (limitedX()) x += "([" + getLimitX().getX() + "];[" + getLimitX().getY() + "])";
		String y = "y = [" + getY() + "]";
		if (limitedY()) y += "([" + getLimitY().getX() + "];[" + getLimitY().getY() + "])";
		return "Point2DL{" + x + ", " + y + "}";
	}
}
