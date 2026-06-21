package com.yellog.point.point2;

public class Point2D extends Point2<Double> implements Comparable<Point2D> {

	public Point2D(double x, double y) {
		super(x, y);
	}
	
	public Point2D(Point2<Double> vec) {
		super(vec);
	}

    public Point2D(double theta) {
        this(1D, 0D);
        setTheta(theta);
    }

    public Point2D(double x1, double y1, double x2, double y2) {
        this(x2 - x1, y2 - y1);
    }

    public Point2D(Point2D point1, Point2D point2) {
        this(point2);
        sub(point1);
    }

    protected double getAbsX0() {
        return Math.abs(getX0());
    }

    protected double getAbsY0() {
        return Math.abs(getY0());
    }

    public double getAbsX() {
        return getAbsX0();
    }

    public double getAbsY() {
        return getAbsY0();
    }

    public double getTheta() {
        return Math.atan2(getY0(), getX0());
    }

    public Point2D setTheta(double theta, double len) {
        set(len * Math.cos(theta), len * Math.sin(theta));
        return this;
    }

    public Point2D setTheta(double theta) {
        return this.setTheta(theta, getDiameter());
    }

    public double getThetaDeg() {
        return Math.toDegrees(getTheta());
    }

    public Point2D setThetaDeg(double theta, double len) {
        setTheta(Math.toRadians(theta), len);
        return this;
    }

    public Point2D setThetaDeg(double theta) {
        setTheta(Math.toRadians(theta));
        return this;
    }

    public Point2D rotate(double theta, double len) {
        setTheta(getTheta() + theta, len);
        return this;
    }

    public Point2D rotate(double theta) {
        setTheta(getTheta() + theta);
        return this;
    }

    public Point2D rotateDeg(double theta, double len) {
        setThetaDeg(getThetaDeg() + theta, len);
        return this;
    }

    public Point2D rotateDeg(double theta) {
        setThetaDeg(getThetaDeg() + theta);
        return this;
    }
	
	public Point2D addX(double x) {
		setX0(getX0() + x);
		return this;
	}
    
    public Point2D addAbsX(double x) {
        setX0(Double.compare(getX0(), 0) * (Math.abs(getX0()) + x));
        return this;
    }
	
	public Point2D addY(double y) {
		setY0(getY0() + y);
		return this;
	}

    public Point2D addAbsY(double y) {
        setY0(Double.compare(getY0(), 0) * (Math.abs(getY0()) + y));
        return this;
    }
	
	public Point2D add(double x, double y) {
		return addX(x).addY(y);
	}

    public Point2D addAbs(double x, double y) {
        return addAbsX(x).addAbsY(y);
    }

    public Point2D add(double a) {
        return this.add(a, a);
    }

    public Point2D addAbs(double a) {
        return this.addAbs(a, a);
    }
	
	public Point2D addX(Point2D vec) {
		return addX(vec.getX0());
	}

    public Point2D addAbsX(Point2D vec) {
        return addAbsX(vec.getX0());
    }
	
	public Point2D addY(Point2D vec) {
		return addY(vec.getY0());
	}

    public Point2D addAbsY(Point2D vec) {
        return addAbsY(vec.getY0());
    }
	
	public Point2D add(Point2D vec) {
		return addX(vec).addY(vec);
	}

    public Point2D add(int a) {
        return add(a, a);
    }

    public Point2D addAbs(Point2D vec) {
        return addAbsX(vec).addY(vec);
    }
	
	public Point2D subX(double x) {
		setX0(getX0() - x);
		return this;
	}

    public Point2D subAbsX(double x) {
        setX0(Double.compare(getX0(), 0) * (Math.abs(getX0()) - x));
        return this;
    }
	
	public Point2D subY(double y) {
		setY0(getY0() - y);
		return this;
	}

    public Point2D subAbsY(double y) {
        setY0(Double.compare(getY0(), 0) * (Math.abs(getY0()) - y));
        return this;
    }
	
	public Point2D sub(double x, double y) {
		return subX(x).subY(y);
	}

    public Point2D subAbs(double x, double y) {
        return subAbsX(x).subAbsY(y);
    }

	public Point2D subX(Point2D vec) {
		return subX(vec.getX0());
	}

    public Point2D subAbsX(Point2D vec) {
        return subAbsX(vec.getX0());
    }
	
