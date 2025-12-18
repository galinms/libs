package com.yellog;

import com.yellog.point.point2.Point2D;
import com.yellog.point.point2.Point2I;

import java.util.Iterator;

public final class Utils {

    Utils() {
    }

    public static boolean xEquals(Object o1, Object o2, Object o3, Object o4) {
        return (o1 == o3 && o2 == o4) || (o1 == o4 && o2 == o3);
    }

    public static double cast(double num, Point2D scale1, Point2D scale2) {
        num = limit(num, scale1);
        return limit(castWithoutLimit(num, scale1, scale2), scale2);
    }

    public static double cast(int num, Point2I scale1, Point2I scale2) {
        num = limit(num, scale1);
        return limit(castWithoutLimit(num, scale1, scale2), scale2);
    }

    public static double castWithoutLimit(double num, Point2D scale1, Point2D scale2) {
        return ((num - scale1.getX()) / (scale1.getY() - scale1.getX())) * (scale2.getY() - scale2.getX()) + scale2.getX();
    }

    public static int castWithoutLimit(int num, Point2I scale1, Point2I scale2) {
        return ((num - scale1.getX()) / (scale1.getY() - scale1.getX())) * (scale2.getY() - scale2.getX()) + scale2.getX();
    }

    public static double limit(double num, Point2D limit) {
        if (limit.getX() > limit.getY()) return num;
        if (limit.lessX(num)) return limit.getX();
        if (limit.moreY(num)) return limit.getY();
        return num;
    }

    public static int limit(int num, Point2I limit) {
        if (limit.getX() > limit.getY()) return num;
        if (limit.lessX(num)) return limit.getX();
        if (limit.moreY(num)) return limit.getY();
        return num;
    }

    public static void limit(Point2I vector, Point2I limitX, Point2I limitY) {
        vector.setX(limit(vector.getX(), limitX)).setY(limit(vector.getY(), limitY));
    }

    public static void limit(Point2D vector, Point2D limitX, Point2D limitY) {
        vector.setX(limit(vector.getX(), limitX)).setY(limit(vector.getY(), limitY));
    }

    public static boolean isNumber(String s) {
        return isDoubleP(s) == Type.IN_LIMIT;
    }

    private static Type isByteP(String s) {
        try {
            long l = Long.parseLong(s);
            if (l < Byte.MIN_VALUE) return Type.LESS;
            if (l > Byte.MAX_VALUE) return Type.MORE;
            return Type.IN_LIMIT;
        } catch (Exception exception) {
            return Type.ERROR;
        }
    }

    public static boolean isByte(String s) {
        return isByteP(s) == Type.IN_LIMIT;
    }

    private static Type isShortP(String s) {
        try {
            long l = Long.parseLong(s);
            if (l < Short.MIN_VALUE) return Type.LESS;
            if (l > Short.MAX_VALUE) return Type.MORE;
            return Type.IN_LIMIT;
        } catch (Exception exception) {
            return Type.ERROR;
        }
    }

    public static boolean isShort(String s) {
        Type t = isByteP(s);
        return isShortP(s) == Type.IN_LIMIT && (t == Type.MORE || t == Type.LESS);
    }

    private static Type isIntegerP(String s) {
        try {
            long l = Long.parseLong(s);
            if (l < Integer.MIN_VALUE) return Type.LESS;
            if (l > Integer.MAX_VALUE) return Type.MORE;
            return Type.IN_LIMIT;
        } catch (Exception exception) {
            return Type.ERROR;
        }
    }

    public static boolean isInteger(String s) {
        Type t = isShortP(s);
        return isIntegerP(s) == Type.IN_LIMIT && (t == Type.MORE || t == Type.LESS);
    }

    private static Type isLongP(String s) {
        try {
            Long.parseLong(s);
            return Type.IN_LIMIT;
        } catch (Exception exception) {
            return Type.ERROR;
        }
    }

    public static boolean isLong(String s) {
        Type t = isIntegerP(s);
        return isLongP(s) == Type.IN_LIMIT && (t == Type.MORE || t == Type.LESS);
    }

    private static Type isFloatP(String s) {
        try {
            double f = Double.parseDouble(s);
            if (f < Float.MIN_VALUE) return Type.LESS;
            if (f > Float.MAX_VALUE) return Type.MORE;
            return Type.IN_LIMIT;
        } catch (Exception exception) {
            return Type.ERROR;
        }
    }

    public static boolean isFloat(String s) {
        return isFloatP(s) == Type.IN_LIMIT;
    }

    private static Type isDoubleP(String s) {
        try {
            Double.parseDouble(s);
            return Type.IN_LIMIT;
        } catch (Exception exception) {
            return Type.ERROR;
        }
    }

    public static boolean isDouble(String s) {
        Type t = isFloatP(s);
        return isDoubleP(s) == Type.IN_LIMIT && (t == Type.LESS || t == Type.MORE);
    }

    public static Range range(int start, int end, int step) {
        return new Range(start, end, step);
    }

    public static Range range(int start, int end) {
        if (end < start) return range(start, end, -1);
        return range(start, end, 1);
    }

    public static Range range(int end) {
        return range(0, end);
    }

    private enum Type {

        MORE, LESS, IN_LIMIT, ERROR

    }

    public static class Range implements Iterable<Integer> {

        int start;
        int end;
        int step;

        public Range(int start, int end, int step) {
            this.start = start;
            this.end = end;
            this.step = step;
        }

        @Override
        public Iterator<Integer> iterator() {
            return new RangeIterator(start, end, step);
        }

    }

    public static class RangeIterator implements Iterator<Integer> {

        int start;
        int end;
        int step;

        public RangeIterator(int start, int end, int step) {
            this.start = start;
            this.end = end;
            this.step = step;
        }

        @Override
        public boolean hasNext() {
            if (step < 0) return start + step >= end;
            return start + step <= end;
        }

        @Override
        public Integer next() {
            try {
                return start;
            } finally {
                start += step;
            }
        }
    }

}
