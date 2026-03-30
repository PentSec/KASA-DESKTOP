package com.jayway.jsonpath;

/* JADX INFO: loaded from: classes2.dex */
public class InvalidJsonException extends JsonPathException {
    private final String json;

    public InvalidJsonException() {
        this.json = null;
    }

    public String getJson() {
        return this.json;
    }

    public InvalidJsonException(String str) {
        super(str);
        this.json = null;
    }

    public InvalidJsonException(String str, Throwable th2) {
        super(str, th2);
        this.json = null;
    }

    public InvalidJsonException(Throwable th2) {
        super(th2);
        this.json = null;
    }

    public InvalidJsonException(Throwable th2, String str) {
        super(th2);
        this.json = str;
    }
}
