package com.yellog;

public abstract class AbstractTimer<T> {

    private T timerData;

    public AbstractTimer(T data) {
        this.timerData = data;
    }

    protected void setData(T newData) {
        this.timerData = newData;
    }

    protected T getData() {
        return timerData;
    }

    public abstract void reload(T newData);

    public abstract T time(T newData);

    public void print(T newData) {
        System.out.println(time(newData));
    }

}
