package com.tplinkra.network.transport.http;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.network.transport.URLConnectionProvider;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes7.dex */
public class HTTPURLConnectionProvider implements URLConnectionProvider<URLConnection> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static volatile URLConnectionProvider f73376c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private URL f73378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SDKLogger f73375b = SDKLogger.v(HTTPURLConnectionProvider.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final Object f73377d = new Object();

    public static URLConnectionProvider getInstance() {
        if (f73376c == null) {
            synchronized (f73377d) {
                f73376c = new HTTPURLConnectionProvider();
            }
        }
        return f73376c;
    }

    @Override // com.tplinkra.network.transport.URLConnectionProvider
    public void setURL(URL url) {
        this.f73378a = url;
    }

    @Override // com.tplinkra.network.transport.URLConnectionProvider
    public URLConnection getUrlConnection() {
        try {
            return this.f73378a.openConnection();
        } catch (IOException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
