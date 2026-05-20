package com.yellog;

public abstract class AbstractCounter<T> {

    private T counterData;

    public AbstractCounter(T data) {
        this.counterData = data;
    }

    protected void setData(T data) {
        this.counterData = data;
    }

    protected T getData() {
        return counterData;
    }

    public abstract T add(T data);

    public abstract void reload(T data);

    public void print() {
        System.out.println(getData());
    }

}
