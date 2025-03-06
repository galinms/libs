package com.yellog;

import com.yellog.vector.vector2.Vector2D;

public final class Utils {
	
	Utils() {}
	
	public static double cast(double x, Vector2D scale1, Vector2D scale2) {
		return ((x - scale1.getX()) / (scale1.getY() - scale1.getX())) * (scale2.getY() - scale2.getX()) + scale2.getX();
	}
	
	public static boolean isInt(String s) {
		try {
			Integer.parseInt(s);
			return true;
		} catch (Exception exception) {
			return false;
		}
	}
	
}
