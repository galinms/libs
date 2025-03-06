package com.yellog.vector.vector2;

public class Vector2LL extends Vector2L {
	
	public static final Vector2LL vector0 = new Vector2LL(0L, 0L);
	
	private Vector2L limitX;
	private Vector2L limitY;
	
	public Vector2LL(Long x, Long y, Vector2L limitX, Vector2L limitY) {
		super(x, y);
		setLimitX0(limitX);
		setLimitY0(limitY);
	}
	
	public Vector2LL(Vector2LL vec, Vector2L limitX, Vector2L limitY) {
		this(vec.getX(), vec.getY(), limitX, limitY);
	}
	
	public Vector2LL(Long x, Long y) {
		super(x, y);
	}
	
	public Vector2LL(Vector2LL vec) {
		this(vec.getX(), vec.getY(), vec.getLimitX(), vec.getLimitY());
	}
	
	public Vector2L getLimitX() {
		return new Vector2L(getLimitX0());
	}
	
	public Vector2LL setLimitX(Vector2L limit) {
		setLimitX0(limit);
		return this;
	}
	
	public Vector2L getLimitY() {
		return new Vector2L(getLimitY0());
	}
	
	public Vector2LL setLimitY(Vector2L limit) {
		setLimitY0(limit);
		return this;
	}
	
	protected Vector2L getLimitX0() {
		if (limitX == null) limitX = new Vector2L(vector0);
		return limitX;
	}
	
	protected void setLimitX0(Vector2L limit) {
		this.getLimitX0().set(limit);
		if (getLimitX0().getX() > getLimitX0().getY()) getLimitX0().set(vector0);
		this.setX0(getX());
	}
	
	protected Vector2L getLimitY0() {
		if (limitY == null) limitY = new Vector2L(vector0);
		return limitY;
	}
	
	protected void setLimitY0(Vector2L limit) {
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
	protected void setX0(Long x) {
		if (!limitedX()) super.setX0(x);
		else if (getLimitX().moreX(x) && getLimitX().lessY(x)) super.setX0(x);
		else super.setX0(getLimitX().getX());
	}
	
	@Override
	protected void setY0(Long y) {
		if (!limitedX()) super.setY0(y);
		else if (getLimitY().moreX(y) && getLimitY().lessY(y)) super.setY0(y);
		else super.setY0(getLimitY().getX());
	}
	
	public boolean equalsLimitX(Vector2L limit) {
		return this.getLimitX().equals(limit);
	}
	
	public boolean equalsLimitY(Vector2L limit) {
		return this.getLimitY().equals(limit);
	}
	
	public boolean equalsLimit(Vector2L limitX, Vector2L limitY) {
		return equalsLimitX(limitX) && equalsLimitY(limitY);
	}
	
	public boolean equalsLimit(Vector2LL limit) {
		return equalsLimit(limit.getLimitX(), limit.getLimitY());
	}
	
	public boolean equals(Vector2LL vec) {
		return equalsX(vec) && equalsY(vec) && equalsLimit(vec);
	}
	
	@Override
	public boolean equals(Object o) {
		if (o == null) return false;
		if (o instanceof Vector2LL vec) return equals(vec);
		return false;
	}
	
	@Override
	public int hashCode() {
		return Long.hashCode(getX()) + Long.hashCode(getY()) + getLimitX().hashCode() + getLimitY().hashCode();
	}
	
	@Override
	public String toString() {
		String x = "x = [" + getX() + "]";
		if (limitedX()) x += "([" + getLimitX().getX() + "];[" + getLimitX().getY() + "])";
		String y = "y = [" + getY() + "]";
		if (limitedY()) y += "([" + getLimitY().getX() + "];[" + getLimitY().getY() + "])";
		return "Vector2LL{" + x + ", " + y + "}";
	}
}
