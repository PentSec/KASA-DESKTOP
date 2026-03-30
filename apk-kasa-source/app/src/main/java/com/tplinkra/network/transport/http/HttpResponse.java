package com.tplinkra.network.transport.http;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class HttpResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f73420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f73422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f73423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InputStream f73424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Exception f73425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map<String, List<String>> f73426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    HttpURLConnection f73427h;

    public HttpResponse() {
    }

    public byte[] getBytes() {
        return this.f73423d;
    }

    public String getData() {
        return this.f73422c;
    }

    public Exception getException() {
        return this.f73425f;
    }

    public Map<String, List<String>> getHeaders() {
        return this.f73426g;
    }

    public InputStream getInputStream() {
        return this.f73424e;
    }

    public int getResponseCode() {
        return this.f73420a.intValue();
    }

    public String getResponseMessage() {
        return this.f73421b;
    }

    public HttpURLConnection getUrlConnection() {
        return this.f73427h;
    }

    public void setBytes(byte[] bArr) {
        this.f73423d = bArr;
    }

    public void setException(Exception exc) {
        this.f73425f = exc;
    }

    public void setHeaders(Map<String, List<String>> map) {
        this.f73426g = map;
    }

    public void setInputStream(InputStream inputStream) {
        this.f73424e = inputStream;
    }

    public void setUrlConnection(HttpURLConnection httpURLConnection) {
        this.f73427h = httpURLConnection;
    }

    public HttpResponse(int i11, String str, String str2) {
        this.f73420a = Integer.valueOf(i11);
        this.f73421b = str;
        this.f73422c = str2;
    }
}
