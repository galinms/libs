package com.yellog.point.point2;

public class Point2D extends Point2<Double> implements Comparable<Point2D> {

	public Point2D(double x, double y) {
		super(x, y);
	}
	
	public Point2D(Point2<Double> vec) {
		super(vec);
	}
	
	public Point2D addX(double x) {
		setX(getX() + x);
		return this;
	}
	
	public Point2D addY(double y) {
		setY(getY() + y);
		return this;
	}
	
	public Point2D add(double x, double y) {
		return addX(x).addY(y);
	}
	
	public Point2D addX(Point2D vec) {
		return addX(vec.getX());
	}
	
	public Point2D addY(Point2D vec) {
		return addY(vec.getY());
	}
	
	public Point2D add(Point2D vec) {
		return addX(vec).addY(vec);
	}
	
	public Point2D subX(double x) {
		setX(getX() - x);
		return this;
	}
	
	public Point2D subY(double y) {
		setY(getY() - y);
		return this;
	}
	
	public Point2D sub(double x, double y) {
		return subX(x).subY(y);
	}
	
	public Point2D subX(Point2D vec) {
		return subX(vec.getX());
	}
	
	public Point2D subY(Point2D vec) {
		return subY(vec.getY());
	}
	
	public Point2D sub(Point2D vec) {
		return subX(vec).subY(vec);
	}

    public Point2D mulX(double x) {
        setX(getX()*x);
        return this;
    }

    public Point2D mulY(double y) {
        setY(getY()*y);
        return this;
    }

    public Point2D mul(double x, double y) {
        return mulX(x).mulY(y);
    }

    public Point2D mulX(Point2D vec) {
        return mulX(vec.getX());
    }

    public Point2D mulY(Point2D vec) {
        return mulY(vec.getY());
    }

    public Point2D mul(Point2D vec) {
        return mulX(vec).mulY(vec);
    }


    public Point2D divX(double x) {
        setX(getX()/x);
        return this;
    }

    public Point2D divY(double y) {
        setY(getY()/y);
        return this;
    }

    public Point2D div(double x, double y) {
        return divX(x).divY(y);
    }

    public Point2D divX(Point2D vec) {
        return divX(vec.getX());
    }

    public Point2D divY(Point2D vec) {
        return divY(vec.getY());
    }

    public Point2D div(Point2D vec) {
        return divX(vec).divY(vec);
    }
	
	public boolean moreX(double x) {
		return getX() < x;
	}
	
	public boolean moreY(double y) {
		return getY() < y;
	}
	
	public boolean moreA(double x, double y) {
		return moreX(x) && moreY(y);
	}

    public boolean moreO(double x, double y) {
        return moreX(x) || moreY(y);
    }
	
	public boolean moreX(Point2D vec) {
		return moreX(vec.getX());
	}
	
	public boolean moreY(Point2D vec) {
		return moreY(vec.getY());
	}
	
	public boolean moreA(Point2D vec) {
		return moreX(vec) && moreY(vec);
	}

    public boolean moreO(Point2D vec) {
        return moreX(vec) || moreY(vec);
    }
	
	public boolean lessX(double x) {
		return getX() > x;
	}
	
	public boolean lessY(double y) {
		return getY() > y;
	}
	
	public boolean lessA(double x, double y) {
		return lessX(x) && lessY(y);
	}

    public boolean lessO(double x, double y) {
        return lessX(x) || lessY(y);
    }
	
	public boolean lessX(Point2D vec) {
		return lessX(vec.getX());
	}
	
	public boolean lessY(Point2D vec) {
		return lessY(vec.getY());
	}
	
	public boolean lessA(Point2D vec) {
		return lessX(vec) && lessY(vec);
	}

    public boolean lessO(Point2D vec) {
        return lessX(vec) || lessY(vec);
    }
	
	public double compareX(double x) {
		return Math.abs(x - getX());
	}
	
	public double compareY(double y) {
		return Math.abs(y - getY());
	}
	
	public Point2D compare(double x, double y) {
		return new Point2D(compareX(x), compareY(y));
	}
	
	public double compareX(Point2D vec) {
		return compareX(vec.getX());
	}
	
	public double compareY(Point2D vec) {
		return compareY(vec.getY());
	}
	
	public Point2D compare(Point2D vec) {
		return new Point2D(compareX(vec), compareY(vec));
	}

    public static Point2D point0() {
        return new Point2D(0, 0);
    }

    @Override
	public int compareTo(Point2D vec) {
		var v = compare(vec);
		return (int) (v.getX() + v.getY());
	}
	
	@Override
	public String toString() {
		return "Point2D{x = [" + getX() + "]; y = [" + getY() + "]}";
	}
	
}