	public Point2D subY(Point2D vec) {
		return subY(vec.getY0());
	}

    public Point2D subAbsY(Point2D vec) {
        return subAbsY(vec.getY0());
    }
	
	public Point2D sub(Point2D vec) {
		return subX(vec).subY(vec);
	}

    public Point2D sub(int a) {
        return sub(a, a);
    }

    public Point2D subAbs(Point2D vec) {
        return subAbsX(vec).subAbsY(vec);
    }

    public Point2D mulX(double x) {
        setX0(getX0()*x);
        return this;
    }

    public Point2D mulY(double y) {
        setY0(getY0()*y);
        return this;
    }

    public Point2D mul(double x, double y) {
        return mulX(x).mulY(y);
    }

    public Point2D mul(double a) {
        return mul(a, a);
    }

    public Point2D mulX(Point2D vec) {
        return mulX(vec.getX0());
    }

    public Point2D mulY(Point2D vec) {
        return mulY(vec.getY0());
    }

    public Point2D mul(Point2D vec) {
        return mulX(vec).mulY(vec);
    }

    public Point2D mul(int a) {
        return mul(a, a);
    }

    public Point2D divX(double x) {
        setX0(getX0()/x);
        return this;
    }

    public Point2D divY(double y) {
        setY0(getY0()/y);
        return this;
    }

    public Point2D div(double x, double y) {
        return divX(x).divY(y);
    }

    public Point2D div(double a) {
        return div(a, a);
    }

    public Point2D divX(Point2D vec) {
        return divX(vec.getX0());
    }

    public Point2D divY(Point2D vec) {
        return divY(vec.getY0());
    }

    public Point2D div(Point2D vec) {
        return divX(vec).divY(vec);
    }

    public Point2D div(int a) {
        return div(a, a);
    }

    public double getDiameter() {
        return Math.sqrt(getX0()*getX0() + getY0()*getY0());
    }

    public double distance(double x, double y) {
        double x0 = x - getX0();
        double y0 = y - getY0();
        return Math.sqrt(x0*x0 + y0*y0);
    }

    public double distance(Point2D point) {
        return distance(point.getX0(), point.getY0());
    }
	
	public boolean moreX(double x) {
		return getX0() < x;
	}
	
	public boolean moreY(double y) {
		return getY0() < y;
	}
	
	public boolean moreA(double x, double y) {
		return moreX(x) && moreY(y);
	}

    public boolean moreO(double x, double y) {
        return moreX(x) || moreY(y);
    }
	
	public boolean moreX(Point2D vec) {
		return moreX(vec.getX0());
	}
	
	public boolean moreY(Point2D vec) {
		return moreY(vec.getY0());
	}
	
	public boolean moreA(Point2D vec) {
		return moreX(vec) && moreY(vec);
	}

    public boolean moreO(Point2D vec) {
        return moreX(vec) || moreY(vec);
    }
	
	public boolean lessX(double x) {
		return getX0() > x;
	}
	
	public boolean lessY(double y) {
		return getY0() > y;
	}
	
	public boolean lessA(double x, double y) {
		return lessX(x) && lessY(y);
	}

    public boolean lessO(double x, double y) {
        return lessX(x) || lessY(y);
    }
	
	public boolean lessX(Point2D vec) {
		return lessX(vec.getX0());
	}
	
	public boolean lessY(Point2D vec) {
		return lessY(vec.getY0());
	}
	
	public boolean lessA(Point2D vec) {
		return lessX(vec) && lessY(vec);
	}

    public boolean lessO(Point2D vec) {
        return lessX(vec) || lessY(vec);
    }
	
	public double compareX(double x) {
		return Math.abs(x - getX0());
	}
	
	public double compareY(double y) {
		return Math.abs(y - getY0());
	}
	
	public Point2D compare(double x, double y) {
		return new Point2D(compareX(x), compareY(y));
	}
	
	public double compareX(Point2D vec) {
		return compareX(vec.getX0());
	}
	
	public double compareY(Point2D vec) {
		return compareY(vec.getY0());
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
		return (int) (v.getX0() + v.getY0());
	}
	
	@Override
	public String toString() {
		return "Point2D{x = [" + getX0() + "]; y = [" + getY0() + "]}";
	}
	
}
