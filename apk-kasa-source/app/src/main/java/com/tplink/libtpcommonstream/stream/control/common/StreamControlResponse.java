package com.tplink.libtpcommonstream.stream.control.common;

/* JADX INFO: loaded from: classes6.dex */
public class StreamControlResponse<T> {
    private T result;
    private int seq;
    private String type;

    public T getResult() {
        return this.result;
    }

    public int getSeq() {
        return this.seq;
    }

    public String getType() {
        return this.type;
    }

    public void setResult(T result) {
        this.result = result;
    }

    public void setSeq(int seq) {
        this.seq = seq;
    }

    public void setType(String type) {
        this.type = type;
    }
}
