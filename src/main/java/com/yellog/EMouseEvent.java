package com.yellog;

import com.yellog.point.point2.Point2I;

public class EMouseEvent {

    public final Point2I mousePosition = Point2I.point0();
    public final int mouseID;
    public final long time;
    public final Mode mode;

    public EMouseEvent(Point2I mousePosition, int mouseID, long time, Mode mode) {
        this.mousePosition.set(mousePosition);
        this.mouseID = mouseID;
        this.time = time;
        this.mode = mode;
    }

    public enum Mode {
        CLICKED, PRESSED, RELEASED, ENTERED, EXITED
    }

}
