package com.tplink.libtapoiotnetwork.bean.common;

/* JADX INFO: loaded from: classes6.dex */
public class IoTDataWrapper<T> {
    private T data;
    private Throwable throwable;

    public IoTDataWrapper() {
    }

    public T getData() {
        return this.data;
    }

    public Throwable getThrowable() {
        return this.throwable;
    }

    public void setData(T t11) {
        this.data = t11;
    }

    public void setThrowable(Throwable th2) {
        this.throwable = th2;
    }

    public IoTDataWrapper(T t11) {
        this.data = t11;
    }

    public IoTDataWrapper(Throwable th2) {
        this.throwable = th2;
    }

    public IoTDataWrapper(T t11, Throwable th2) {
        this.data = t11;
        this.throwable = th2;
    }
}
