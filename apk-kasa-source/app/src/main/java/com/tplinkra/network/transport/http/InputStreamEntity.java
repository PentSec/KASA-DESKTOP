package com.tplinkra.network.transport.http;

import java.io.InputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class InputStreamEntity implements Serializable {
    private static final long serialVersionUID = -2741359814649782981L;
    private long contentLength;
    private String contentType;
    private String filename;
    private Map<String, String> headers;
    private transient InputStream inputStream;
    private String name;

    public InputStreamEntity(InputStream inputStream) {
        this.inputStream = inputStream;
    }

    public void addHeader(String str, String str2) {
        if (this.headers == null) {
            this.headers = new HashMap();
        }
        this.headers.put(str, str2);
    }

    public long getContentLength() {
        return this.contentLength;
    }

    public String getContentType() {
        return this.contentType;
    }

    public String getFilename() {
        return this.filename;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public InputStream getInputStream() {
        return this.inputStream;
    }

    public String getName() {
        return this.name;
    }

    public void setContentLength(long j11) {
        this.contentLength = j11;
        addHeader("Content-Length", Long.toString(j11));
    }

    public void setContentType(String str) {
        this.contentType = str;
        addHeader("Content-Type", str);
    }

    public void setFilename(String str) {
        this.filename = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}
