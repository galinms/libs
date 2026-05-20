package com.yellog;

public class TimeCounter extends AbstractCounter<Long> {

    public TimeCounter() {
        super(System.currentTimeMillis());
    }

    @Override
    public void reload(Long newData) {
        setData(newData);
    }

    @Override
    public Long add(Long newData) {
        long last = getData();
        setData(last + newData);
        return last;
    }

    public void reload() {
        reload(System.currentTimeMillis());
    }

    public long time() {
        long delta = System.currentTimeMillis() - getData();
        reload();
        return delta;
    }

    public void print() {
        System.out.println(time());
    }

}
