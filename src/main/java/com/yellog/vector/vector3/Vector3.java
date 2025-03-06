package com.yellog.vector.vector3;

import java.util.Objects;

public class Vector3 <T> {
	
	private T x;
	private T y;
	private T z;
	
	public Vector3(T x, T y, T z) {
		setX0(x);
		setY0(y);
		setZ0(z);
	}
	
	public Vector3(Vector3<T> vec) {
		this(vec.getX(), vec.getY(), vec.getZ());
	}
	
	protected T getX0() {
		return x;
	}
	
	protected void setX0(T x) {
		this.x = x;
	}
	
	protected T getY0() {
		return y;
	}
	
	protected void setY0(T y) {
		this.y = y;
	}
	
	protected T getZ0() {
		return z;
	}
	
	protected void setZ0(T z) {
		this.z = z;
	}
	
	public T getX() {
		return getX0();
	}
	
	public Vector3<T> setX(T x) {
		setX0(x);
		return this;
	}
	
	public Vector3<T> setX(Vector3<T> vec) {
		return setX(vec.getX());
	}
	
	public T getY() {
		return getY0();
	}
	
	public Vector3<T> setY(T y) {
		setY0(y);
		return this;
	}
	
	public Vector3<T> setY(Vector3<T> vec) {
		return setY(vec.getY());
	}
	
	public T getZ() {
		return getZ0();
	}
	
	public Vector3<T> setZ(T z) {
		setZ0(z);
		return this;
	}
	
	public Vector3<T> setZ(Vector3<T> vec) {
		return setZ(vec.getZ());
	}
	
	public Vector3<T> set(T x, T y, T z) {
		return setX(x).setY(y).setZ(z);
	}
	
	public Vector3<T> set(Vector3<T> vec) {
		return setX(vec).setY(vec).setZ(vec);
	}
	
	public boolean equalsX(T x) {
		return Objects.equals(x, getX());
	}
	
	public boolean equalsY(T y) {
		return Objects.equals(y, getY());
	}
	
	public boolean equalsZ(T z) {
		return Objects.equals(z, getZ());
	}
	
	public boolean equalsX(Vector3<T> vec) {
		return vec.equalsX(x);
	}
	
	public boolean equalsY(Vector3<T> vec) {
		return vec.equalsY(y);
	}
	
	public boolean equalsZ(Vector3<T> vec) {
		return vec.equalsZ(z);
	}
	
	public boolean equals(T x, T y, T z) {
		return equalsX(x) && equalsY(y) && equalsZ(z);
	}
	
	public boolean equals(Vector3<T> vec) {
		return vec.equals(x, y, z);
	}
	
	@Override
	public int hashCode() {
		return x.hashCode() + y.hashCode() + z.hashCode();
	}
	
	@Override
	public String toString() {
		return "Vector3{x = [" + x + "]; y = [" + y + "]; z = [" + z + "]}";
	}
}
