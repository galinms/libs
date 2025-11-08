package com.yellog.vector.vector2;

public class Vector2FL extends Vector2F {
	
	public static final Vector2FL vector0 = new Vector2FL(0F, 0F);
	
	private Vector2F limitX;
	private Vector2F limitY;
	
	public Vector2FL(float x, float y, Vector2F limitX, Vector2F limitY) {
		super(x, y);
		setLimitX0(limitX);
		setLimitY0(limitY);
	}
	
	public Vector2FL(Vector2FL vec, Vector2F limitX, Vector2F limitY) {
		this(vec.getX(), vec.getY(), limitX, limitY);
	}
	
	public Vector2FL(float x, float y) {
		super(x, y);
	}
	
	public Vector2FL(Vector2FL vec) {
		this(vec.getX(), vec.getY(), vec.getLimitX(), vec.getLimitY());
	}
	
	public Vector2F getLimitX() {
		return new Vector2F(getLimitX0());
	}
	
	public Vector2FL setLimitX(Vector2F limit) {
		setLimitX0(limit);
		return this;
	}
	
	public Vector2F getLimitY() {
		return new Vector2F(getLimitY0());
	}
	
	public Vector2FL setLimitY(Vector2F limit) {
		setLimitY0(limit);
		return this;
	}
	
	protected Vector2F getLimitX0() {
		if (limitX == null) limitX = new Vector2F(vector0);
		return limitX;
	}
	
	protected void setLimitX0(Vector2F limit) {
		this.getLimitX0().set(limit);
		if (getLimitX0().getX() > getLimitX0().getY()) getLimitX0().set(vector0);
		this.setX0(getX());
	}
	
	protected Vector2F getLimitY0() {
		if (limitY == null) limitY = new Vector2F(vector0);
		return limitY;
	}
	
	protected void setLimitY0(Vector2F limit) {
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
	
	public boolean equalsLimitX(Vector2F limit) {
		return this.getLimitX().equals(limit);
	}
	
	public boolean equalsLimitY(Vector2F limit) {
		return this.getLimitY().equals(limit);
	}
	
	public boolean equalsLimit(Vector2F limitX, Vector2F limitY) {
		return equalsLimitX(limitX) && equalsLimitY(limitY);
	}
	
	public boolean equalsLimit(Vector2FL limit) {
		return equalsLimit(limit.getLimitX(), limit.getLimitY());
	}
	
	public boolean equals(Vector2FL vec) {
		return equalsX(vec) && equalsY(vec) && equalsLimit(vec);
	}
	
	@Override
	public boolean equals(Object o) {
		if (o == null) return false;
		if (o instanceof Vector2FL vec) return equals(vec);
		return false;
	}
	
	@Override
	public int hashCode() {
		return Float.hashCode(getX()) + Float.hashCode(getY()) + getLimitX().hashCode() + getLimitY().hashCode();
	}
	
	@Override
	public String toString() {
		String x = "x = [" + getX() + "]";
		if (limitedX()) x += "([" + getLimitX().getX() + "];[" + getLimitX().getY() + "])";
		String y = "y = [" + getY() + "]";
		if (limitedY()) y += "([" + getLimitY().getX() + "];[" + getLimitY().getY() + "])";
		return "Vector2FL{" + x + ", " + y + "}";
	}
}
