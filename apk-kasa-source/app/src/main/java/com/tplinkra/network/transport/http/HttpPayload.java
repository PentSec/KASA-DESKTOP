package com.tplinkra.network.transport.http;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.exceptions.GeneralException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class HttpPayload {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f73416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f73417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, String> f73418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, List<String>> f73419f;

    public static final class HttpPayloadBuilder {
        private HttpPayloadBuilder() {
        }
    }

    public String getContentType() {
        return this.f73417d;
    }

    public Map<String, String> getHeaders() {
        return this.f73418e;
    }

    public String getMethod() {
        return this.f73414a;
    }

    public String getPayload() {
        return this.f73416c;
    }

    public Map<String, List<String>> getQueries() {
        return this.f73419f;
    }

    public String getQueryString() {
        if (Utils.j0(this.f73419f)) {
            return "";
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            String str = "?";
            for (Map.Entry<String, List<String>> entry : this.f73419f.entrySet()) {
                for (String str2 : entry.getValue()) {
                    sb2.append(str);
                    sb2.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                    sb2.append("=");
                    sb2.append(URLEncoder.encode(str2, "UTF-8"));
                    str = "&";
                }
            }
            return sb2.toString();
        } catch (UnsupportedEncodingException unused) {
            throw new GeneralException("Unsupported encoding UTF-8");
        }
    }

    public String getUrl() {
        return this.f73415b;
    }

    public void setContentType(String str) {
        this.f73417d = str;
    }

    public void setHeaders(Map<String, String> map) {
        this.f73418e = map;
    }

    public void setMethod(String str) {
        this.f73414a = str;
    }

    public void setPayload(String str) {
        this.f73416c = str;
    }

    public void setQueries(Map<String, List<String>> map) {
        this.f73419f = map;
    }

    public void setUrl(String str) {
        this.f73415b = str;
    }
}
