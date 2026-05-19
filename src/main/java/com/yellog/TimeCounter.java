package com.yellog;

public class TimeCounter extends AbstractTimer<Long> {

    public TimeCounter() {
        super(System.currentTimeMillis());
    }

    @Override
    public void reload(Long newData) {
        setData(newData);
    }

    public void reload() {
        reload(System.currentTimeMillis());
    }

    public Long time(Long newData) {
        long delta = newData - getData();
        reload();
        return delta;
    }

    public long time() {
        return time(System.currentTimeMillis());
    }

    public void print() {
        System.out.println(time());
    }

}
