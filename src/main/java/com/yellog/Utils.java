package com.yellog;

import com.google.gson.Gson;
import com.yellog.point.point2.Point2D;
import com.yellog.point.point2.Point2I;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public final class Utils {

    Utils() {}

    public static final Gson gson = new Gson();

    public static String toJson(Object o) {
        return gson.toJson(o);
    }

    public static <T> Optional<T> fromJson(String str, Class<T> clazz) {
        return Optional.ofNullable(gson.fromJson(str, clazz));
    }

    public static int numberLength(double i) {
        return String.valueOf(i).length();
    }

    public static double range(double a, Point2D point) {
        return point.getX() + a*(point.getY() - point.getX());
    }

    public static double range(double a, Point2I point) {
        return point.getX() + a*(point.getY() - point.getX());
    }

    public static void printList(Object[] list) {
        Objects.requireNonNull(list);
        System.out.println("--------------------------------------");
        System.out.println('[');
        for (Object o : list) System.out.println(o);
        System.out.println(']');
        System.out.println("--------------------------------------");
    }

    public static void printList(List<?> list) {
        Objects.requireNonNull(list);
        System.out.println("--------------------------------------");
        System.out.println('[');
        for (Object o : list) System.out.println(o);
        System.out.println(']');
        System.out.println("--------------------------------------");
    }

    public static void printList(Map<?, ?> map) {
        Objects.requireNonNull(map);
        System.out.println("--------------------------------------");
        System.out.println('[');
        for (Object key : map.keySet()) System.out.println(key + ": " + map.get(key));
        System.out.println(']');
        System.out.println("--------------------------------------");
    }

    public static <T> boolean isListsContains(List<T> list1, List<T> list2) {
        if (list1.size() != list2.size()) return false;
        for (T t : list1) if (!list2.contains(t)) return false;
        return true;
    }

    public static boolean xEquals(Object o1, Object o2, Object o3, Object o4) {
        return (o1 == o3 && o2 == o4) || (o1 == o4 && o2 == o3);
    }

    public static double cast(double num, Point2D scale1, Point2D scale2) {
        return limit(castWithoutLimit(limit(num, scale1), scale1, scale2), scale2);
    }

    public static int cast(int num, Point2I scale1, Point2I scale2) {
        return limit(castWithoutLimit(limit(num, scale1), scale1, scale2), scale2);
    }

    public static double castWithoutLimit(double num, Point2D scale1, Point2D scale2) {
        return ((num - scale1.getX()) / (scale1.getY() - scale1.getX())) * (scale2.getY() - scale2.getX()) + scale2.getX();
    }

    public static int castWithoutLimit(int num, Point2I scale1, Point2I scale2) {
        return (int) (((double) (num - scale1.getX()) / (scale1.getY() - scale1.getX())) * (scale2.getY() - scale2.getX()) + scale2.getX());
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

    public static double minAbs(double x1, double x2) {
        return Math.abs(x1) > Math.abs(x2) ? x2 : x1;
    }

    public static double maxAbs(double x1, double x2) {
        return Math.abs(x1) > Math.abs(x2) ? x1 : x2;
    }

    public static char charAdd(char a, char b) {
        return (char) (a + b);
    }

    public static char charSub(char a, char b) {
        return (char) (a - b);
    }

    public static String codeString(String str, String key) {
        int sizeK = key.length();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) sb.append(charAdd(str.charAt(i), key.charAt(i % sizeK)));
        return sb.toString();
    }

    public static String decodeString(String str, String key) {
        int sizeK = key.length();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) sb.append(charSub(str.charAt(i), key.charAt(i % sizeK)));
        return sb.toString();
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

    public static String hash(String pass) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(pass.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException ignored) {}
        return "";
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
