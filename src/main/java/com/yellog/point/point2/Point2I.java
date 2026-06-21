package com.yellog.point.point2;

public class Point2I extends Point2<Integer> implements Comparable<Point2I> {
	
	public Point2I(int x, int y) {
		super(x, y);
	}
	
	public Point2I(Point2<Integer> vec) {
		super(vec);
	}

    public Point2I(int x1, int y1, int x2, int y2) {
        this(x2 - x1, y2 - y1);
    }

    public Point2I(Point2I point1, Point2I point2) {
        this(point2);
        sub(point1);
    }

    public Point2I(double theta) {
        this(1, 0);
        setTheta(theta);
    }

    public double getTheta() {
        return Math.atan2(getY0(), getX0());
    }

    public Point2I setTheta(double theta) {
        double len = length();
        set((int) (len * Math.cos(theta)), (int) (len * Math.sin(theta)));
        return this;
    }

    public double getThetaDeg() {
        return Math.toDegrees(getTheta());
    }

    public Point2I setThetaDeg(double theta) {
        setTheta(Math.toRadians(theta));
        return this;
    }

    public double length() {
        int x = getX0();
        int y = getY0();
        return Math.sqrt(x*x + y*y);
    }

    public Point2I rotate(double theta) {
        setTheta(getTheta() + theta);
        return this;
    }

    public Point2I rotateDeg(double theta) {
        setThetaDeg(getThetaDeg() + theta);
        return this;
    }
	
	public Point2I addX(int x) {
		setX(getX()+x);
		return this;
	}
	
	public Point2I addY(int y) {
		setY(getY()+y);
		return this;
	}
	
	public Point2I add(int x, int y) {
		return addX(x).addY(y);
	}
	
	public Point2I addX(Point2I vec) {
		return addX(vec.getX());
	}
	
	public Point2I addY(Point2I vec) {
		return addY(vec.getY());
	}
	
	public Point2I add(Point2I vec) {
		return addX(vec).addY(vec);
	}

	public Point2I add(int a) {
		return add(a, a);
	}
	
	public Point2I subX(int x) {
		setX(getX()-x);
		return this;
	}
	
	public Point2I subY(int y) {
		setY(getY()-y);
		return this;
	}
	
	public Point2I sub(int x, int y) {
		return subX(x).subY(y);
	}
	
	public Point2I subX(Point2I vec) {
		return subX(vec.getX());
	}
	
	public Point2I subY(Point2I vec) {
		return subY(vec.getY());
	}
	
	public Point2I sub(Point2I vec) {
		return subX(vec).subY(vec);
	}

	public Point2I sub(int a) {
		return sub(a, a);
	}

    public Point2I mulX(int x) {
        setX(getX()*x);
        return this;
    }

    public Point2I mulY(int y) {
        setY(getY()*y);
        return this;
    }

    public Point2I mul(int x, int y) {
        return mulX(x).mulY(y);
    }

    public Point2I mulX(Point2I vec) {
        return mulX(vec.getX());
    }

    public Point2I mulY(Point2I vec) {
        return mulY(vec.getY());
    }

    public Point2I mul(Point2I vec) {
        return mulX(vec).mulY(vec);
    }

	public Point2I mul(int a) {
		return mul(a, a);
	}

    public Point2I divX(int x) {
        setX(getX()/x);
        return this;
    }

    public Point2I divY(int y) {
        setY(getY()/y);
        return this;
    }

    public Point2I div(int x, int y) {
        return divX(x).divY(y);
    }

    public Point2I divX(Point2I vec) {
        return divX(vec.getX());
    }

    public Point2I divY(Point2I vec) {
        return divY(vec.getY());
    }

    public Point2I div(Point2I vec) {
        return divX(vec).divY(vec);
    }

	public Point2I div(int a) {
		return div(a, a);
	}
	
	public boolean moreX(int x) {
		return getX() < x;
	}
	
	public boolean moreY(int y) {
		return getY() < y;
	}
	
	public boolean moreA(int x, int y) {
		return moreX(x) && moreY(y);
	}

    public boolean moreO(int x, int y) {
        return moreX(x) || moreY(y);
    }
	
	public boolean moreX(Point2I vec) {
		return moreX(vec.getX());
	}
	
	public boolean moreY(Point2I vec) {
		return moreY(vec.getY());
	}
	
	public boolean moreA(Point2I vec) {
		return moreX(vec) && moreY(vec);
	}

    public boolean moreO(Point2I vec) {
        return moreX(vec) || moreY(vec);
    }
	
	public boolean lessX(int x) {
		return getX() > x;
	}
	
	public boolean lessY(int y) {
		return getY() > y;
	}
	
	public boolean lessA(int x, int y) {
		return lessX(x) && lessY(y);
	}

    public boolean lessO(int x, int y) {
        return lessX(x) || lessY(y);
    }
	
	public boolean lessX(Point2I vec) {
		return lessX(vec.getX());
	}
	
	public boolean lessY(Point2I vec) {
		return lessY(vec.getY());
	}
	
	public boolean lessA(Point2I vec) {
		return lessX(vec) && lessY(vec);
	}

    public boolean lessO(Point2I vec) {
        return lessX(vec) || lessY(vec);
    }
	
	public int compareX(int x) {
		return Math.abs(x-getX());
	}
	
	public int compareY(int y) {
		return Math.abs(y-getY());
	}
	
	public Point2I compare(int x, int y) {
		return new Point2I(compareX(x), compareY(y));
	}
	
	public int compareX(Point2I vec) {
		return compareX(vec.getX());
	}
	
	public int compareY(Point2I vec) {
		return compareY(vec.getY());
	}
	
	public Point2I compare(Point2I vec) {
		return new Point2I(compareX(vec), compareY(vec));
	}

    public double distance(Point2I point2) {
        return Math.sqrt(Math.pow(getX() - point2.getX(), 2) + Math.pow(getY() - point2.getY(), 2));
    }

	public boolean isInArea(Point2I point1, Point2I point2) {
		return point1.moreA(this) && point2.lessA(this);
	}

	public boolean isInAreaSum(Point2I position, Point2I size) {
		return position.moreA(this) && getX() < position.getX() + size.getX() && getY() < position.getY() + size.getY();
	}

    public static Point2I point0() {
        return new Point2I(0, 0);
    }

    @Override
	public int compareTo(Point2I vec) {
		var v = compare(vec);
		return v.getX()+v.getY();
	}

    @Override
	public String toString() {
		return "Point2I{x = [" + getX() + "]; y = [" + getY() + "]}";
	}
}
