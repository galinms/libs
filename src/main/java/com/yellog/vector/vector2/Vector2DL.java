package com.yellog.vector.vector2;

public class Vector2DL extends Vector2D {
	
	public static final Vector2DL vector0 = new Vector2DL(0d, 0d);
	
	private Vector2D limitX;
	private Vector2D limitY;
	
	public Vector2DL(double x, double y, Vector2D limitX, Vector2D limitY) {
		super(x, y);
		setLimitX0(limitX);
		setLimitY0(limitY);
	}
	
	public Vector2DL(Vector2DL vec, Vector2D limitX, Vector2D limitY) {
		this(vec.getX(), vec.getY(), limitX, limitY);
	}
	
	public Vector2DL(double x, double y) {
		super(x, y);
	}
	
	public Vector2DL(Vector2DL vec) {
		this(vec.getX(), vec.getY(), vec.getLimitX(), vec.getLimitY());
	}
	
	public Vector2D getLimitX() {
		return new Vector2D(getLimitX0());
	}
	
	public Vector2DL setLimitX(Vector2D limit) {
		setLimitX0(limit);
		return this;
	}
	
	public Vector2D getLimitY() {
		return new Vector2D(getLimitY0());
	}
	
	public Vector2DL setLimitY(Vector2D limit) {
		setLimitY0(limit);
		return this;
	}
	
	protected Vector2D getLimitX0() {
		if (limitX == null) limitX = new Vector2D(vector0);
		return limitX;
	}
	
	protected void setLimitX0(Vector2D limit) {
		this.getLimitX0().set(limit);
		if (getLimitX0().getX() > getLimitX0().getY()) getLimitX0().set(vector0);
		this.setX0(getX());
	}
	
	protected Vector2D getLimitY0() {
		if (limitY == null) limitY = new Vector2D(vector0);
		return limitY;
	}
	
	protected void setLimitY0(Vector2D limit) {
		this.getLimitY0().set(limit);
		if (getLimitY0().getX() > getLimitY0().getY()) getLimitY0().set(vector0);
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
	
	public boolean equalsLimitX(Vector2D limit) {
		return this.getLimitX().equals(limit);
	}
	
	public boolean equalsLimitY(Vector2D limit) {
		return this.getLimitY().equals(limit);
	}
	
	public boolean equalsLimit(Vector2D limitX, Vector2D limitY) {
		return equalsLimitX(limitX) && equalsLimitY(limitY);
	}
	
	public boolean equalsLimit(Vector2DL limit) {
		return equalsLimit(limit.getLimitX(), limit.getLimitY());
	}
	
	public boolean equals(Vector2DL vec) {
		return equalsX(vec) && equalsY(vec) && equalsLimit(vec);
	}
	
	@Override
	public boolean equals(Object o) {
		if (o == null) return false;
		if (o instanceof Vector2DL vec) return equals(vec);
		return false;
	}
	
	@Override
	public int hashCode() {
		return Double.hashCode(getX()) + Double.hashCode(getY()) + getLimitX().hashCode() + getLimitY().hashCode();
	}
	
	@Override
	public String toString() {
		String x = "x = [" + getX() + "]";
		if (limitedX()) x += "([" + getLimitX().getX() + "];[" + getLimitX().getY() + "])";
		String y = "y = [" + getY() + "]";
		if (limitedY()) y += "([" + getLimitY().getX() + "];[" + getLimitY().getY() + "])";
		return "Vector2DL{" + x + ", " + y + "}";
	}
}
