package org.ksoap2.transport;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class HttpResponseException extends IOException {
    private List responseHeaders;
    private int statusCode;

    public HttpResponseException(int i11) {
        this.statusCode = i11;
    }

    public List getResponseHeaders() {
        return this.responseHeaders;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public HttpResponseException(String str, int i11) {
        super(str);
        this.statusCode = i11;
    }

    public HttpResponseException(String str, int i11, List list) {
        super(str);
        this.statusCode = i11;
        this.responseHeaders = list;
    }

    public HttpResponseException(String str, Throwable th2, int i11) {
        super(str, th2);
        this.statusCode = i11;
    }

    public HttpResponseException(Throwable th2, int i11) {
        super(th2);
        this.statusCode = i11;
    }
}
