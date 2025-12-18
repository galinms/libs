package com.yellog.point.point2;

public class Point2FL extends Point2F {
	
	private Point2F limitX;
	private Point2F limitY;
	
	public Point2FL(float x, float y, Point2F limitX, Point2F limitY) {
		super(x, y);
		setLimitX0(limitX);
		setLimitY0(limitY);
	}
	
	public Point2FL(Point2FL vec, Point2F limitX, Point2F limitY) {
		this(vec.getX(), vec.getY(), limitX, limitY);
	}
	
	public Point2FL(float x, float y) {
		super(x, y);
	}
	
	public Point2FL(Point2FL vec) {
		this(vec.getX(), vec.getY(), vec.getLimitX(), vec.getLimitY());
	}
	
	public Point2F getLimitX() {
		return new Point2F(getLimitX0());
	}
	
	public Point2FL setLimitX(Point2F limit) {
		setLimitX0(limit);
		return this;
	}
	
	public Point2F getLimitY() {
		return new Point2F(getLimitY0());
	}
	
	public Point2FL setLimitY(Point2F limit) {
		setLimitY0(limit);
		return this;
	}
	
	protected Point2F getLimitX0() {
		if (limitX == null) limitX = new Point2F(point0());
		return limitX;
	}
	
	protected void setLimitX0(Point2F limit) {
		this.getLimitX0().set(limit);
		if (getLimitX0().getX() > getLimitX0().getY()) getLimitX0().set(point0());
		this.setX0(getX());
	}
	
	protected Point2F getLimitY0() {
		if (limitY == null) limitY = new Point2F(point0());
		return limitY;
	}
	
	protected void setLimitY0(Point2F limit) {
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
	protected void setX0(Float x) {
		if (!limitedX()) super.setX0(x);
		else if (getLimitX().moreX(x) && getLimitX().lessY(x)) super.setX0(x);
		else super.setX0(getLimitX().getX());
	}
	
	@Override
	protected void setY0(Float y) {
		if (!limitedX()) super.setY0(y);
		else if (getLimitY().moreX(y) && getLimitY().lessY(y)) super.setY0(y);
		else super.setY0(getLimitY().getX());
	}
	
	public boolean equalsLimitX(Point2F limit) {
		return this.getLimitX().equals(limit);
	}
	
	public boolean equalsLimitY(Point2F limit) {
		return this.getLimitY().equals(limit);
	}
	
	public boolean equalsLimit(Point2F limitX, Point2F limitY) {
		return equalsLimitX(limitX) && equalsLimitY(limitY);
	}
	
	public boolean equalsLimit(Point2FL limit) {
		return equalsLimit(limit.getLimitX(), limit.getLimitY());
	}
	
	public boolean equals(Point2FL vec) {
		return equalsX(vec) && equalsY(vec) && equalsLimit(vec);
	}
	
	@Override
	public boolean equals(Object o) {
		if (o == null) return false;
		if (o instanceof Point2FL vec) return equals(vec);
		return false;
	}
	
	@Override
	public int hashCode() {
		return Float.hashCode(getX()) + Float.hashCode(getY()) + getLimitX().hashCode() + getLimitY().hashCode();
	}

    public static Point2FL point0() {
        return new Point2FL(0, 0);
    }
	
	@Override
	public String toString() {
		String x = "x = [" + getX() + "]";
		if (limitedX()) x += "([" + getLimitX().getX() + "];[" + getLimitX().getY() + "])";
		String y = "y = [" + getY() + "]";
		if (limitedY()) y += "([" + getLimitY().getX() + "];[" + getLimitY().getY() + "])";
		return "Point2FL{" + x + ", " + y + "}";
	}
}
