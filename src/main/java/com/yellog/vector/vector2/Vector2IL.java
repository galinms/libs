package com.yellog.vector.vector2;

public class Vector2IL extends Vector2I {
	
	public static final Vector2IL vector0 = new Vector2IL(0, 0);
	
	private Vector2I limitX;
	private Vector2I limitY;
	
	public Vector2IL(Integer x, Integer y, Vector2I limitX, Vector2I limitY) {
		super(x, y);
		setLimitX0(limitX);
		setLimitY0(limitY);
	}
	
	public Vector2IL(Vector2IL vec, Vector2I limitX, Vector2I limitY) {
		this(vec.getX(), vec.getY(), limitX, limitY);
	}
	
	public Vector2IL(Integer x, Integer y) {
		super(x, y);
	}
	
	public Vector2IL(Vector2IL vec) {
		this(vec.getX(), vec.getY(), vec.getLimitX(), vec.getLimitY());
	}
	
	public Vector2I getLimitX() {
		return new Vector2I(getLimitX0());
	}
	
	public Vector2IL setLimitX(Vector2I limit) {
		setLimitX0(limit);
		return this;
	}
	
	public Vector2I getLimitY() {
		return new Vector2I(getLimitY0());
	}
	
	public Vector2IL setLimitY(Vector2I limit) {
		setLimitY0(limit);
		return this;
	}
	
	protected Vector2I getLimitX0() {
		if (limitX == null) limitX = new Vector2I(vector0);
		return limitX;
	}
	
	protected void setLimitX0(Vector2I limit) {
		this.getLimitX0().set(limit);
		if (getLimitX0().getX() > getLimitX0().getY()) getLimitX0().set(vector0);
		this.setX0(getX());
	}
	
	protected Vector2I getLimitY0() {
		if (limitY == null) limitY = new Vector2I(vector0);
		return limitY;
	}
	
	protected void setLimitY0(Vector2I limit) {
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
	
	public boolean equalsLimitX(Vector2I limit) {
		return this.getLimitX().equals(limit);
	}
	
	public boolean equalsLimitY(Vector2I limit) {
		return this.getLimitY().equals(limit);
	}
	
	public boolean equalsLimit(Vector2I limitX, Vector2I limitY) {
		return equalsLimitX(limitX) && equalsLimitY(limitY);
	}
	
	public boolean equalsLimit(Vector2IL limit) {
		return equalsLimit(limit.getLimitX(), limit.getLimitY());
	}
	
	public boolean equals(Vector2IL vec) {
		return equalsX(vec) && equalsY(vec) && equalsLimit(vec);
	}
	
	@Override
	public boolean equals(Object o) {
		if (o == null) return false;
		if (o instanceof Vector2IL vec) return equals(vec);
		return false;
	}
	
	@Override
	public int hashCode() {
		return getX() + getY() + getLimitX().hashCode() + getLimitY().hashCode();
	}
	
	@Override
	public String toString() {
		String x = "x = [" + getX() + "]";
		if (limitedX()) x += "([" + getLimitX().getX() + "];[" + getLimitX().getY() + "])";
		String y = "y = [" + getY() + "]";
		if (limitedY()) y += "([" + getLimitY().getX() + "];[" + getLimitY().getY() + "])";
		return "Vector2IL{" + x + ", " + y + "}";
	}
}
