package aq;

import com.google.gson.Gson;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.logging.HttpLoggingInterceptor;
import okio.Buffer;

/* JADX INFO: compiled from: IoTCloudHttpLoggingInterceptor.java */
/* JADX INFO: loaded from: classes4.dex */
public class o implements Interceptor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Charset f839c = StandardCharsets.UTF_8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Gson f840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final HttpLoggingInterceptor.Logger f841b;

    public o() {
        this(HttpLoggingInterceptor.Logger.DEFAULT);
    }

    private static boolean a(Headers headers) {
        String str = headers.get("Content-Encoding");
        return (str == null || str.equalsIgnoreCase("identity") || str.equalsIgnoreCase("gzip")) ? false : true;
    }

    static boolean b(Buffer buffer) {
        try {
            Buffer buffer2 = new Buffer();
            buffer.copyTo(buffer2, 0L, buffer.size() < 64 ? buffer.size() : 64L);
            for (int i11 = 0; i11 < 16; i11++) {
                if (buffer2.exhausted()) {
                    return true;
                }
                int utf8CodePoint = buffer2.readUtf8CodePoint();
                if (Character.isISOControl(utf8CodePoint) && !Character.isWhitespace(utf8CodePoint)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01f4  */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public okhttp3.Response intercept(okhttp3.Interceptor.Chain r25) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1004
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aq.o.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }

    public o(HttpLoggingInterceptor.Logger logger) {
        this.f840a = new com.google.gson.c().h().b();
        this.f841b = logger;
    }
}
