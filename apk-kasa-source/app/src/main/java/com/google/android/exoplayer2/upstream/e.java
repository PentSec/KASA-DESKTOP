package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import com.google.common.base.m;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import s3.n;
import s3.r;

/* JADX INFO: compiled from: DefaultHttpDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends s3.e implements HttpDataSource {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f6522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f6523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f6524g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private final String f6525h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final HttpDataSource.c f6526i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final HttpDataSource.c f6527j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f6528k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private m<String> f6529l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private com.google.android.exoplayer2.upstream.b f6530m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private HttpURLConnection f6531n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private InputStream f6532o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f6533p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6534q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f6535r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f6536s;

    /* JADX INFO: compiled from: DefaultHttpDataSource.java */
    public static final class b implements HttpDataSource.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private r f6538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private m<String> f6539c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private String f6540d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f6543g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f6544h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HttpDataSource.c f6537a = new HttpDataSource.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6541e = 8000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f6542f = 8000;

        @Override // com.google.android.exoplayer2.upstream.a.InterfaceC0085a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e a() {
            e eVar = new e(this.f6540d, this.f6541e, this.f6542f, this.f6543g, this.f6537a, this.f6539c, this.f6544h);
            r rVar = this.f6538b;
            if (rVar != null) {
                eVar.f(rVar);
            }
            return eVar;
        }

        public b c(@Nullable String userAgent) {
            this.f6540d = userAgent;
            return this;
        }
    }

    private void r() {
        HttpURLConnection httpURLConnection = this.f6531n;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e11) {
                s.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e11);
            }
            this.f6531n = null;
        }
    }

    private URL s(URL originalUrl, @Nullable String location, com.google.android.exoplayer2.upstream.b dataSpec) throws HttpDataSource.HttpDataSourceException {
        if (location == null) {
            throw new HttpDataSource.HttpDataSourceException("Null location redirect", dataSpec, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED, 1);
        }
        try {
            URL url = new URL(originalUrl, location);
            String protocol = url.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                String strValueOf = String.valueOf(protocol);
                throw new HttpDataSource.HttpDataSourceException(strValueOf.length() != 0 ? "Unsupported protocol redirect: ".concat(strValueOf) : new String("Unsupported protocol redirect: "), dataSpec, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED, 1);
            }
            if (this.f6522e || protocol.equals(originalUrl.getProtocol())) {
                return url;
            }
            String protocol2 = originalUrl.getProtocol();
            StringBuilder sb2 = new StringBuilder(String.valueOf(protocol2).length() + 41 + protocol.length());
            sb2.append("Disallowed cross-protocol redirect (");
            sb2.append(protocol2);
            sb2.append(" to ");
            sb2.append(protocol);
            sb2.append(")");
            throw new HttpDataSource.HttpDataSourceException(sb2.toString(), dataSpec, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED, 1);
        } catch (MalformedURLException e11) {
            throw new HttpDataSource.HttpDataSourceException(e11, dataSpec, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED, 1);
        }
    }

    private static boolean t(HttpURLConnection connection) {
        return "gzip".equalsIgnoreCase(connection.getHeaderField("Content-Encoding"));
    }

    private HttpURLConnection u(com.google.android.exoplayer2.upstream.b dataSpec) throws IOException {
        HttpURLConnection httpURLConnectionV;
        URL url = new URL(dataSpec.f6412a.toString());
        int i11 = dataSpec.f6414c;
        byte[] bArr = dataSpec.f6415d;
        long j11 = dataSpec.f6418g;
        long j12 = dataSpec.f6419h;
        boolean zD = dataSpec.d(1);
        if (!this.f6522e && !this.f6528k) {
            return v(url, i11, bArr, j11, j12, zD, true, dataSpec.f6416e);
        }
        URL urlS = url;
        int i12 = i11;
        byte[] bArr2 = bArr;
        int i13 = 0;
        while (true) {
            int i14 = i13 + 1;
            if (i13 > 20) {
                StringBuilder sb2 = new StringBuilder(31);
                sb2.append("Too many redirects: ");
                sb2.append(i14);
                throw new HttpDataSource.HttpDataSourceException(new NoRouteToHostException(sb2.toString()), dataSpec, PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED, 1);
            }
            long j13 = j11;
            long j14 = j11;
            int i15 = i12;
            URL url2 = urlS;
            long j15 = j12;
            httpURLConnectionV = v(urlS, i12, bArr2, j13, j12, zD, false, dataSpec.f6416e);
            int responseCode = httpURLConnectionV.getResponseCode();
            String headerField = httpURLConnectionV.getHeaderField("Location");
            if ((i15 == 1 || i15 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionV.disconnect();
                urlS = s(url2, headerField, dataSpec);
                i12 = i15;
            } else {
                if (i15 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                httpURLConnectionV.disconnect();
                if (this.f6528k && responseCode == 302) {
                    i12 = i15;
                } else {
                    bArr2 = null;
                    i12 = 1;
                }
                urlS = s(url2, headerField, dataSpec);
            }
            i13 = i14;
            j11 = j14;
            j12 = j15;
        }
        return httpURLConnectionV;
    }

    private HttpURLConnection v(URL url, int httpMethod, @Nullable byte[] httpBody, long position, long length, boolean allowGzip, boolean followRedirects, Map<String, String> requestParameters) throws IOException {
        HttpURLConnection httpURLConnectionX = x(url);
        httpURLConnectionX.setConnectTimeout(this.f6523f);
        httpURLConnectionX.setReadTimeout(this.f6524g);
        HashMap map = new HashMap();
        HttpDataSource.c cVar = this.f6526i;
        if (cVar != null) {
            map.putAll(cVar.a());
        }
        map.putAll(this.f6527j.a());
        map.putAll(requestParameters);
        for (Map.Entry entry : map.entrySet()) {
            httpURLConnectionX.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = n.a(position, length);
        if (strA != null) {
            httpURLConnectionX.setRequestProperty("Range", strA);
        }
        String str = this.f6525h;
        if (str != null) {
            httpURLConnectionX.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionX.setRequestProperty("Accept-Encoding", allowGzip ? "gzip" : "identity");
        httpURLConnectionX.setInstanceFollowRedirects(followRedirects);
        httpURLConnectionX.setDoOutput(httpBody != null);
        httpURLConnectionX.setRequestMethod(com.google.android.exoplayer2.upstream.b.c(httpMethod));
        if (httpBody != null) {
            httpURLConnectionX.setFixedLengthStreamingMode(httpBody.length);
            httpURLConnectionX.connect();
            OutputStream outputStream = httpURLConnectionX.getOutputStream();
            outputStream.write(httpBody);
            outputStream.close();
        } else {
            httpURLConnectionX.connect();
        }
        return httpURLConnectionX;
    }

    private static void w(@Nullable HttpURLConnection connection, long bytesRemaining) {
        int i11;
        if (connection == null || (i11 = s0.f6669a) < 19 || i11 > 20) {
            return;
        }
        try {
            InputStream inputStream = connection.getInputStream();
            if (bytesRemaining == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (bytesRemaining <= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Method declaredMethod = ((Class) com.google.android.exoplayer2.util.a.e(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, new Object[0]);
            }
        } catch (Exception unused) {
        }
    }

    private int y(byte[] buffer, int offset, int readLength) throws IOException {
        if (readLength == 0) {
            return 0;
        }
        long j11 = this.f6535r;
        if (j11 != -1) {
            long j12 = j11 - this.f6536s;
            if (j12 == 0) {
                return -1;
            }
            readLength = (int) Math.min(readLength, j12);
        }
        int i11 = ((InputStream) s0.j(this.f6532o)).read(buffer, offset, readLength);
        if (i11 == -1) {
            return -1;
        }
        this.f6536s += (long) i11;
        n(i11);
        return i11;
    }

    private void z(long bytesToSkip, com.google.android.exoplayer2.upstream.b dataSpec) throws IOException {
        if (bytesToSkip == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (bytesToSkip > 0) {
            int i11 = ((InputStream) s0.j(this.f6532o)).read(bArr, 0, (int) Math.min(bytesToSkip, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource.HttpDataSourceException(new InterruptedIOException(), dataSpec, PlaybackException.ERROR_CODE_IO_UNSPECIFIED, 1);
            }
            if (i11 == -1) {
                throw new HttpDataSource.HttpDataSourceException(dataSpec, 2008, 1);
            }
            bytesToSkip -= (long) i11;
            n(i11);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(com.google.android.exoplayer2.upstream.b dataSpec) throws HttpDataSource.HttpDataSourceException {
        byte[] bArrO0;
        this.f6530m = dataSpec;
        long j11 = 0;
        this.f6536s = 0L;
        this.f6535r = 0L;
        p(dataSpec);
        try {
            HttpURLConnection httpURLConnectionU = u(dataSpec);
            this.f6531n = httpURLConnectionU;
            this.f6534q = httpURLConnectionU.getResponseCode();
            String responseMessage = httpURLConnectionU.getResponseMessage();
            int i11 = this.f6534q;
            if (i11 < 200 || i11 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionU.getHeaderFields();
                if (this.f6534q == 416) {
                    if (dataSpec.f6418g == n.c(httpURLConnectionU.getHeaderField("Content-Range"))) {
                        this.f6533p = true;
                        q(dataSpec);
                        long j12 = dataSpec.f6419h;
                        if (j12 != -1) {
                            return j12;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionU.getErrorStream();
                try {
                    bArrO0 = errorStream != null ? s0.O0(errorStream) : s0.f6674f;
                } catch (IOException unused) {
                    bArrO0 = s0.f6674f;
                }
                byte[] bArr = bArrO0;
                r();
                throw new HttpDataSource.InvalidResponseCodeException(this.f6534q, responseMessage, this.f6534q == 416 ? new DataSourceException(2008) : null, headerFields, dataSpec, bArr);
            }
            String contentType = httpURLConnectionU.getContentType();
            m<String> mVar = this.f6529l;
            if (mVar != null && !mVar.apply(contentType)) {
                r();
                throw new HttpDataSource.InvalidContentTypeException(contentType, dataSpec);
            }
            if (this.f6534q == 200) {
                long j13 = dataSpec.f6418g;
                if (j13 != 0) {
                    j11 = j13;
                }
            }
            boolean zT = t(httpURLConnectionU);
            if (zT) {
                this.f6535r = dataSpec.f6419h;
            } else {
                long j14 = dataSpec.f6419h;
                if (j14 != -1) {
                    this.f6535r = j14;
                } else {
                    long jB = n.b(httpURLConnectionU.getHeaderField("Content-Length"), httpURLConnectionU.getHeaderField("Content-Range"));
                    this.f6535r = jB != -1 ? jB - j11 : -1L;
                }
            }
            try {
                this.f6532o = httpURLConnectionU.getInputStream();
                if (zT) {
                    this.f6532o = new GZIPInputStream(this.f6532o);
                }
                this.f6533p = true;
                q(dataSpec);
                try {
                    z(j11, dataSpec);
                    return this.f6535r;
                } catch (IOException e11) {
                    r();
                    if (e11 instanceof HttpDataSource.HttpDataSourceException) {
                        throw ((HttpDataSource.HttpDataSourceException) e11);
                    }
                    throw new HttpDataSource.HttpDataSourceException(e11, dataSpec, PlaybackException.ERROR_CODE_IO_UNSPECIFIED, 1);
                }
            } catch (IOException e12) {
                r();
                throw new HttpDataSource.HttpDataSourceException(e12, dataSpec, PlaybackException.ERROR_CODE_IO_UNSPECIFIED, 1);
            }
        } catch (IOException e13) {
            r();
            throw HttpDataSource.HttpDataSourceException.createForIOException(e13, dataSpec, 1);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public Map<String, List<String>> b() {
        HttpURLConnection httpURLConnection = this.f6531n;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() throws HttpDataSource.HttpDataSourceException {
        try {
            InputStream inputStream = this.f6532o;
            if (inputStream != null) {
                long j11 = this.f6535r;
                long j12 = -1;
                if (j11 != -1) {
                    j12 = j11 - this.f6536s;
                }
                w(this.f6531n, j12);
                try {
                    inputStream.close();
                } catch (IOException e11) {
                    throw new HttpDataSource.HttpDataSourceException(e11, (com.google.android.exoplayer2.upstream.b) s0.j(this.f6530m), PlaybackException.ERROR_CODE_IO_UNSPECIFIED, 3);
                }
            }
        } finally {
            this.f6532o = null;
            r();
            if (this.f6533p) {
                this.f6533p = false;
                o();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    @Nullable
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.f6531n;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // s3.f
    public int read(byte[] buffer, int offset, int length) throws HttpDataSource.HttpDataSourceException {
        try {
            return y(buffer, offset, length);
        } catch (IOException e11) {
            throw HttpDataSource.HttpDataSourceException.createForIOException(e11, (com.google.android.exoplayer2.upstream.b) s0.j(this.f6530m), 2);
        }
    }

    @VisibleForTesting
    HttpURLConnection x(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    @Deprecated
    public e(@Nullable String userAgent, int connectTimeoutMillis, int readTimeoutMillis, boolean allowCrossProtocolRedirects, @Nullable HttpDataSource.c defaultRequestProperties) {
        this(userAgent, connectTimeoutMillis, readTimeoutMillis, allowCrossProtocolRedirects, defaultRequestProperties, null, false);
    }

    private e(@Nullable String userAgent, int connectTimeoutMillis, int readTimeoutMillis, boolean allowCrossProtocolRedirects, @Nullable HttpDataSource.c defaultRequestProperties, @Nullable m<String> contentTypePredicate, boolean keepPostFor302Redirects) {
        super(true);
        this.f6525h = userAgent;
        this.f6523f = connectTimeoutMillis;
        this.f6524g = readTimeoutMillis;
        this.f6522e = allowCrossProtocolRedirects;
        this.f6526i = defaultRequestProperties;
        this.f6529l = contentTypePredicate;
        this.f6527j = new HttpDataSource.c();
        this.f6528k = keepPostFor302Redirects;
    }
}
