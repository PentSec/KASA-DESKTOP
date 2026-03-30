package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.data.d;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: compiled from: HttpUrlFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements d<InputStream> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @VisibleForTesting
    static final b f2767g = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0.g f2768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f2770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HttpURLConnection f2771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InputStream f2772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f2773f;

    /* JADX INFO: compiled from: HttpUrlFetcher.java */
    private static class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.data.j.b
        public HttpURLConnection a(URL url) throws IOException {
            return (HttpURLConnection) url.openConnection();
        }
    }

    /* JADX INFO: compiled from: HttpUrlFetcher.java */
    interface b {
        HttpURLConnection a(URL url) throws IOException;
    }

    public j(d0.g gVar, int i11) {
        this(gVar, i11, f2767g);
    }

    private HttpURLConnection b(URL url, Map<String, String> map) throws HttpException {
        try {
            HttpURLConnection httpURLConnectionA = this.f2770c.a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionA.addRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnectionA.setConnectTimeout(this.f2769b);
            httpURLConnectionA.setReadTimeout(this.f2769b);
            httpURLConnectionA.setUseCaches(false);
            httpURLConnectionA.setDoInput(true);
            httpURLConnectionA.setInstanceFollowRedirects(false);
            return httpURLConnectionA;
        } catch (IOException e11) {
            throw new HttpException("URL.openConnection threw", 0, e11);
        }
    }

    private static int c(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e11) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e11);
            return -1;
        }
    }

    private InputStream f(HttpURLConnection httpURLConnection) throws HttpException {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f2772e = r0.b.b(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.f2772e = httpURLConnection.getInputStream();
            }
            return this.f2772e;
        } catch (IOException e11) {
            throw new HttpException("Failed to obtain InputStream", c(httpURLConnection), e11);
        }
    }

    private static boolean g(int i11) {
        return i11 / 100 == 2;
    }

    private static boolean h(int i11) {
        return i11 / 100 == 3;
    }

    private InputStream i(URL url, int i11, URL url2, Map<String, String> map) throws HttpException {
        if (i11 >= 5) {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionB = b(url, map);
        this.f2771d = httpURLConnectionB;
        try {
            httpURLConnectionB.connect();
            this.f2772e = this.f2771d.getInputStream();
            if (this.f2773f) {
                return null;
            }
            int iC = c(this.f2771d);
            if (g(iC)) {
                return f(this.f2771d);
            }
            if (!h(iC)) {
                if (iC == -1) {
                    throw new HttpException(iC);
                }
                try {
                    throw new HttpException(this.f2771d.getResponseMessage(), iC);
                } catch (IOException e11) {
                    throw new HttpException("Failed to get a response message", iC, e11);
                }
            }
            String headerField = this.f2771d.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new HttpException("Received empty or null redirect url", iC);
            }
            try {
                URL url3 = new URL(url, headerField);
                a();
                return i(url3, i11 + 1, url, map);
            } catch (MalformedURLException e12) {
                throw new HttpException("Bad redirect url: " + headerField, iC, e12);
            }
        } catch (IOException e13) {
            throw new HttpException("Failed to connect or obtain data", c(this.f2771d), e13);
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public void a() {
        InputStream inputStream = this.f2772e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f2771d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f2771d = null;
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        this.f2773f = true;
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public DataSource d() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public void e(@NonNull Priority priority, @NonNull d.a<? super InputStream> aVar) {
        StringBuilder sb2;
        long jB = r0.e.b();
        try {
            try {
                aVar.b(i(this.f2768a.h(), 0, null, this.f2768a.e()));
            } catch (IOException e11) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e11);
                }
                aVar.c(e11);
                if (!Log.isLoggable("HttpUrlFetcher", 2)) {
                    return;
                } else {
                    sb2 = new StringBuilder();
                }
            }
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb2 = new StringBuilder();
                sb2.append("Finished http url fetcher fetch in ");
                sb2.append(r0.e.a(jB));
                Log.v("HttpUrlFetcher", sb2.toString());
            }
        } catch (Throwable th2) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + r0.e.a(jB));
            }
            throw th2;
        }
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public Class<InputStream> getDataClass() {
        return InputStream.class;
    }

    @VisibleForTesting
    j(d0.g gVar, int i11, b bVar) {
        this.f2768a = gVar;
        this.f2769b = i11;
        this.f2770c = bVar;
    }
}
